package com.example.ticketbooking

import android.R.id.bold
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TicketBookingScreen()
        }
    }
}

@Composable
fun TicketBookingScreen() {
    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var seats by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }

    val pricePerSeat = 200

    Column(
        modifier = Modifier
            .fillMaxSize().background(Color.Cyan),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(text = "Ticket Booking", fontSize = 30.sp, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.CenterHorizontally))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Enter Name") },
            modifier = Modifier.fillMaxWidth().background(Color.White)
        )

        OutlinedTextField(
            value = seats,
            onValueChange = { seats = it },
            label = { Text("Enter Seats") },
            modifier = Modifier.fillMaxWidth().background(Color.White)
        )

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Enter Total Price") },
            modifier = Modifier.fillMaxWidth().background(Color.White)
        )

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val seatCount = seats.toIntOrNull() ?: 0
                val totalPrice = price.toIntOrNull() ?: 0

                if (
                    name.isNotBlank() && seatCount > 0 && totalPrice == seatCount * pricePerSeat
                ) {
                    // implicit intent
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(
                            Intent.EXTRA_TEXT,
                            "Name: $name\nSeats: $seatCount\nPrice: ₹$totalPrice"
                        )
                        putExtra(Intent.EXTRA_SUBJECT, "Ticket is Booked")
                    }
                    context.startActivity(Intent.createChooser(intent, "Share Ticket"))
                } else {
                    Toast.makeText(
                        context,
                        "Ticket is not booked",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        ) {
            Text("Submit")
        }
    }
}
