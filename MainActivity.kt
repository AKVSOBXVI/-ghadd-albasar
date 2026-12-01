
package com.ghaddalbasar.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GhaddAlBasarApp()
        }
    }
}

@Composable
fun GhaddAlBasarApp() {
    var selectedMode by remember { mutableStateOf("النساء فقط") }
    var blurEnabled by remember { mutableStateOf(false) }
    var blurStrength by remember { mutableFloatStateOf(70f) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFF5F7F5)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Spacer(modifier = Modifier.height(25.dp))

                Text(
                    text = "غضّ البصر",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF176B50)
                )

                Text(
                    text = "حماية بصرك بطريقة ذكية",
                    color = Color.DarkGray,
                    fontSize = 16.sp
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("اختيار التمويه", fontWeight = FontWeight.Bold)

                        listOf("النساء فقط", "الرجال فقط").forEach { mode ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = selectedMode == mode,
                                    onClick = { selectedMode = mode }
                                )
                                Text(mode)
                            }
                        }
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text("قوة التمويه", fontWeight = FontWeight.Bold)

                        Slider(
                            value = blurStrength,
                            onValueChange = { blurStrength = it },
                            valueRange = 10f..100f
                        )

                        Text("${blurStrength.toInt()}%")
                    }
                }

                Button(
                    onClick = { blurEnabled = !blurEnabled },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (blurEnabled)
                            Color(0xFFB3261E)
                        else
                            Color(0xFF176B50)
                    )
                ) {
                    Text(
                        if (blurEnabled) "إيقاف" else "تشغيل",
                        fontSize = 18.sp
                    )
                }

                Text(
                    text = if (blurEnabled)
                        "وضع التشغيل مفعّل"
                    else
                        "التمويه متوقف",
                    color = Color.DarkGray
                )

                Text(
                    text = "الإصدار الأولي 1.0",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
