package com.example.todoco.feature.component

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoco.common.util.Constants.screenHeight
import com.example.todoco.common.util.Constants.screenWidth
import com.example.todoco.feature.model.PriorityType
import com.example.todoco.feature.model.Todo
import com.example.todoco.ui.theme.colorBlue
import com.example.todoco.ui.theme.colorOrange
import com.example.todoco.ui.theme.colorRed
import java.text.SimpleDateFormat
import java.util.Date

import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.util.TimeZone


@Composable
fun TodoItem(
    todo: Todo,
    onCompleted: (Boolean) -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    isBig: Boolean,
    modifier: Modifier
) {
    var checked by remember { mutableStateOf(todo.completed) }

    val backgroundColor = when (todo.priorityType) {
        PriorityType.LOW -> MaterialTheme.colorScheme.colorBlue
        PriorityType.MEDIUM -> MaterialTheme.colorScheme.colorOrange
        PriorityType.HIGH -> MaterialTheme.colorScheme.colorRed
    }

    val formattedDate = try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.getDefault())
        inputFormat.timeZone = TimeZone.getTimeZone("UTC")
        val date = inputFormat.parse(todo.createTime)
        val outputFormat = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
        outputFormat.format(date!!)
    } catch (e: Exception) {
        todo.createTime
    }

    Box(
        modifier = modifier
            .height(screenHeight * 0.3f)
            .width(screenWidth * 0.45f)
            .background(backgroundColor, RoundedCornerShape(10.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    todo.title,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    overflow = TextOverflow.Ellipsis,
                    fontSize = 16.sp,
                    maxLines = 1,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close Icon",
                    tint = Color.White,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(20.dp)
                        .clickable { onDelete() }
                )
            }


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.Top
            ) {
                if (isBig) {
                    Text(
                        todo.content ?: "",
                        fontWeight = FontWeight.Normal,
                        color = Color.White,
                        overflow = TextOverflow.Ellipsis,
                        fontSize = 12.sp
                    )
                } else {
                    Text(
                        todo.content,
                        fontWeight = FontWeight.Normal,
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    formattedDate,
                    fontWeight = FontWeight.Normal,
                    color = Color.White,
                    fontSize = 12.sp
                )
                Checkbox(
                    checked = checked,
                    onCheckedChange = {
                        checked = it
                        onCompleted(it)
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color.White,
                        uncheckedColor = Color.White,
                        checkmarkColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        }
    }
}


