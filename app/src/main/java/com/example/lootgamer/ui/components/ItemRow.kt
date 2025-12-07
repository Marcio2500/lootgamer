package com.example.lootgamer.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lootgamer.model.PurchasableItem
import com.example.lootgamer.ui.theme.LootGamerTheme
import java.util.Locale

@Composable
fun ItemRow(item: PurchasableItem, onClick: (PurchasableItem) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(item) }
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(64.dp),
            shape = MaterialTheme.shapes.medium,
            color = Color(0xFFD3D3D3)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("Item\nImage", textAlign = TextAlign.Center)
            }
        }

        Spacer(Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(item.name, fontWeight = FontWeight.Bold)
            Text(
                item.description,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }

        Spacer(Modifier.width(16.dp))

        Text(
            text = "$${String.format(Locale.US, "%.2f", item.price)}",
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
    }
    Divider(modifier = Modifier.padding(horizontal = 16.dp))
}

// Preview definition remains at the bottom, but without the extra imports
@Preview(showBackground = true)
@Composable
fun ItemRowPreview() {
    val sampleItem = PurchasableItem(
        id = "1",
        name = "Epic Sword",
        description = "A legendary sword found in the depths of the dungeon.",
        price = 12.99
    )

    LootGamerTheme {
        ItemRow(item = sampleItem, onClick = {})
    }
}
