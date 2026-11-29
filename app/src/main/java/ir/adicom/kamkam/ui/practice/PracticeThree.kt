package ir.adicom.kamkam.ui.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val BlueLight = Color(0xFF85B7EB)
val BlueDark = Color(0xFF378ADD)

data class HourForecast(val time: String, val temp: Int, val icon: ImageVector)
data class Detail(val label: String, val value: String)

private val hours = listOf(
    HourForecast("Now", 18, Icons.Default.AccountBox),
    HourForecast("1 PM", 19, Icons.Default.LocationOn),
    HourForecast("2 PM", 20, Icons.Default.AccountBox),
    HourForecast("3 PM", 20, Icons.Default.LocationOn),
    HourForecast("4 PM", 18, Icons.Default.AccountBox),
    HourForecast("5 PM", 15, Icons.Default.LocationOn),
)
private val details = listOf(
    Detail("Humidity", "64%"), Detail("Wind", "12 km/h"),
    Detail("UV index", "3"), Detail("Visibility", "10 km")
)

@Composable
fun PracticeThree() {
    var selected by remember { mutableIntStateOf(0) }
    val side = Modifier.padding(horizontal = 16.dp)

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 16.dp)
    ) {
        WeatherHeader(side)
        Spacer(Modifier.height(16.dp))
        MainCard(hours[selected], side)
        Spacer(Modifier.height(24.dp))

        Text("Hourly", fontSize = 16.sp, fontWeight = FontWeight.Medium, modifier = side)
        Spacer(Modifier.height(12.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(hours) { i, h ->
                HourChip(h, isSelected = i == selected) { selected = i }
            }
        }
        Spacer(Modifier.height(24.dp))

        Text("Details", fontSize = 16.sp, fontWeight = FontWeight.Medium, modifier = side)
        Spacer(Modifier.height(12.dp))
        Column(side, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            details.chunked(2).forEach { pair ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    pair.forEach { DetailCell(it, Modifier.weight(1f)) }
                }
            }
        }
    }
}

@Composable
fun WeatherHeader(modifier: Modifier = Modifier) {
    Row(
        modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Chicago", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(4.dp))
                Icon(Icons.Default.LocationOn, null, Modifier.size(16.dp))
            }
            Spacer(Modifier.height(2.dp))
            Text("Thu, Nov 26", fontSize = 12.sp, color = Color.Gray)
        }
        Box(
            Modifier.size(40.dp).border(1.dp, Color.LightGray, CircleShape),
            contentAlignment = Alignment.Center
        ) { Icon(Icons.Default.Search, "Search", Modifier.size(20.dp)) }
    }
}

@Composable
fun MainCard(hour: HourForecast, modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(140.dp)
            .background(
                Brush.linearGradient(listOf(Color(0xFF85B7EB), Color(0xFF378ADD))),
                RoundedCornerShape(24.dp)
            )
            .padding(16.dp)
    ) {
        Column(Modifier.align(Alignment.CenterStart)) {
            Text("${hour.temp}°", fontSize = 56.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text("Partly cloudy", fontSize = 14.sp, color = Color.White.copy(alpha = 0.8f))
            Text("H:21° L:12°", fontSize = 12.sp, color = Color.White.copy(alpha = 0.8f))
        }
        Icon(
            hour.icon, null,
            tint = Color.White,
            modifier = Modifier.size(64.dp).align(Alignment.CenterEnd)
        )
    }
}

@Composable
fun HourChip(h: HourForecast, isSelected: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(16.dp)
    val blue = Color(0xFF378ADD)
    Column(
        Modifier
            .size(64.dp, 96.dp)
            .clip(shape)
            .background(if (isSelected) blue else Color.White, shape)
            .border(1.dp, if (isSelected) blue else Color.LightGray, shape)
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        val fg = if (isSelected) Color.White else Color.Black
        Text(h.time, fontSize = 12.sp, color = fg)
        Icon(h.icon, null, Modifier.size(24.dp), tint = fg)
        Text("${h.temp}°", fontSize = 15.sp, fontWeight = FontWeight.Medium, color = fg)
    }
}

@Composable
fun DetailCell(d: Detail, modifier: Modifier = Modifier) {
    Column(
        modifier
            .height(72.dp)
            .border(1.dp, Color.LightGray, RoundedCornerShape(16.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(d.label, fontSize = 12.sp, color = Color.Gray)
        Text(d.value, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PracticeThreePreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PracticeThree()
    }
}