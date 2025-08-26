package com.example.todoco.feature.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todoco.common.util.Constants
import com.example.todoco.common.util.Constants.screenWidth
import com.example.todoco.ui.theme.colorBrown

@Composable
fun CustomButton(btnText: String, onClick: () -> Unit) {

    Button(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.Transparent),
        contentPadding = PaddingValues(),
        shape = RoundedCornerShape(10.dp),
        onClick = { onClick() }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .background(MaterialTheme.colorScheme.colorBrown),
            contentAlignment = Alignment.Center
        ) {
            Text(
                btnText,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                modifier = Modifier
                    .padding(20.dp, 16.dp)
            )
        }
    }


}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewCustomButton() {

    Column(modifier = Modifier
        .fillMaxHeight()
        .fillMaxWidth()) {

        CustomButton("Kayıt Ol", {})
    }


}