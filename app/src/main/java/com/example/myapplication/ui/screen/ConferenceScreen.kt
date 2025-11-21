package com.example.myapplication.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.*
import com.example.myapplication.ui.components.ReviewCard
import com.example.myapplication.ui.components.ScheduleItemCard
import com.example.myapplication.ui.components.SpeakerCard
import com.example.myapplication.ui.theme.*

@Composable
fun ConferenceScreen() {
    var selectedFilter by remember { mutableStateOf(ScheduleType.ALL) }
    var expandedItems by remember { mutableStateOf<Set<Int>>(emptySet()) }
    
    val speakers = listOf(
        Speaker("Dr. Emily Chen", "AI Researcher"),
        Speaker("Jake Wharton", "Android GDE"),
        Speaker("Sarah Connor", "Security Expert")
    )
    
    val scheduleItems = remember {
        listOf(
            ScheduleItem("9:00 AM", "Opening Ceremony", ScheduleType.ALL, 
                "Kick-off the event with a welcoming speech.", "Room 304 - East Wing"),
            ScheduleItem("10:00 AM", "The Future of AI", ScheduleType.KEYNOTE,
                "Keynote by Dr. Emily Chen on Generative AI trends.", "Room 304 - East Wing"),
            ScheduleItem("11:30 AM", "Kotlin Multiplatform", ScheduleType.WORKSHOP,
                "Hands-on workshop for mobile developers sharing code.", "Room 304 - East Wing"),
            ScheduleItem("1:00 PM", "Lunch & Connect", ScheduleType.NETWORKING,
                "Gourmet lunch provided for all attendees.", "Room 304 - East Wing"),
            ScheduleItem("2:30 PM", "Cloud Scalability", ScheduleType.WORKSHOP)
        )
    }
    
    val reviews = listOf(
        Review("Alice Johnson", 5, "Great event! Well-organized."),
        Review("Bob Smith", 4, "Loved the keynote!"),
        Review("Charlie Davis", 3, "Workshops were crowded.")
    )
    
    val filteredSchedule = scheduleItems.filter {
        selectedFilter == ScheduleType.ALL || it.type == selectedFilter
    }
    
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
        // Header Image
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF1A1A2E),
                                Color(0xFF16213E)
                            )
                        )
                    )
            ) {
                // Simulated conference hall background
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Tech Conference 2025",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
        
        // Event Details
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Tech Conference 2025",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGray
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Mehsana, Gujarat | 2.5 km away",
                    fontSize = 14.sp,
                    color = TextGray
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Join us for a deep dive into the future of technology.",
                    fontSize = 14.sp,
                    color = TextGray
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(ConferencePink, RoundedCornerShape(4.dp))
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Live Updates Active",
                        fontSize = 14.sp,
                        color = Green,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
        
        // Featured Speakers
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Featured Speakers",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(speakers.size) { index ->
                        SpeakerCard(speaker = speakers[index])
                    }
                }
            }
        }
        
        // Schedule Section
        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Schedule",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                // Filter Buttons
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ScheduleType.values().forEach { type ->
                        FilterButton(
                            text = type.name,
                            isSelected = selectedFilter == type,
                            onClick = { selectedFilter = type }
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Schedule Items
                filteredSchedule.forEachIndexed { index, item ->
                    val originalIndex = scheduleItems.indexOf(item)
                    ScheduleItemCard(
                        item = item.copy(
                            isExpanded = expandedItems.contains(originalIndex)
                        ),
                        onItemClick = {
                            expandedItems = if (expandedItems.contains(originalIndex)) {
                                expandedItems - originalIndex
                            } else {
                                expandedItems + originalIndex
                            }
                        },
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
            }
        }
        
        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        // Reviews Section
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Reviews",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                
                reviews.forEach { review ->
                    ReviewCard(
                        review = review,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
            }
        }
        }
        
        // Bottom Action Buttons
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ConferenceBlue
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Buy Tickets",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Button(
                onClick = { },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .border(1.dp, ConferenceBlue, RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Calendar",
                    color = ConferenceBlue,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun FilterButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(
                if (isSelected) ConferencePurpleLight else Color.White,
                RoundedCornerShape(8.dp)
            )
            .then(
                if (!isSelected) {
                    Modifier.border(1.dp, MediumGray, RoundedCornerShape(8.dp))
                } else {
                    Modifier
                }
            )
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) ConferencePurple else DarkGray
        )
    }
}

