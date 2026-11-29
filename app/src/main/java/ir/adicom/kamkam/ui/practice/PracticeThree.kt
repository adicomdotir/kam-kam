package ir.adicom.kamkam.ui.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val BlueLight = Color(0xFF85B7EB)
val BlueDark = Color(0xFF378ADD)

@Composable
fun PracticeThree() {
    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        PartOne()
        Spacer(Modifier.height(16.dp))
        PartTwo()
        Spacer(Modifier.height(24.dp))
        PartThree()
        Spacer(Modifier.height(24.dp))
        PartFour()
    }
}

@Composable
fun PartOne() {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column() {
            Text("Chicago", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text("Thu, Nov 26", fontSize = 12.sp)
        }
        Box(
            Modifier
                .size(40.dp)
                .background(Color.Red, CircleShape)
        )
    }
}

@Composable
fun PartTwo() {
    Box(
        Modifier
            .height(140.dp)
            .fillMaxWidth()
            .background(BlueLight, RoundedCornerShape(24.dp))
            .border(2.dp, BlueDark, RoundedCornerShape(24.dp))
            .padding(16.dp)
    ) {
        Column() {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("18°", fontSize = 56.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Box(
                    Modifier
                        .size(64.dp)
                        .background(Color.Green),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Warning, "")
                }
            }
            Text("Partly cloudy", fontSize = 14.sp,  color = Color.White)
            Text("H:21° L:12°", fontSize = 12.sp,  color = Color.White)
        }
    }
}

@Composable
fun PartThree() {
    Text("Hourly", fontSize = 16.sp)
    LazyRow(
        Modifier.padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(10) {
            RowItem()
        }
    }
}

@Composable
fun RowItem() {
    Box(
        Modifier.size(64.dp, 96.dp)
            .background(BlueLight, RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        Column() {
            Text("Now")
            Icon(Icons.Default.Lock, "")
            Text("18°")
        }
    }
}

@Composable
fun PartFour() {
    Text("Details", fontSize = 16.sp)
    LazyVerticalGrid(
        columns = GridCells.FixedSize(12.dp)
    ) { 
        items(10) {
            Text("item $it")
        }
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