package com.example.annasapp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.annasapp.R

@Composable
fun TributeSection(
    title: String,
    body: String,
    isGothMode: Boolean,
    modifier: Modifier = Modifier,
    titleStyle: TextStyle = MaterialTheme.typography.headlineMedium
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            style = titleStyle,
            textAlign = TextAlign.Center
        )
        if (body.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun TributeContent(
    isGothMode: Boolean,
    scrollState: ScrollState,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (!isGothMode) {
            Image(
                painter = painterResource(id = R.drawable.ic_cornflower),
                contentDescription = "Cornflower",
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 16.dp)
            )
        }

        TributeSection(
            title = if (isGothMode) "Annasferatu" else "For Anna",
            body = "",
            isGothMode = isGothMode,
            titleStyle = MaterialTheme.typography.displayMedium
        )
        
        TributeSection(
            title = if (isGothMode) "The Void in Your Eyes" else "Your Pretty Eyes",
            body = if (isGothMode) "The void in your eyes is mesmerizingly dark." 
                   else "Your eyes are extremely pretty, they have a sparkle that's purely magical.",
            isGothMode = isGothMode
        )
        
        TributeSection(
            title = if (isGothMode) "A Haunted Smile" else "Your Smile & Laugh",
            body = if (isGothMode) "A smile that could haunt my dreams, and a laugh that wakes the dead."
                   else "Your smile is to die for, and your laugh is contagious.",
            isGothMode = isGothMode
        )
        
        TributeSection(
            title = if (isGothMode) "The Intoxicating Darkness" else "The Look",
            body = if (isGothMode) "A look that intoxicates the soul with darkness."
                   else "Your look is drunkening.",
            isGothMode = isGothMode
        )
        
        TributeSection(
            title = if (isGothMode) "A Soul of Unyielding Shadow" else "Strong Independent Woman",
            body = "A strong independent woman with a character as beautiful as Ukraine. 🇺🇦",
            isGothMode = isGothMode
        )
    }
}
