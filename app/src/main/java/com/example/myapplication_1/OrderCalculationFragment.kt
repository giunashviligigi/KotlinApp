package com.example.myapplication_1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.util.Locale

class OrderCalculationFragment : Fragment() {

    private var basePrice: Double = 0.0
    private var discountedPrice: Double = 0.0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_order_calculation, container, false)

        val carName = arguments?.getString(ARG_CAR_NAME).orEmpty()
        basePrice = arguments?.getDouble(ARG_CAR_PRICE) ?: 0.0
        discountedPrice = basePrice * (1 - DISCOUNT_RATE)

        val tvCarName = view.findViewById<TextView>(R.id.tvCarNameValue)
        val tvBasePrice = view.findViewById<TextView>(R.id.tvBasePriceValue)
        val tvDiscountedPrice = view.findViewById<TextView>(R.id.tvDiscountedPriceValue)
        val tvTotalPrice = view.findViewById<TextView>(R.id.tvTotalPriceValue)
        val rbStandard = view.findViewById<RadioButton>(R.id.rbStandard)
        val rbExpress = view.findViewById<RadioButton>(R.id.rbExpress)
        val btnPay = view.findViewById<Button>(R.id.btnPay)

        tvCarName.text = carName
        tvBasePrice.text = formatPrice(basePrice)
        tvDiscountedPrice.text = formatPrice(discountedPrice)

        rbStandard.setOnClickListener {
            updateTotalPrice(tvTotalPrice, isExpress = false)
        }

        rbExpress.setOnClickListener {
            updateTotalPrice(tvTotalPrice, isExpress = true)
        }

        updateTotalPrice(tvTotalPrice, isExpress = false)

        btnPay.setOnClickListener {
            (activity as? MainActivity)?.navigateToFragment(OrderSuccessFragment())
        }

        return view
    }

    private fun updateTotalPrice(totalTextView: TextView, isExpress: Boolean) {
        val total = if (isExpress) discountedPrice + EXPRESS_DELIVERY_FEE else discountedPrice
        totalTextView.text = formatPrice(total)
    }

    private fun formatPrice(price: Double): String = String.format(Locale.US, "$%.2f", price)

    companion object {
        const val ARG_CAR_NAME = "arg_car_name"
        const val ARG_CAR_PRICE = "arg_car_price"
        private const val DISCOUNT_RATE = 0.05
        private const val EXPRESS_DELIVERY_FEE = 1700.0
    }
}
