
package com.nexora.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NexoraApp()
        }
    }
}

private val Background = Color(0xFF080B16)
private val Cyan = Color(0xFF48E5FF)
private val Purple = Color(0xFF9875FF)

@Composable
fun NexoraApp() {
    var selected by remember { mutableStateOf("Home") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Background)
                .padding(20.dp)
        ) {
            Text(
                "N E X O R A",
                color = Cyan,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "PERSONAL INTELLIGENCE SYSTEM",
                color = Color.LightGray,
                fontSize = 10.sp
            )

            Spacer(Modifier.height(30.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .background(
                        Brush.linearGradient(
                            listOf(
                                Color(0xFF172C50),
                                Color(0xFF30204E),
                                Color(0xFF10172D)
                            )
                        ),
                        RoundedCornerShape(24.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("◉", color = Cyan, fontSize = 64.sp)
                    Text(
                        "NEXORA CORE",
                        color = Color.White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text("SYSTEM READY", color = Cyan, fontSize = 11.sp)
                }
            }

            Spacer(Modifier.height(25.dp))

            Text(
                "COMMAND CENTER",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(14.dp))

            val items = listOf(
                "Intelligence" to "AI Assistant",
                "Missions" to "Manage Your Goals",
                "Scanner" to "Understand Your World",
                "Memory" to "Personal Knowledge"
            )

            items.forEach { (title, subtitle) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF171E31)
                    ),
                    shape = RoundedCornerShape(16.dp),
                    onClick = { selected = title }
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(title, color = Cyan, fontSize = 17.sp)
                        Text(subtitle, color = Color.LightGray, fontSize = 12.sp)
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            Text(
                "ACTIVE SECTION: $selected",
                color = Purple,
                fontSize = 12.sp
            )

            Text(
                "NEXORA • VERSION 1.0",
                color = Color.Gray,
                fontSize = 10.sp
            )
        }
    }
}
