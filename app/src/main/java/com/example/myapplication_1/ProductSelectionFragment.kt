package com.example.myapplication_1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class ProductSelectionFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_product_selection, container, false)

        setupCarButton(view, R.id.btnCar1, "Toyota Corolla", 25000.0)
        setupCarButton(view, R.id.btnCar2, "Honda Civic", 27000.0)
        setupCarButton(view, R.id.btnCar3, "BMW 320i", 42000.0)

        return view
    }

    private fun setupCarButton(view: View, buttonId: Int, carName: String, price: Double) {
        val carButton = view.findViewById<Button>(buttonId)
        carButton.setOnClickListener {
            val orderFragment = OrderCalculationFragment().apply {
                arguments = Bundle().apply {
                    putString(OrderCalculationFragment.ARG_CAR_NAME, carName)
                    putDouble(OrderCalculationFragment.ARG_CAR_PRICE, price)
                }
            }
            (activity as? MainActivity)?.navigateToFragment(orderFragment)
        }
    }
}
