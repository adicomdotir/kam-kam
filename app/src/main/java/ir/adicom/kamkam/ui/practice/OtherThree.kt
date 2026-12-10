package ir.adicom.kamkam.ui.practice

import android.widget.Space
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.adicom.kamkam.R
import ir.adicom.kamkam.ui.theme.PurpleDark
import ir.adicom.kamkam.ui.theme.PurpleLight
import java.util.Locale

data class Contact(
    val id: Int,
    val name: String,
    val phone: String,
    val group: String,
    val favorite: Boolean = false
)

enum class ContactFilter(val label: String) {
    All("All"), Favorites("Favorites"), Work("Work"), Family("Family")
}

private fun Contact.matches(query: String, filter: ContactFilter): Boolean {
    val queryOk = query.isBlank() || name.contains(query.trim(), ignoreCase = true)
    val filterOk = when (filter) {
        ContactFilter.All -> true
        ContactFilter.Favorites -> favorite
        ContactFilter.Work -> group == "Work"
        ContactFilter.Family -> group == "Family"
    }
    return queryOk && filterOk
}

@Composable
fun OtherThree() {
    var query by rememberSaveable { mutableStateOf("") }
    var filter by rememberSaveable { mutableStateOf(ContactFilter.All) }
    val contacts = remember {
        mutableStateListOf(
            Contact(1, "Alice Johnson", "555-0101", "Work", true),
            Contact(2, "Ben Carter", "555-0102", "Family"),
            Contact(3, "Chloe Davis", "555-0103", "Work", true),
            Contact(4, "David Kim", "555-0104", "Family"),
            Contact(5, "Emma Stone", "555-0105", "Work"),
            Contact(6, "Frank Miller", "555-0106", "Family", true),
            Contact(7, "Grace Lee", "555-0107", "Work"),
            Contact(8, "Henry Adams", "555-0108", "Family"),
        )
    }

    // لیست فیلترشده ذخیره نمیشه؛ هر بار از روی سه state بالا حساب میشه
    val visible = contacts.filter { it.matches(query, filter) }
    val side = Modifier.padding(horizontal = 16.dp)

    Column(Modifier.fillMaxSize().padding(top = 24.dp)) {
        Text("Contacts", fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = side)
        Spacer(Modifier.height(16.dp))

        BasicTextField(
            value = query,
            onValueChange = { query = it },
            singleLine = true,
            textStyle = TextStyle(fontSize = 15.sp, color = LocalContentColor.current),
            modifier = side.fillMaxWidth().height(48.dp).border(1.dp, Color.LightGray, CircleShape),
            decorationBox = { inner ->
                Row(Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Search, null, Modifier.size(24.dp), tint = Color.Gray)
                    Spacer(Modifier.width(12.dp))
                    Box(Modifier.weight(1f)) {
                        if (query.isEmpty()) Text("Search contacts", fontSize = 15.sp, color = Color.Gray)
                        inner()
                    }
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }, modifier = Modifier.size(24.dp)) {
                            Icon(Icons.Default.Close, "Clear search", Modifier.size(18.dp))
                        }
                    }
                }
            }
        )
        Spacer(Modifier.height(12.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(ContactFilter.entries) { f ->
                FilterChip(
                    selected = f == filter,
                    onClick = { filter = f },
                    label = { Text(f.label, fontSize = 13.sp) },
                    shape = RoundedCornerShape(16.dp)
                )
            }
        }
        Spacer(Modifier.height(16.dp))

        Text(
            if (visible.size == 1) "1 result" else "${visible.size} results",
            fontSize = 12.sp, color = Color.Gray, modifier = side
        )
        Spacer(Modifier.height(8.dp))

        if (visible.isEmpty()) {
            Text(
                if (query.isBlank()) "No contacts found" else "No results for \"${query.trim()}\"",
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(top = 32.dp)
            )
        } else {
            LazyColumn(Modifier.weight(1f), contentPadding = PaddingValues(horizontal = 16.dp)) {
                itemsIndexed(visible, key = { _, c -> c.id }) { index, c ->
                    Column {
                        ContactItem(c) {
                            val i = contacts.indexOfFirst { it.id == c.id }
                            if (i >= 0) contacts[i] = c.copy(favorite = !c.favorite)
                        }
                        if (index < visible.lastIndex) {
                            HorizontalDivider(Modifier.padding(start = 52.dp), color = Color.LightGray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ContactItem(contact: Contact, onFavoriteClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().height(64.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(40.dp).background(PurpleDark, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                contact.name.first().uppercase(),
                color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium
            )
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(contact.name, fontSize = 16.sp, fontWeight = FontWeight.Medium)
            Text("${contact.group} · ${contact.phone}", fontSize = 12.sp, color = Color.Gray)
        }
        IconButton(onClick = onFavoriteClick) {
            Icon(
                if (contact.favorite) Icons.Default.Star else Icons.Default.Face,
                contentDescription = if (contact.favorite) "Remove from favorites" else "Add to favorites",
                tint = if (contact.favorite) Color(0xFFEF9F27) else Color.Gray
            )
        }
    }
}

                @Preview(showBackground = true, showSystemUi = true)
                @Composable
                fun OtherThreePreview() {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .systemBarsPadding(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        OtherThree()
                    }
                }