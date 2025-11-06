package com.example.portfoliotin

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

object Me {
    const val name = "Nguyễn Trọng Tín"
    const val title = "Sinh viên năm 3 · An toàn thông tin"
    const val email = "phtrongtin.nguyen@gmail.com"
    const val facebook = "https://www.facebook.com/trong.tin.471440"
    const val github = "https://github.com/YueLouis"
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    onAbout: () -> Unit,
    onProjects: () -> Unit
) {
    val ctx = LocalContext.current

    val AccentYellow = Color(0xFFFFB300)
    val AccentPurple = Color(0xFF7C4DFF)

    val chipColors = AssistChipDefaults.assistChipColors(
        containerColor = Color.White.copy(alpha = 0.20f),
        labelColor = Color.White
    )
    val chipBorder = AssistChipDefaults.assistChipBorder(
        enabled = true,
        borderColor = Color.White.copy(alpha = 0.65f)
    )

    Box(Modifier.fillMaxSize()) {
        // Background
        Image(
            painter = painterResource(id = R.drawable.bg_portfolio),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        // Overlay
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to Color(0x66000000),
                        0.5f to Color(0x33000000),
                        1.0f to Color(0xCC000000)
                    )
                )
        )

        // Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- Block trên: Avatar + Name + Title ---
            Spacer(Modifier.height(8.dp))

            Image(
                painter = painterResource(id = R.drawable.me_avatar),
                contentDescription = null,
                modifier = Modifier
                    .size(116.dp)
                    .clip(CircleShape)
                    .border(4.dp, Color.White.copy(alpha = 0.9f), CircleShape)
            )

            Spacer(Modifier.height(14.dp))

            Text(
                Me.name,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(Modifier.height(6.dp))
            Text(
                Me.title,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f)
            )

            // --- Skills: đặt DƯỚI tên & title, canh GIỮA, nổi bật ---
            Spacer(Modifier.height(16.dp))
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf("Android · Compose", "Kotlin", "Security", "CTF", "Networking").forEach {
                    AssistChip(
                        onClick = { /* no-op */ },
                        label = { Text(it, fontWeight = FontWeight.SemiBold) },
                        colors = chipColors,
                        border = chipBorder
                    )
                }
            }

            // đẩy phần nút xuống cuối – bố cục nhìn đều màn hình
            Spacer(Modifier.weight(1f))

            // --- Buttons hàng 1: Email + GitHub ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {
                        val i = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${Me.email}"))
                        ctx.startActivity(i)
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AccentYellow,
                        contentColor = Color.White
                    )
                ) { Text("Email") }

                Button(
                    onClick = { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(Me.github))) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AccentYellow,
                        contentColor = Color.White
                    )
                ) { Text("GitHub") }
            }

            Spacer(Modifier.height(12.dp))

            // --- Buttons hàng 2: Facebook + About ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(Me.facebook))) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AccentPurple,
                        contentColor = Color.White
                    )
                ) { Text("Facebook") }

                Button(
                    onClick = onAbout,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AccentPurple,
                        contentColor = Color.White
                    )
                ) { Text("About") }
            }

            Spacer(Modifier.height(12.dp))

            // --- Project Page rộng toàn màn hình ---
            Button(
                onClick = onProjects,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AccentYellow,
                    contentColor = Color.White
                )
            ) {
                Text(
                    "Project Page",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(vertical = 2.dp)
                )
            }

            Spacer(Modifier.height(18.dp))
        }
    }
}
