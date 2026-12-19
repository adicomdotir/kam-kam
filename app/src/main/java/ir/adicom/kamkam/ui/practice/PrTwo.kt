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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


data class FaqEntry(val id: Int, val question: String, val answer: String)

private val faqs = listOf(
    FaqEntry(1, "Reset password?", "Open Settings, tap Security and choose Reset password. We will email you a link."),
    FaqEntry(2, "Change my plan?", "Go to Settings > Subscription, pick a new plan and confirm. It applies from the next billing cycle."),
    FaqEntry(3, "Delete account?", "Open Settings > Account and tap Delete account. This cannot be undone."),
    FaqEntry(4, "Contact support?", "Write to support@example.com. We usually reply within one business day."),
    FaqEntry(5, "Export my data?", "Settings > Privacy > Export data. The file is sent to your email."),
)

@Composable
fun PrTwo() {
    var expandedId by rememberSaveable { mutableStateOf<Int?>(null) }

    Column(
        Modifier.fillMaxSize().padding(start = 16.dp, end = 16.dp, top = 24.dp)
    ) {
        Text("FAQ", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(faqs, key = { it.id }) { faq ->
                val expanded = faq.id == expandedId
                FaqRow(
                    faq = faq,
                    expanded = expanded,
                    onClick = { expandedId = if (expanded) null else faq.id }
                )
            }
        }
    }
}

@Composable
fun FaqRow(faq: FaqEntry, expanded: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(16.dp)
    val purple = Color(0xFF7F77DD)
    val borderColor by animateColorAsState(if (expanded) purple else Color.LightGray, label = "border")
    val angle by animateFloatAsState(if (expanded) 180f else 0f, label = "arrow")

    Column(
        Modifier
            .fillMaxWidth()
            .animateContentSize()                 // اول از همه، تا border و clip هم با انیمیشن بزرگ بشن
            .clip(shape)
            .border(if (expanded) 1.5.dp else 1.dp, borderColor, shape)
            .clickable(onClick = onClick)
            .semantics { stateDescription = if (expanded) "Expanded" else "Collapsed" }
    ) {
        Row(
            Modifier.fillMaxWidth().height(56.dp).padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                faq.question,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            Icon(
                Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = if (expanded) purple else Color.Gray,
                modifier = Modifier.size(24.dp).rotate(angle)
            )
        }
        if (expanded) {
            Text(
                faq.answer,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = Color.Gray,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
            )
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PrTwoPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PrTwo()
    }
}