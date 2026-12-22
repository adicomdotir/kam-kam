package ir.adicom.kamkam.ui.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun GptOne() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F8))
            .padding(16.dp)
    ) {
        MainText("Notifications")
        Spacer(modifier = Modifier.height(16.dp))
        SecondText("Manage your notification preferences")
        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Box(
                Modifier
                    .padding(16.dp)
                    .fillMaxSize()
            ) {
                Row(
                    Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        Modifier.weight(1f)
                    ) {
                        MainText("All Notifications".toString())
                        SecondText("Enable or disable all notifications".toString())
                    }
                    Switch(
                        checked = true,
                        onCheckedChange = { }
                    )
                }
            }
        }
        MainText("Notification Types")
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(228.dp),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                Modifier
                    .padding(16.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center
            ) {
                CardItem(
                    "Messages",
                    "New Messages and replies"
                )
                Spacer(Modifier.height(16.dp))
                CardItem(
                    "Email Updates",
                    "Important account updates"
                )
                Spacer(Modifier.height(16.dp))
                CardItem(
                    "Promotions",
                    "Offer and special discounts"
                )
            }
        }
        Button(
            onClick = {}
        ) {
            Text("Save Changes")
        }
    }
}

@Composable
fun CardItem(title: String, description: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            Modifier.weight(1f)
        ) {
            MainText(title)
            SecondText(description)
        }
        Switch(
            checked = true,
            onCheckedChange = { }
        )
    }
}

@Composable
fun MainText(title: String) {
    Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
}

@Composable
fun SecondText(title: String) {
    Text(title, fontSize = 13.sp, color = Color.Gray)
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GptOnePreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        GptOne()
    }
}