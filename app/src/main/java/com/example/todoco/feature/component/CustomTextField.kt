package com.example.todoco.feature.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CustomTextField(
    textFieldHeader: String,
    isEnable: Boolean,
    text: String,
    isDescription:Boolean=false,
    onValueChage: (String) -> Unit
) {
    when(isDescription){
        true -> {
            Column(modifier = Modifier.fillMaxWidth().fillMaxHeight()) {
                Text(textFieldHeader, color = Color.Black, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = text,
                    onValueChange = {
                        onValueChage(it)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(),
                    enabled = isEnable,
                    placeholder = {
                        Text(
                            "Enter $textFieldHeader",
                            style = TextStyle(fontSize = 14.sp)
                        )
                    },
                    textStyle = TextStyle(fontSize = 14.sp),
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledBorderColor = Color.Black,
                        disabledTextColor = Color.Black,
                        disabledLabelColor = Color.Black,
                        disabledPlaceholderColor = Color.Black,
                        focusedBorderColor = Color.Black,
                        unfocusedBorderColor = Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp),
                )
            }
        }
        false -> {
            Column(modifier = Modifier.fillMaxWidth().wrapContentHeight()) {
                Text(textFieldHeader, color = Color.Black, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = text,
                    onValueChange = {
                        onValueChage(it)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    enabled = isEnable,
                    placeholder = {
                        Text(
                            "Enter $textFieldHeader",
                            style = TextStyle(fontSize = 14.sp)
                        )
                    },
                    textStyle = TextStyle(fontSize = 14.sp),
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledBorderColor = Color.Black,
                        disabledTextColor = Color.Black,
                        disabledLabelColor = Color.Black,
                        disabledPlaceholderColor = Color.Black,
                        focusedBorderColor = Color.Black,
                        unfocusedBorderColor = Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun PreviewCustomTextField() {
    CustomTextField(textFieldHeader = "Username", isEnable = true, text = "", onValueChage = {})
}