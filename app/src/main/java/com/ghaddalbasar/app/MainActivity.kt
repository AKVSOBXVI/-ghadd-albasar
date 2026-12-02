package com.ghaddalbasar.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Dark = Color(0xFF06120F)
private val Panel = Color(0xFF0B1B16)
private val Green = Color(0xFF16D69A)
private val White = Color(0xFFF4F7F5)
private val Muted = Color(0xFF9BAAA4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GhaddApp()
        }
    }
}

@Composable
fun GhaddApp() {
    var page by remember { mutableStateOf("الرئيسية") }
    var gender by remember { mutableStateOf("النساء فقط") }
    var area by remember { mutableStateOf("الوجه بالكامل") }
    var strength by remember { mutableFloatStateOf(70f) }
    var protection by remember { mutableStateOf(false) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Dark)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🔒 محلي", color = Green, fontSize = 14.sp)
                    Text(
                        "غضّ البصر",
                        color = White,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text("◈", color = Green, fontSize = 28.sp)
                }

                Spacer(Modifier.height(28.dp))

                if (page == "الرئيسية") {
                    HomeScreen(
                        protection = protection,
                        onStart = { page = "الحماية" },
                        onToggle = { protection = !protection }
                    )
                } else {
                    SettingsScreen(
                        page = page,
                        gender = gender,
                        onGender = { gender = it },
                        area = area,
                        onArea = { area = it },
                        strength = strength,
                        onStrength = { strength = it },
                        protection = protection,
                        onToggle = { protection = !protection }
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF090E0C))
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                listOf("الإعدادات", "التطبيقات", "الحماية", "الرئيسية")
                    .forEach { item ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clickable { page = item }
                                .padding(horizontal = 8.dp)
                        ) {
                            Text(
                                when (item) {
                                    "الإعدادات" -> "⚙"
                                    "التطبيقات" -> "▦"
                                    "الحماية" -> "⬡"
                                    else -> "⌂"
                                },
                                color = if (page == item) Green else Muted,
                                fontSize = 25.sp
                            )
                            Text(
                                item,
                                color = if (page == item) Green else Muted,
                                fontSize = 12.sp
                            )
                        }
                    }
            }
        }
    }
}

@Composable
fun HomeScreen(
    protection: Boolean,
    onStart: () -> Unit,
    onToggle: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        PanelCard {
            Text("🔒 معالجة محلية دون إنترنت", color = Green)
            Spacer(Modifier.height(20.dp))
            Text(
                "درع ذكي لخصوصيتك البصرية",
                color = White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "إعداد خيارات التمويه ومناطق الحماية حسب اختيارك",
                color = Muted,
                fontSize = 15.sp
            )
            Spacer(Modifier.height(22.dp))
            GreenButton("ابدأ التمويه الآن", onStart)
        }

        PanelCard {
            Text("تشغيل درع الحماية المستمرة", color = White, fontSize = 19.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                if (protection) "وضع الحماية مفعّل" else "متوقف حالياً",
                color = Muted
            )
            Spacer(Modifier.height(14.dp))
            GreenButton(
                if (protection) "إيقاف الحماية" else "تفعيل الحماية",
                onToggle
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
            StatCard("👥", "0", "عناصر مموهة", Modifier.weight(1f))
            StatCard("▷", "0", "فيديوهات", Modifier.weight(1f))
            StatCard("▧", "0", "صور", Modifier.weight(1f))
        }

        Text("ابدأ الحماية الآن", color = White, fontSize = 23.sp)
        Text(
            "أدوات التمويه وإعدادات المعالجة",
            color = Muted
        )
    }
}

@Composable
fun SettingsScreen(
    page: String,
    gender: String,
    onGender: (String) -> Unit,
    area: String,
    onArea: (String) -> Unit,
    strength: Float,
    onStrength: (Float) -> Unit,
    protection: Boolean,
    onToggle: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        Text(page, color = White, fontSize = 27.sp, fontWeight = FontWeight.Bold)

        PanelCard {
            Text("اختيار الأشخاص", color = Green, fontSize = 19.sp)
            ChoiceRow("النساء فقط", gender == "النساء فقط") {
                onGender("النساء فقط")
            }
            ChoiceRow("الرجال فقط", gender == "الرجال فقط") {
                onGender("الرجال فقط")
            }
        }

        PanelCard {
            Text("منطقة التمويه", color = Green, fontSize = 19.sp)
            ChoiceRow("العينان فقط", area == "العينان فقط") {
                onArea("العينان فقط")
            }
            ChoiceRow("ملامح الوجه بالكامل (الشعر واضح)", area == "الوجه بالكامل") {
                onArea("الوجه بالكامل")
            }
            ChoiceRow("الجسم بالكامل", area == "الجسم بالكامل") {
                onArea("الجسم بالكامل")
            }
        }

        PanelCard {
            Text("قوة التمويه", color = Green, fontSize = 19.sp)
            Slider(
                value = strength,
                onValueChange = onStrength,
                valueRange = 10f..100f,
                colors = SliderDefaults.colors(
                    thumbColor = Green,
                    activeTrackColor = Green
                )
            )
            Text("${strength.toInt()}%", color = White)
        }

        PanelCard {
            Text(
                if (protection) "الحماية مفعّلة" else "الحماية متوقفة",
                color = White
            )
            Spacer(Modifier.height(12.dp))
            GreenButton(
                if (protection) "إيقاف" else "تشغيل",
                onToggle
            )
        }

        Text(
            "الإصدار 1.0",
            color = Muted,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun ChoiceRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = Green,
                unselectedColor = Muted
            )
        )
        Spacer(Modifier.width(8.dp))
        Text(label, color = White, fontSize = 16.sp)
    }
}

@Composable
fun PanelCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFF34443D), RoundedCornerShape(25.dp))
            .background(Panel, RoundedCornerShape(25.dp))
            .padding(20.dp),
        content = content
    )
}

@Composable
fun GreenButton(label: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Green,
            contentColor = Dark
        ),
        shape = RoundedCornerShape(18.dp)
    ) {
        Text(label, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun StatCard(
    symbol: String,
    number: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .border(1.dp, Color(0xFF34443D), RoundedCornerShape(20.dp))
            .background(Panel, RoundedCornerShape(20.dp))
            .padding(vertical = 20.dp, horizontal = 5.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(symbol, color = Green, fontSize = 24.sp)
        Text(number, color = White, fontSize = 27.sp)
        Text(label, color = Muted, fontSize = 11.sp)
    }
}
