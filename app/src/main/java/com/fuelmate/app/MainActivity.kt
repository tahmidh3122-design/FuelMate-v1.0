package com.fuelmate.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FuelMateApp() }
    }
}

@Composable
fun FuelMateApp() {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = androidx.compose.ui.graphics.Color(0xFF1565C0),
            surface = androidx.compose.ui.graphics.Color(0xFFF7F7F8)
        )
    ) {
        var selected by remember { mutableStateOf(0) }
        val items = listOf("Home", "Fuel", "Service", "Reports")
        val icons = listOf("⌂", "⛽", "🔧", "▥")

        Scaffold(
            containerColor = MaterialTheme.colorScheme.surface,
            bottomBar = {
                NavigationBar {
                    items.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = selected == index,
                            onClick = { selected = index },
                            icon = { Text(icons[index], fontSize = 20.sp) },
                            label = { Text(label) }
                        )
                    }
                }
            },
            floatingActionButton = {
                if (selected == 0 || selected == 1) {
                    FloatingActionButton(onClick = { }) { Text("+", fontSize = 28.sp) }
                }
            }
        ) { padding ->
            Box(Modifier.padding(padding)) {
                when (selected) {
                    0 -> HomeScreen()
                    1 -> SimpleScreen("Fuel Log", "Your fuel entries will appear here.")
                    2 -> SimpleScreen("Service & Maintenance", "Track engine oil, tyres, brakes and servicing.")
                    3 -> SimpleScreen("Reports", "Mileage, monthly expense and total cost/km.")
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("FuelMate", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text("Your bike running-cost tracker", color = MaterialTheme.colorScheme.onSurfaceVariant)

        Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("🏍️  My Bike", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                Text("No bike added yet", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Add your bike and start tracking fuel & maintenance.")
                Button(onClick = { }, modifier = Modifier.fillMaxWidth()) {
                    Text("Add My Bike")
                }
            }
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("Mileage", "-- KM/L", Modifier.weight(1f))
            StatCard("Fuel Cost", "৳ --/KM", Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("Maintenance", "৳ --/KM", Modifier.weight(1f))
            StatCard("Total Cost", "৳ --/KM", Modifier.weight(1f))
        }

        Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp)) {
                Text("This Month", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(12.dp))
                Text("⛽  Fuel                     ৳ 0")
                Text("🔧  Maintenance             ৳ 0")
                Text("🛣️  Distance                 0 KM")
            }
        }
    }
}

@Composable
fun StatCard(title: String, value: String, modifier: Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
            Spacer(Modifier.height(6.dp))
            Text(value, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
    }
}

@Composable
fun SimpleScreen(title: String, subtitle: String) {
    Column(
        Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(title, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(20.dp))
        Button(onClick = { }) { Text("Coming in next build") }
    }
}
