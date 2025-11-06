package com.example.portfoliotin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class Project(val name: String, val desc: String, val link: String)

private val sample = listOf(
    Project("Music Store", "Web full-stack mini", "https://…"),
    Project("INSE Quiz", "Trắc nghiệm ATTT", "https://…"),
    Project("Mathilda Academy", "Nền tảng học Toán", "https://…"),
)

@Composable
fun ProjectsScreen() {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(320.dp),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(sample) { p ->
            ElevatedCard {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(p.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(p.desc, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Button(onClick = { /* mở link: openUrl(p.link) nếu muốn */ }) { Text("Open") }
                }
            }
        }
    }
}
