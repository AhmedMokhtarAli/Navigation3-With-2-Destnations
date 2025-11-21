package com.example.navigation3with2destnation.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.navigation3with2destnation.entity.Conversation


@Composable
fun ConversationListScreen(
    modifier: Modifier = Modifier,
    onConversationClick: (Conversation) -> Unit
) {
    val conversations = remember {
           listOf(
            Conversation("1", 1, Color(0xFF6A1B9A).value),
            Conversation("2", 2, Color(0xFF00897B).value),
            Conversation("3", 3, Color(0xFFD84315).value),
            Conversation("4", 4, Color(0xFF1565C0).value),
            Conversation("5", 5, Color(0xFF8E24AA).value),
            Conversation("6", 6, Color(0xFF43A047).value),
            Conversation("7", 7, Color(0xFFEF6C00).value),
            Conversation("8", 8, Color(0xFF1E88E5).value),
            Conversation("9", 9, Color(0xFF5E35B1).value),
            Conversation("10", 10, Color(0xFF00897B).value),
            Conversation("11", 11, Color(0xFFC62828).value),
            Conversation("12", 12, Color(0xFF2E7D32).value),
            Conversation("13", 13, Color(0xFFAD1457).value),
            Conversation("14", 14, Color(0xFF0277BD).value),
            Conversation("15", 15, Color(0xFF6D4C41).value),
            Conversation("16", 16, Color(0xFF4527A0).value),
            Conversation("17", 17, Color(0xFF00838F).value),
            Conversation("18", 18, Color(0xFF558B2F).value),
            Conversation("19", 19, Color(0xFFE65100).value),
            Conversation("20", 20, Color(0xFF3949AB).value)
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Conversations",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn {
            items(conversations) { conversation ->
                ConversationListItem(
                    conversation = conversation,
                    onClick = { onConversationClick(conversation) }
                )
            }
        }
    }
}

@Composable
private fun ConversationListItem(
    conversation: Conversation,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Avatar with custom color
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(conversation.toColor(), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = conversation.number.toString(),
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = "Conversation #${conversation.number}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Tap to view messages…",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
