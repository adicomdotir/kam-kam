package ir.adicom.kamkam.ui.practice

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Date


private val week = listOf(
    DayItem("M", "23", false),
    DayItem("T", "24", false),
    DayItem("W", "25", false),
    DayItem("T", "26", false),   // امروز
    DayItem("F", "27", true),
    DayItem("S", "28", true),
    DayItem("S", "29", true),
)

@Composable
fun PrThree() {
    var selectedDay by rememberSaveable { mutableIntStateOf(3) }
    // کلید: اندیس روز | مقدار: id عادت‌های انجام‌شده همون روز
    val completed = remember { mutableStateMapOf<Int, Set<Int>>() }

    Column(
        Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 24.dp)
    ) {
        Text("Today", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(2.dp))
        Text("Thu, Nov 26", fontSize = 12.sp, color = Color.Gray)
        Spacer(Modifier.height(16.dp))
        WeekStrip(week, selectedDay) { selectedDay = it }
        Spacer(Modifier.height(16.dp))
        // TODO: ProgressCard(done = ..., total = ...)
        // TODO: عنوان «Habits» و لیست عادت‌ها
    }
}

data class DayItem(val label: String, val date: String, val isFuture: Boolean)

@Composable
fun WeekStrip(days: List<DayItem>, selectedIndex: Int, onSelect: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        days.forEachIndexed { i, d ->
            DateChip(
                dayLabel = d.label,
                date = d.date,
                selected = i == selectedIndex,
                enabled = !d.isFuture,
                onClick = { onSelect(i) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun DateChip(
    dayLabel: String,
    date: String,
    selected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)
    val purple = Color(0xFF7F77DD)

    Column(
        modifier
            .height(64.dp)
            .alpha(if (enabled) 1f else 0.4f)
            .clip(shape)
            .background(if (selected) purple else Color.White, shape)
            .border(1.dp, if (selected) purple else Color.LightGray, shape)
            .selectable(
                selected = selected, enabled = enabled, role = Role.Tab, onClick = onClick
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            dayLabel,
            fontSize = 12.sp,
            color = if (selected) Color.White.copy(alpha = 0.8f) else Color.Gray
        )
        Spacer(Modifier.height(4.dp))
        Text(
            date,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = if (selected) Color.White else Color.Unspecified
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PrThreePreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PrThree()
    }
}