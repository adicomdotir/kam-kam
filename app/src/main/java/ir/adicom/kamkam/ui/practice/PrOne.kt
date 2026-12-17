package ir.adicom.kamkam.ui.practice

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ir.adicom.kamkam.R
import ir.adicom.kamkam.ui.theme.PurpleDark
import ir.adicom.kamkam.ui.theme.PurpleLight
import java.util.Locale


@Composable
fun PrOne() {
    var following by rememberSaveable { mutableStateOf(false) }
    ProfileCard(following = following, onFollowClick = { following = !following })
}

@Composable
fun ProfileCard(
    following: Boolean,
    onFollowClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val followers = 1240 + if (following) 1 else 0   // مشتق‌شده، نه state جدا
    val blue = Color(0xFF185FA5)
    val buttonModifier = Modifier.fillMaxWidth().height(48.dp)

    Card(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(0.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE0E0E0))
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // بنر ۹۶dp + نصف آواتار ۳۶dp
            Box(Modifier.fillMaxWidth().height(132.dp)) {
                Box(Modifier.fillMaxWidth().height(96.dp).background(PurpleLight))
                Box(
                    Modifier
                        .align(Alignment.BottomCenter)
                        .size(72.dp)
                        .background(Color.White, CircleShape)   // حلقه
                        .padding(2.dp)
                        .background(Color(0xFFE1F5EE), CircleShape),
                    contentAlignment = Alignment.Center
                ) { Text("A", fontSize = 28.sp, color = Color(0xFF0F6E56)) }
            }
            Spacer(Modifier.height(12.dp))
            Text("Ali Rezaei", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text("@alirezaei", fontSize = 14.sp, color = Color.Gray)
            Spacer(Modifier.height(20.dp))

            Row(Modifier.fillMaxWidth().height(56.dp), verticalAlignment = Alignment.CenterVertically) {
                StatItem("48", "Posts", Modifier.weight(1f))
                VerticalDivider(Modifier.padding(vertical = 4.dp))
                StatItem("%,d".format(followers), "Followers", Modifier.weight(1f))
                VerticalDivider(Modifier.padding(vertical = 4.dp))
                StatItem("310", "Following", Modifier.weight(1f))
            }
            Spacer(Modifier.height(20.dp))

            Box(Modifier.padding(horizontal = 24.dp)) {
                if (following) {
                    OutlinedButton(
                        onClick = onFollowClick,
                        modifier = buttonModifier,
                        border = BorderStroke(1.dp, blue),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = blue)
                    ) {
                        Icon(Icons.Default.Check, null, Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Following", fontSize = 16.sp)
                    }
                } else {
                    Button(onClick = onFollowClick, modifier = buttonModifier) {
                        Text("Follow", fontSize = 16.sp)
                    }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun StatItem(value: String, label: String, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(label, fontSize = 12.sp, color = Color.Gray)
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PrOnePreview() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PrOne()
    }
}