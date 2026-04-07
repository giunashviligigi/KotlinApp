package com.example.myapplication_1

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

private data class CarItem(
    val name: String,
    val price: Double,
    val imageBrush: Brush,
    val imageRes: Int? = null
)

private enum class ScreenState {
    SHOP,
    PAYMENT,
    DONE
}

private object UiPalette {
    val Background = Color(0xFFF2F2F3)
    val TextPrimary = Color(0xFF18181B)
    val TextSecondary = Color(0xFF6B7280)
    val SearchBg = Color(0xFFDDE3F7)
    val Blue = Color(0xFF2E6BFF)
    val White = Color(0xFFFFFFFF)
    val Border = Color(0xFFE5E7EB)
    val OptionBg = Color(0xFFDDE3F7)
    val ButtonDark = Color(0xFF171717)
    val CardBg = Color(0xFFE9E9EB)
    val BottomBar = Color(0xFFEEEEEE)
}

@Composable
fun FigmaShopApp() {
    val cars = remember {
        listOf(
            CarItem(
                name = "BMW M3 (E90 generation)",
                price = 38_000.0,
                imageBrush = Brush.linearGradient(listOf(Color(0xFFC59A66), Color(0xFF6F4D2E))),
                imageRes = R.drawable.bmw_m3
            ),
            CarItem(
                name = "Mercedes-Benz CLA-Class (Second Generation)",
                price = 46_400.0,
                imageBrush = Brush.linearGradient(listOf(Color(0xFF334155), Color(0xFF111827))),
                imageRes = R.drawable.mercedes_cla
            ),
            CarItem(
                name = "Porsche 911 GT3 RS (991.1 Generation)",
                price = 189_000.0,
                imageBrush = Brush.linearGradient(listOf(Color(0xFFF59E0B), Color(0xFF1F2937))),
                imageRes = R.drawable.porsche_911_gt3_rs
            ),
            CarItem(
                name = "Ferrari 488 Spider",
                price = 260_000.0,
                imageBrush = Brush.linearGradient(listOf(Color(0xFFEF4444), Color(0xFF9F1239))),
                imageRes = R.drawable.ferrari_488_spider
            )
        )
    }

    var selectedCar by remember { mutableStateOf<CarItem?>(null) }
    var expressShipping by remember { mutableStateOf(true) }
    var screen by remember { mutableStateOf(ScreenState.SHOP) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = UiPalette.Background
    ) {
        when (screen) {
            ScreenState.SHOP -> ShopScreen(
                items = cars,
                onItemSelected = {
                    selectedCar = it
                    expressShipping = true
                    screen = ScreenState.PAYMENT
                }
            )

            ScreenState.PAYMENT -> selectedCar?.let {
                PaymentScreen(
                    selectedItem = it,
                    isExpress = expressShipping,
                    onShippingSelected = { isExpress -> expressShipping = isExpress },
                    onPayClick = { screen = ScreenState.DONE }
                )
            }

            ScreenState.DONE -> DoneScreen(onBackToStart = { screen = ScreenState.SHOP })
        }
    }
}

@Composable
private fun ShopScreen(
    items: List<CarItem>,
    onItemSelected: (CarItem) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 18.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Shop", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = UiPalette.TextPrimary)
            Row(
                modifier = Modifier
                    .width(190.dp)
                    .height(38.dp)
                    .clip(RoundedCornerShape(19.dp))
                    .background(UiPalette.SearchBg)
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Clothing", color = Color(0xFF0F57F5), fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.weight(1f))
                Text("\uD83D\uDCF7", fontSize = 14.sp)
            }
            Text("**", fontSize = 14.sp, color = UiPalette.TextPrimary)
        }

        Spacer(Modifier.height(22.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 10.dp)
        ) {
            items(items) { car ->
                CarCard(item = car, onClick = { onItemSelected(car) })
            }
        }
    }
}

@Composable
private fun CarCard(item: CarItem, onClick: () -> Unit) {
    Column(modifier = Modifier.clickable(onClick = onClick)) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(168.dp)
                .clip(RoundedCornerShape(8.dp))
                .border(1.dp, Color(0xFFD9D9D9), RoundedCornerShape(8.dp))
        ) {
            if (item.imageRes != null) {
                Image(
                    painter = painterResource(id = item.imageRes),
                    contentDescription = item.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(item.imageBrush)
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            item.name,
            fontSize = 11.sp,
            lineHeight = 14.sp,
            color = UiPalette.TextPrimary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(4.dp))
        Text(
            formatMoney(item.price),
            fontSize = 32.sp,
            color = UiPalette.TextPrimary,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun PaymentScreen(
    selectedItem: CarItem,
    isExpress: Boolean,
    onShippingSelected: (Boolean) -> Unit,
    onPayClick: () -> Unit
) {
    val discounted = selectedItem.price * 0.95
    val total = discounted + if (isExpress) 1700.0 else 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 18.dp, vertical = 14.dp)
    ) {
        Text("Payment", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = UiPalette.TextPrimary)
        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp)
        ) {
            Column(
                Modifier
                    .background(UiPalette.CardBg)
                    .padding(14.dp)
            ) {
                Text("Contact Information", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text("+91987654321", fontSize = 11.sp, color = UiPalette.TextSecondary)
                Text("gmail@example.com", fontSize = 11.sp, color = UiPalette.TextSecondary)
            }
        }

        Spacer(Modifier.height(18.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Item", fontSize = 38.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.weight(1f))
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(13.dp))
                    .background(UiPalette.Blue)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("5% Discount", color = UiPalette.White, fontSize = 11.sp)
                Spacer(Modifier.width(8.dp))
                Text("✕", color = UiPalette.White, fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(8.dp))
        ItemRow(selectedItem = selectedItem)

        Spacer(Modifier.height(18.dp))
        Text("Shipping Options", fontSize = 38.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))

        ShippingOption("Standard", "FREE", selected = !isExpress, onSelect = { onShippingSelected(false) })
        Spacer(Modifier.height(8.dp))
        ShippingOption("Express", "$1,700", selected = isExpress, onSelect = { onShippingSelected(true) })
        Spacer(Modifier.height(6.dp))
        Text(
            "Delivered on or before Thursday, 23 April 2026",
            fontSize = 11.sp,
            color = UiPalette.TextSecondary
        )

        Spacer(Modifier.weight(1f))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(0.dp))
                .background(UiPalette.BottomBar)
                .padding(horizontal = 18.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Total ${formatMoney(total)}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.weight(1f))
            Button(
                onClick = onPayClick,
                modifier = Modifier
                    .width(128.dp)
                    .height(38.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = UiPalette.ButtonDark)
            ) {
                Text("Pay", color = UiPalette.White, fontSize = 12.sp, textAlign = TextAlign.Center)
            }
        }
    }
}

@Composable
private fun ItemRow(selectedItem: CarItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
        ) {
            if (selectedItem.imageRes != null) {
                Image(
                    painter = painterResource(id = selectedItem.imageRes),
                    contentDescription = selectedItem.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(selectedItem.imageBrush)
                )
            }
        }
        Spacer(Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("Lorem ipsum dolor sit amet", fontSize = 12.sp)
            Text("consectetur.", fontSize = 12.sp, color = UiPalette.TextSecondary)
        }
        Text(
            formatMoney(selectedItem.price),
            fontSize = 30.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun ShippingOption(
    title: String,
    price: String,
    selected: Boolean,
    onSelect: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(UiPalette.OptionBg)
            .clickable(onClick = onSelect)
            .padding(horizontal = 4.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = onSelect)
        Text(title, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        Spacer(Modifier.weight(1f))
        Text(price, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(end = 10.dp))
    }
}

@Composable
private fun DoneScreen(onBackToStart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(UiPalette.White)
                .border(1.dp, UiPalette.Border, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(UiPalette.Blue),
                contentAlignment = Alignment.Center
            ) {
                Text("\u2713", color = UiPalette.White, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(Modifier.height(14.dp))
        Text("Done!", fontSize = 42.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text("You card has been successfully charged", color = UiPalette.TextPrimary, fontSize = 14.sp)
        Spacer(Modifier.height(14.dp))
        Button(
            onClick = onBackToStart,
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFEDEDED),
                contentColor = UiPalette.TextPrimary
            )
        ) {
            Text("Go To First Page")
        }
    }
}

private fun formatMoney(value: Double): String = String.format(Locale.US, "$%,.0f", value)

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
private fun AppPreview() {
    MaterialTheme {
        FigmaShopApp()
    }
}
