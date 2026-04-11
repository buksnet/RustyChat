package com.buksnet.rustychat.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.buksnet.rustychat.models.Message
import com.buksnet.rustychat.utils.formatToTime


@Composable
fun MessageBubble(message: Message, userId: Int, showAuthor: Boolean = true) {
    val isMine = message.author_id == userId
    val bubbleColor = if (isMine) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    val textColor = if (isMine) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentSize(
                align = if (isMine) Alignment.TopEnd else Alignment.TopStart
            )
    ) {
        Box(
            modifier = Modifier
                .align(if (isMine) Alignment.BottomEnd else Alignment.BottomStart)
                .size(15.dp)
                .background(bubbleColor)
        )
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = bubbleColor,
            shadowElevation = 0.dp,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Row(
                modifier = Modifier
                    .padding(12.dp, 6.dp)
                    .fillMaxHeight()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                ) {
                    if (!isMine && showAuthor) {
                        Text(
                            text = message.author,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(1.dp))
                    }
                    Text(
                        text = message.content,
                        style = MaterialTheme.typography.bodyMedium,
                        color = textColor
                    )
                }
                Spacer(modifier = Modifier.width(7.dp))

                Text(
                    text = formatToTime(message.time_created),
                    style = MaterialTheme.typography.labelSmall,
                    color = textColor.copy(alpha = 0.7f),
                    modifier = Modifier.align(Alignment.Bottom)
                )
            }
        }
    }
    Spacer(modifier = Modifier.height(8.dp))
}