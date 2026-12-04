package com.calyrox.calyx

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.calyrox.calyx.ui.theme.CalyxTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalyxTheme {
                CalyxApp()
            }
        }
    }
}

private data class SampleChat(
    val initials: String,
    val name: String,
    val message: String,
    val time: String,
    val unread: Int = 0,
    val color: Color
)

private val sampleChats = listOf(
    SampleChat("AM", "Amina", "Are we still meeting today?", "09:42", 2, Color(0xFF5C8DFF)),
    SampleChat("DK", "David K.", "The files have been sent.", "Yesterday", 0, Color(0xFF9A72E8)),
    SampleChat("TO", "Team Orbit", "You: Thanks, everyone.", "Mon", 4, Color(0xFF19A88A)),
    SampleChat("ZS", "Zara", "That sounds good!", "Sun", 0, Color(0xFFE58A55))
)

@Composable
private fun CalyxApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Chats", "Calls", "Contacts", "Settings")

    Scaffold(
        containerColor = Color(0xFF0B1020),
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF111A2D)) {
                tabs.forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = {
                            Text(
                                listOf("●", "◉", "◌", "⚙")[index],
                                fontSize = 18.sp
                            )
                        },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0B1020))
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 22.dp, bottom = 22.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        "CALYX",
                        color = Color(0xFF8BA8FF),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 3.sp
                    )
                    Text(
                        tabs[selectedTab],
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF1D2A47)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("+", color = Color(0xFF9DB4FF), fontSize = 28.sp)
                }
            }

            if (selectedTab == 0) {
                Surface(
                    color = Color(0xFF151F35),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 20.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            "Your conversations",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "Private communication, brought together.",
                            color = Color(0xFF9AA8C2),
                            fontSize = 13.sp,
                            modifier = Modifier.padding(top = 5.dp)
                        )
                    }
                }

                Text(
                    "RECENT MESSAGES",
                    color = Color(0xFF7F8DA8),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    items(sampleChats) { chat -> ChatRow(chat) }
                }
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "${tabs[selectedTab]} will be added in a later build.",
                        color = Color(0xFF9AA8C2)
                    )
                }
            }
        }
    }
}

@Composable
private fun ChatRow(chat: SampleChat) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable { }
            .padding(vertical = 12.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .background(chat.color),
            contentAlignment = Alignment.Center
        ) {
            Text(
                chat.initials,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 13.dp)
        ) {
            Text(
                chat.name,
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                chat.message,
                color = Color(0xFF9AA8C2),
                fontSize = 13.sp,
                maxLines = 1
            )
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(
                chat.time,
                color = Color(0xFF7F8DA8),
                fontSize = 11.sp
            )
            if (chat.unread > 0) {
                Box(
                    modifier = Modifier
                        .padding(top = 5.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF6E91FF))
                        .padding(horizontal = 7.dp, vertical = 3.dp)
                ) {
                    Text(
                        chat.unread.toString(),
                        color = Color.White,
                        fontSize = 10.sp
                    )
                }
            }
        }
    }
}
