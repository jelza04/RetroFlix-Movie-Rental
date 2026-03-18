package com.example.etemovie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.etemovie.data.local.Rental
import com.example.etemovie.ui.theme.*

@Composable
fun RentalCard(
    rental: Rental,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalPrice = rental.pricePerDay * rental.days

    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(12.dp),
                ambientColor = RetroYellow.copy(alpha = 0.05f),
                spotColor = RetroYellow.copy(alpha = 0.05f)
            )
            .border(
                width = 1.dp,
                color = RetroYellowDim.copy(alpha = 0.2f),
                shape = RoundedCornerShape(12.dp)
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = DarkElevated)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Poster thumbnail
            AsyncImage(
                model = rental.posterUrl,
                contentDescription = rental.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .border(1.dp, RetroYellowDim.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Info & Controls
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = rental.title,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "★ ${String.format("%.1f", rental.rating)}",
                    color = RetroYellow,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Days counter row
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Decrease
                    OutlinedIconButton(
                        onClick = onDecrease,
                        modifier = Modifier.size(30.dp),
                        border = ButtonDefaults.outlinedButtonBorder,
                        colors = IconButtonDefaults.outlinedIconButtonColors(
                            contentColor = RetroYellow
                        )
                    ) {
                        Text(
                            text = "–",
                            color = RetroYellow,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "${rental.days}d",
                        modifier = Modifier.padding(horizontal = 10.dp),
                        color = RetroYellow,
                        fontSize = 14.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold
                    )
                    // Increase
                    OutlinedIconButton(
                        onClick = onIncrease,
                        modifier = Modifier.size(30.dp),
                        border = ButtonDefaults.outlinedButtonBorder,
                        colors = IconButtonDefaults.outlinedIconButtonColors(
                            contentColor = RetroYellow
                        )
                    ) {
                        Text(
                            text = "+",
                            color = RetroYellow,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    // Price
                    Box(
                        modifier = Modifier
                            .background(
                                color = RetroYellow.copy(alpha = 0.12f),
                                shape = RoundedCornerShape(6.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "$${"%.2f".format(totalPrice)}",
                            color = RetroYellow,
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Delete button
            IconButton(
                onClick = onDelete,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Remove rental",
                    tint = CyberRed
                )
            }
        }
    }
}
