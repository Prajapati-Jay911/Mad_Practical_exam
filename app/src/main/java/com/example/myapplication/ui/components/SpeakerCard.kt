package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Speaker
import com.example.myapplication.ui.theme.ConferenceYellow
import com.example.myapplication.ui.theme.ConferencePurple
import com.example.myapplication.ui.theme.LightGray
import com.example.myapplication.ui.theme.DarkGray
import com.example.myapplication.ui.theme.TextGray

@Composable
fun SpeakerCard(
    speaker: Speaker,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .width(120.dp)
            .background(LightGray, RoundedCornerShape(12.dp))
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Avatar
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(ConferenceYellow)
                .border(3.dp, ConferencePurple, CircleShape)
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE0E0E0))
            ) {
                // Placeholder for avatar image - in real app, use AsyncImage
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = speaker.name.take(1),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkGray
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = speaker.name,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = DarkGray
        )
        
        Text(
            text = speaker.title,
            fontSize = 12.sp,
            color = TextGray
        )
    }
}

