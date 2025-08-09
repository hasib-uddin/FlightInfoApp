package com.example.flightinfoapp

import android.os.Bundle
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import com.example.flightinfoapp.ui.theme.FlightInfoAppTheme
import net.skyscanner.backpack.card.BpkCardView
import net.skyscanner.backpack.text.BpkText

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FlightInfoAppTheme {
                FlightInfoCard()
            }
        }
    }
}

@Composable
fun FlightInfoCard() {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            BpkCardView(context).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                cornerStyle = BpkCardView.CornerStyle.Large

                val layout = LinearLayout(context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(32, 32, 32, 32)

                    val flightText = BpkText(context).apply {
                        text = "Flight: XY123"
                        textAppearance = net.skyscanner.backpack.R.style.bpkTextHeading1
                    }

                    val departureText = BpkText(context).apply {
                        text = "Departure: JFK - 10:30"
                        textAppearance = net.skyscanner.backpack.R.style.bpkTextHeading2
                    }

                    val arrivalText = BpkText(context).apply {
                        text = "Arrival: LAX - 13:45"
                        textAppearance = net.skyscanner.backpack.R.style.bpkTextHeading2
                    }

                    addView(flightText)
                    addView(departureText)
                    addView(arrivalText)
                }
                addView(layout)
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun FlightInfoPreview() {
    FlightInfoAppTheme {
        FlightInfoCard()
    }
}
