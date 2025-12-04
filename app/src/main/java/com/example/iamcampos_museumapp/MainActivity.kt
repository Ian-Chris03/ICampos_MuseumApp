package com.example.iamcampos_museumapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.iamcampos_museumapp.ui.theme.IamCampos_MuseumAppTheme
import kotlinx.coroutines.delay

// ✅ Load custom fonts from res/font folder
val playfairdisplayregular = FontFamily(Font(R.font.playfairdisplayregular))
val optima = FontFamily(Font(R.font.optima_regular))

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IamCampos_MuseumAppTheme {
                Homepage()
            }
        }
    }
}

@Composable
fun Homepage(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    
    // Animation states
    var museumVisible by remember { mutableStateOf(false) }
    var titleVisible by remember { mutableStateOf(false) }
    var descriptionVisible by remember { mutableStateOf(false) }
    var buttonVisible by remember { mutableStateOf(false) }
    
    // Museum reveal animation (top to bottom)
    val museumRevealProgress by animateFloatAsState(
        targetValue = if (museumVisible) 1f else 0f,
        animationSpec = tween(
            durationMillis = 1000,
            easing = FastOutSlowInEasing
        ),
        label = "museum_reveal"
    )
    
    // Button fade-in animation
    val buttonAlpha by animateFloatAsState(
        targetValue = if (buttonVisible) 1f else 0f,
        animationSpec = tween(
            durationMillis = 500,
            easing = FastOutSlowInEasing
        ),
        label = "button_fade"
    )
    
    // Title text
    val titleText = "Experience Art"
    val descriptionText = "We are thrilled to invite you to join us for an extraordinary event that will immerse you in the world of art."
    
    // Sequence animations
    LaunchedEffect(Unit) {
        // Start museum animation
        museumVisible = true
        delay(1000) // Wait for museum animation to complete
        
        // Start title typing animation
        titleVisible = true
        delay((titleText.length * 50).toLong() + 200) // Wait for title typing to complete
        
        // Start description typing animation
        descriptionVisible = true
        // Button will appear when description typing completes (handled in TypingText callback)
    }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(36.dp))

            // 🔸 Logo
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.size(72.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 🔸 Main Image with overlay text - Reveal animation from top to bottom
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.BottomCenter
            ) {
                // Museum Image with reveal animation (reveals from top to bottom)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height((340.dp * museumRevealProgress))
                        .clip(RoundedCornerShape(8.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.louvre),
                        contentDescription = "Louvre",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Gradient overlay (only visible when museum is revealed)
                if (museumRevealProgress > 0.5f) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, Color(0xAA000000)),
                                    startY = 200f
                                )
                            )
                    )
                }

                // Overlay text with typing animation
                if (titleVisible) {
                    TypingText(
                        text = titleText,
                        fontFamily = playfairdisplayregular,
                        color = Color(0xFFEBD7B5),
                        fontSize = 36.sp,
                        modifier = Modifier.padding(bottom = 28.dp),
                        typingSpeed = 50 // milliseconds per character
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🔸 Description text with typing animation
            if (descriptionVisible) {
                TypingText(
                    text = descriptionText,
                    fontFamily = optima,
                    color = Color(0xFFCCCCCC),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                    typingSpeed = 30, // milliseconds per character
                    onTypingComplete = {
                        buttonVisible = true
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 🔸 Explore button - appears after text animation
            if (buttonVisible) {
                Button(
                    onClick = {
                        context.startActivity(Intent(context, ExploreActivity::class.java))
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD5A81F)),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(52.dp)
                        .graphicsLayer {
                            alpha = buttonAlpha
                        }
                ) {
                    Text(
                        text = "Explore Now",
                        fontFamily = playfairdisplayregular,
                        color = Color.Black,
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun TypingText(
    text: String,
    modifier: Modifier = Modifier,
    fontFamily: FontFamily,
    color: Color,
    fontSize: androidx.compose.ui.unit.TextUnit,
    textAlign: TextAlign = TextAlign.Start,
    typingSpeed: Long = 50,
    onTypingComplete: (() -> Unit)? = null
) {
    var displayedText by remember { mutableStateOf("") }
    var isTypingComplete by remember { mutableStateOf(false) }
    
    LaunchedEffect(text) {
        displayedText = ""
        isTypingComplete = false
        text.forEachIndexed { index, char ->
            displayedText = text.substring(0, index + 1)
            delay(typingSpeed)
        }
        isTypingComplete = true
        onTypingComplete?.invoke()
    }
    
    Text(
        text = displayedText,
        fontFamily = fontFamily,
        color = color,
        fontSize = fontSize,
        textAlign = textAlign,
        modifier = modifier
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun HomepagePreview() {
    IamCampos_MuseumAppTheme {
        Homepage()
    }
}
