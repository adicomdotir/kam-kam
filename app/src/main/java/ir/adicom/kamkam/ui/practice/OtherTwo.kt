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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.adicom.kamkam.R
import ir.adicom.kamkam.ui.theme.PurpleDark
import ir.adicom.kamkam.ui.theme.PurpleLight
import java.util.Locale

data class Task(
    val title: String,
    val completed: Boolean
)

@Composable
fun OtherTwo() {
    var taskMsg by remember {
        mutableStateOf("")
    }
    val tasks by remember {
        mutableStateOf(
            mutableListOf(
                Task("My Task", false),
                Task("Other Task", true)
            )
        )
    }

    Column(
        Modifier
            .fillMaxWidth()
            .border(1.dp, Color.Gray, RoundedCornerShape(16.dp))
            .padding(top = 24.dp, bottom = 16.dp, start = 16.dp, end = 16.dp)
    ) {
        Text("My Tasks", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text("2 of 4 tasks", fontSize = 14.sp)
        Spacer(Modifier.height(16.dp))
        Row(Modifier.height(56.dp)) {
            OutlinedTextField(
                value = taskMsg,
                onValueChange = {
                    taskMsg = it
                },
                modifier = Modifier
                    .weight(1.0f)
                    .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
            )
            Spacer(Modifier.width(8.dp))
            Button(
                modifier = Modifier
                    .fillMaxHeight()
                    .size(56.dp),
                shape = RoundedCornerShape(12.dp),
                onClick = {

                }
            ) {
                Icon(Icons.Default.Add, "add_icon")
            }
        }
        Spacer(Modifier.height(16.dp))
        LazyColumn() {
            items(tasks) {
                TaskItem(it)
                Spacer(Modifier.height(8.dp))
            }
        }

    }
}

@Composable
fun TaskItem(task: Task) {
    Row(
        Modifier
            .fillMaxWidth()
            .height(56.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.completed,
            onCheckedChange = {}
        )
        Text(
            task.title,
            modifier = Modifier.weight(1.0f),
            textDecoration = if (task.completed) TextDecoration.LineThrough else TextDecoration.None
        )
        IconButton(
            onClick = {}
        ) {
            Icon(Icons.Default.Delete, "delete_icon", tint = Color.Red)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OtherTwoPreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OtherTwo()
    }
}