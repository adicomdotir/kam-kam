package ir.adicom.kamkam.ui.practice

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.adicom.kamkam.R
import ir.adicom.kamkam.ui.theme.PurpleDark
import ir.adicom.kamkam.ui.theme.PurpleLight


@Composable
fun OtherOne() {
    var count by remember { mutableIntStateOf(1) }
    val shoePrice = 80.0

    Box(
        Modifier
            .border(1.dp, Color.LightGray, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ImageSection(
                onDelete = {
                    count = 1
                }
            )
            Spacer(Modifier.height(16.dp))
            CounterSection(
                count = count,
                onInc = {
                    if (count < 9) count++
                },
                onDec = {
                    if (count > 1) count--
                }
            )
            Spacer(Modifier.height(16.dp))
            ButtonSection(price = shoePrice * count)
        }
    }
}

@Composable
fun ImageSection(onDelete: () -> Unit) {
    Row(
        Modifier
            .height(72.dp)
            .fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(72.dp)
                .background(PurpleLight, RoundedCornerShape(12.dp))
                .border(1.dp, PurpleDark, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Email, "", Modifier.size(32.dp), tint = PurpleDark)
        }
        Spacer(Modifier.width(12.dp))
        Column(
            Modifier
                .fillMaxHeight()
                .weight(1.0f), verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Text("Running Shoes", fontSize = 16.sp, fontWeight = FontWeight.Medium)
            Text("Size 42 . Black", fontSize = 12.sp, color = Color.Gray)
            Text("$ 80", fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Box(
            Modifier.fillMaxHeight()
        ) {
            IconButton(
                onClick = onDelete
            ) {
                Icon(
                    Icons.Default.Delete, "delete_icon", tint = Color.Red, modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
fun CounterSection(count: Int, onInc: () -> Unit, onDec: () -> Unit) {
    Row(
        Modifier
            .height(40.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(120.dp, 40.dp)
                .background(Color.Black, CircleShape)
        ) {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    Modifier
                        .size(32.dp)
                        .background(Color.White, CircleShape)
                        .clickable(onClick = onInc), contentAlignment = Alignment.Center
                ) {
                    Text("-", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
                Text(count.toString(), color = Color.White)
                Box(
                    Modifier
                        .size(32.dp)
                        .background(Color.White, CircleShape)
                        .clickable(onClick = onDec), contentAlignment = Alignment.Center
                ) {
                    Text("+", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text("Total", fontSize = 12.sp, color = Color.Gray)
            Text("$${count * 80}", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ButtonSection(price: Double) {
    Button(
        onClick = {},
        modifier = Modifier
            .height(48.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, BlueDark),
        colors = ButtonDefaults.buttonColors(
            containerColor = BlueLight, contentColor = BlueDark
        )
    ) {
        Text("Checkout . $price")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OtherOnePreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OtherOne()
    }
}