package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.ScheduleItem
import com.example.myapplication.ui.theme.ConferencePurple
import com.example.myapplication.ui.theme.LightGray
import com.example.myapplication.ui.theme.DarkGray
import com.example.myapplication.ui.theme.TextGray
import com.example.myapplication.ui.theme.ConferencePurpleLight

@Composable
fun ScheduleItemCard(
    item: ScheduleItem,
    onItemClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (item.isExpanded) ConferencePurpleLight else LightGray
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor, RoundedCornerShape(12.dp))
            .clickable { onItemClick() }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.time,
                    fontSize = 14.sp,
                    color = ConferencePurple,
                    fontWeight = FontWeight.Medium
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = item.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkGray
                )
                
                Text(
                    text = item.type.name,
                    fontSize = 12.sp,
                    color = TextGray
                )
                
                if (item.isExpanded) {
                    item.detailedInfo?.let {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Detailed Info: $it",
                            fontSize = 13.sp,
                            color = TextGray
                        )
                    }
                    
                    item.location?.let {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = it,
                            fontSize = 13.sp,
                            color = TextGray
                        )
                    }
                }
            }
            
            Icon(
                imageVector = if (item.isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                contentDescription = if (item.isExpanded) "Collapse" else "Expand",
                tint = DarkGray,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

