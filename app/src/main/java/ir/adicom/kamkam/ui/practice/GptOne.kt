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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch


@Composable
fun GptOne() {

    var messagesEnabled by remember { mutableStateOf(true) }
    var emailEnabled by remember { mutableStateOf(false) }
    var promotionsEnabled by remember { mutableStateOf(true) }

    val allNotifications =
        messagesEnabled || emailEnabled || promotionsEnabled

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },
        containerColor = Color(0xFFF7F7F8)
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            MainText("Notifications")

            Spacer(Modifier.height(16.dp))

            SecondText("Manage your notification preferences")

            Spacer(Modifier.height(16.dp))

            // All Notifications Card

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            "All Notifications",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )

                        SecondText(
                            "Enable or disable all notifications"
                        )
                    }

                    Switch(
                        checked = allNotifications,
                        onCheckedChange = { enabled ->
                            messagesEnabled = enabled
                            emailEnabled = enabled
                            promotionsEnabled = enabled
                        }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "NOTIFICATION TYPES",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )

            Spacer(Modifier.height(12.dp))

            // Notification Types Card

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(228.dp),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                ) {

                    NotificationOption(
                        title = "Messages",
                        description = "New messages and replies",
                        checked = messagesEnabled,
                        modifier = Modifier.weight(1f),
                        onCheckedChange = {
                            messagesEnabled = it
                        }
                    )

                    HorizontalDivider()

                    NotificationOption(
                        title = "Email Updates",
                        description = "Important account updates",
                        checked = emailEnabled,
                        modifier = Modifier.weight(1f),
                        onCheckedChange = {
                            emailEnabled = it
                        }
                    )

                    HorizontalDivider()

                    NotificationOption(
                        title = "Promotions",
                        description = "Offers and special discounts",
                        checked = promotionsEnabled,
                        modifier = Modifier.weight(1f),
                        onCheckedChange = {
                            promotionsEnabled = it
                        }
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            "Changes saved successfully"
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Save Changes")
            }
        }
    }
}

@Composable
fun NotificationOption(
    title: String,
    description: String,
    checked: Boolean,
    modifier: Modifier = Modifier,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            SecondText(description)
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange
        )
    }
}

@Composable
fun MainText(title: String) {
    Text(
        text = title,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun SecondText(title: String) {
    Text(
        text = title,
        fontSize = 13.sp,
        color = Color.Gray
    )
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