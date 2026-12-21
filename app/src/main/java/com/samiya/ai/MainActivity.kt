package com.samiya.ai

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
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { SamiyaHome() } }
}

@Composable
fun SamiyaHome() {
 var prompt by remember { mutableStateOf("") }
 var reply by remember { mutableStateOf("আমি SAMIYA AI। তোমার সহকারী হিসেবে প্রস্তুত।") }
 val bg = Brush.verticalGradient(listOf(Color(0xFF090D20), Color(0xFF17113B), Color(0xFF071B2A)))
 MaterialTheme(colorScheme = darkColorScheme(primary = Color(0xFF7CDBFF), secondary = Color(0xFFD58BFF))) {
  Box(Modifier.fillMaxSize().background(bg).padding(22.dp)) {
   Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(18.dp)) {
    Text("SAMIYA AI", color=Color(0xFF8DE8FF), fontSize=30.sp, fontWeight=FontWeight.ExtraBold)
    Text("YOUR SMART AI COMPANION", color=Color.LightGray, fontSize=11.sp, letterSpacing=2.sp)
    Box(Modifier.fillMaxWidth().weight(1f), contentAlignment=Alignment.Center) {
     Column(horizontalAlignment=Alignment.CenterHorizontally, verticalArrangement=Arrangement.spacedBy(12.dp)) {
      Box(Modifier.size(156.dp).background(Brush.radialGradient(listOf(Color(0xFF5DDAFF),Color(0xFF7447C8),Color.Transparent)), RoundedCornerShape(100.dp)), contentAlignment=Alignment.Center) { Text("S", color=Color.White, fontSize=76.sp, fontWeight=FontWeight.Black) }
      Text("হ্যালো! কীভাবে সাহায্য করব?", color=Color.White, fontSize=19.sp, fontWeight=FontWeight.SemiBold)
     }
    }
    Card(colors=CardDefaults.cardColors(containerColor=Color(0xCC171F3B)), shape=RoundedCornerShape(20.dp)) { Text(reply, Modifier.padding(18.dp), color=Color.White) }
    OutlinedTextField(value=prompt,onValueChange={prompt=it}, modifier=Modifier.fillMaxWidth(), placeholder={Text("আমাকে কিছু জিজ্ঞেস করো…")}, singleLine=true)
    Button(onClick={ reply = if(prompt.isBlank()) "তোমার প্রশ্নটি লিখে পাঠাও।" else "তোমার বার্তা পেয়েছি: $prompt\nAI সার্ভার সংযুক্ত হলে আমি উত্তর দিতে পারব।"; prompt="" }, modifier=Modifier.fillMaxWidth()) { Text("পাঠাও") }
   }
  }
 }
}
