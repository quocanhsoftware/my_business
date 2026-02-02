package com.quocanh.quocanhapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import com.quocanh.quocanhapp.ui.theme.QuocAnhAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuocAnhAppTheme {
                BusinessCard()
            }
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.avatar),
            contentDescription = "avatar",
            modifier = Modifier
                .size(150.dp)//cao ngang 32 dp
                .clip(RectangleShape) //bo tròn
        )
        Spacer(modifier = Modifier.height(32.dp))

        // Tên
        Text(
            text = "Quoc Anh",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        // Nghề nghiệp
        Text(
            text = "Android Developer",
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.primary
        )
        // Thông tin liên hệ
        Text(
            text = "Phone: 0836729180",
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.primary

        )
        Text(
            text = "Email: quocanh.software@gmail.com",
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(modifier = Modifier.height(32.dp))


    }
}


