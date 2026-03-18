package com.example.etemovie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.etemovie.data.remote.Movie
import com.example.etemovie.ui.theme.DarkCard
import com.example.etemovie.ui.theme.PureBlack
import com.example.etemovie.ui.theme.RetroYellow
import com.example.etemovie.ui.theme.RetroYellowDim

@Composable
fun MovieCard(
    movie: Movie,
    isRented: Boolean,
    onCardClick: () -> Unit,
    onRentClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(12.dp),
                ambientColor = RetroYellow.copy(alpha = 0.15f),
                spotColor = RetroYellow.copy(alpha = 0.15f)
            )
            .border(
                width = 1.dp,
                color = if (isRented) RetroYellow.copy(alpha = 0.6f) else RetroYellowDim.copy(alpha = 0.2f),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onCardClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = DarkCard)
    ) {
        Column {
            // Poster Image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                AsyncImage(
                    model = movie.posterUrl,
                    contentDescription = movie.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                )
                // Gradient overlay
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, DarkCard)
                            )
                        )
                )
                // Rating badge
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .background(
                            color = RetroYellow.copy(alpha = 0.9f),
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "★ ${String.format("%.1f", movie.rating)}",
                        color = PureBlack,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold, // Explicitly restore bold
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            // Title & Rent Button
            Column(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
            ) {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                
                NeonButton(
                    text = if (isRented) "Added to Cart" else "Rent",
                    onClick = if (isRented) ({}) else onRentClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(34.dp),
                    containerColor = if (isRented) RetroYellowDim else RetroYellow,
                    contentColor = PureBlack,
                    glowRadius = if (isRented) 4.dp else 8.dp
                )
            }
        }
    }
}
