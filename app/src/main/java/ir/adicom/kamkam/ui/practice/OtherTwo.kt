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
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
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
import java.util.Locale


private const val MIN_QTY = 1
private const val MAX_QTY = 10

fun money(value: Double) = "$" + "%.2f".format(Locale.US, value)

@Composable
fun OtherOne() {
    var count by rememberSaveable { mutableIntStateOf(MIN_QTY) }
    val price = 80.0
    val total = price * count

    Column(
        Modifier
            .fillMaxWidth()
            .border(1.dp, Color.LightGray, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        ImageSection(onDelete = { count = MIN_QTY })
        Spacer(Modifier.height(16.dp))
        CounterSection(count = count, total = total, onCountChange = { count = it })
        Spacer(Modifier.height(16.dp))
        ButtonSection(total = total)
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
fun CounterSection(count: Int, total: Double, onCountChange: (Int) -> Unit) {
    Row(
        Modifier.fillMaxWidth().height(40.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        QuantityStepper(count, onCountChange)
        Column(horizontalAlignment = Alignment.End) {
            Text("Total", fontSize = 12.sp, color = Color.Gray)
            Text(money(total), fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun QuantityStepper(
    quantity: Int,
    onQuantityChange: (Int) -> Unit,
    min: Int = MIN_QTY,
    max: Int = MAX_QTY
) {
    Row(
        Modifier
            .size(120.dp, 40.dp)
            .border(1.dp, Color.LightGray, CircleShape)
            .padding(4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick = { onQuantityChange(quantity - 1) },
            enabled = quantity > min,
            modifier = Modifier.size(32.dp).background(Color(0xFFF1EFE8), CircleShape)
        ) { Icon(Icons.Default.Delete, "Decrease quantity", Modifier.size(18.dp)) }

        Text(quantity.toString(), fontSize = 16.sp, fontWeight = FontWeight.Medium)

        IconButton(
            onClick = { onQuantityChange(quantity + 1) },
            enabled = quantity < max,
            modifier = Modifier
                .size(32.dp)
                .background(if (quantity < max) PurpleDark else Color.LightGray, CircleShape),
            colors = IconButtonDefaults.iconButtonColors(
                contentColor = Color.White,
                disabledContentColor = Color.White
            )
        ) { Icon(Icons.Default.Add, "Increase quantity", Modifier.size(18.dp)) }
    }
}

@Composable
fun ButtonSection(total: Double) {
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth().height(48.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, BlueDark),
        colors = ButtonDefaults.buttonColors(containerColor = BlueLight, contentColor = BlueDark)
    ) { Text("Checkout · ${money(total)}", fontSize = 15.sp) }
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