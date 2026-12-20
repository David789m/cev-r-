package com.gamelingo.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Neon = Color(0xFF39FF88)
private val Background = Color(0xFF080B12)
private val Panel = Color(0xFF121A27)
private val Muted = Color(0xFF9AA8B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                GameLingoHome(
                    onOverlayPermission = {
                        if (!Settings.canDrawOverlays(this)) {
                            val intent = Intent(
                                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                Uri.parse("package:$packageName")
                            )
                            startActivity(intent)
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun GameLingoHome(onOverlayPermission: () -> Unit) {
    var autoTranslate by remember { mutableStateOf(true) }
    var offlineMode by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF101C2A), Background, Color(0xFF080B12))
                    )
                )
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Spacer(Modifier.height(10.dp))
            Text(
                "GAMELINGO",
                color = Neon,
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 4.sp
            )
            Text(
                "Oyununu kendi dilinde yaşa.",
                color = Color.White,
                fontSize = 27.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                "İngilizce oyun metinlerini seçtiğin alanda algıla ve Türkçeye çevir.",
                color = Muted,
                fontSize = 14.sp,
                lineHeight = 21.sp
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, Neon.copy(alpha = 0.55f), RoundedCornerShape(20.dp))
                    .background(Panel, RoundedCornerShape(20.dp))
                    .padding(18.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("CANLI ÇEVİRİ", color = Neon, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.weight(1f))
                        Text("HAZIRLIK", color = Muted, fontSize = 11.sp)
                    }
                    Text(
                        "Find the ancient key",
                        color = Color.White,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "Antik anahtarı bul",
                        color = Neon,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Bu örnek, oyun üzerinde aynı konuma yerleştirilecek çeviri görünümünü temsil eder.",
                        color = Muted,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            SettingRow(
                title = "Yeni metinleri otomatik çevir",
                subtitle = "Seçilen bölgedeki yazıları takip et",
                checked = autoTranslate,
                onCheckedChange = { autoTranslate = it }
            )
            SettingRow(
                title = "Çevrimdışı modu tercih et",
                subtitle = "İnternet yokken cihaz içi çeviriye geç",
                checked = offlineMode,
                onCheckedChange = { offlineMode = it }
            )

            Button(
                onClick = onOverlayPermission,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Neon,
                    contentColor = Color(0xFF06110A)
                )
            ) {
                Text("ÜSTTE GÖSTERİM İZNİNİ AYARLA", fontWeight = FontWeight.Black)
            }

            Text(
                "Sonraki geliştirme: ekran yakalama, parmakla bölge seçimi ve OCR.",
                color = Muted,
                fontSize = 12.sp,
                lineHeight = 18.sp
            )
            Spacer(Modifier.weight(1f))
            Text(
                "GAME LINGO  •  ANDROID  •  V0.1.0",
                color = Color(0xFF647386),
                fontSize = 10.sp,
                letterSpacing = 1.5.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
private fun SettingRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Panel, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
