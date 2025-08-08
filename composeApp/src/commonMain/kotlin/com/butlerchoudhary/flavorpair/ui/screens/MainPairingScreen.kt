package com.butlerchoudhary.flavorpair.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CompareArrows
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

// Main Screen Composable
@Composable
fun MainPairingScreen() {
    var showSearchField by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Spacer(modifier = Modifier.height(16.dp))
            if (showSearchField) {
                IngredientSearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    onCloseSearch = { showSearchField = false }
                )
            } else {
                SearchActivationBar(
                    onClick = { showSearchField = true }
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        item {
            // Example Usage for FeaturedPairingSection
            FeaturedPairingSection(
                ingredient1Name = "Chicken",
                ingredient1ImageUrl = "", // Placeholder, replace with actual URL or resource ID later
                ingredient2Name = "Lemon",
                ingredient2ImageUrl = "", // Placeholder
                onWhyPairingClicked = { /* TODO: Show explanation */ }
            )
        }

        item {
            Text(
                text = "Famous Pairings",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier
                    .padding(top = 24.dp, bottom = 8.dp)
                    .fillMaxWidth()
            )
        }

        items(5) { index ->
            FamousPairingCard(
                pairingName = "Famous Pairing ${index + 1}",
                onClick = { /* TODO: Handle click on famous pairing */ }
            )
        }

        item {
            DiscoverMoreButton(
                onClick = { /* TODO: Navigate to a different screen */ },
                modifier = Modifier.padding(top = 16.dp, bottom = 24.dp)
            )
        }
    }
}

@Composable
fun SearchActivationBar(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Search for an ingredient...")
            Icon(Icons.Filled.Search, contentDescription = "Open Search")
        }
    }
}

@Composable
fun IngredientSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onCloseSearch: () -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("Search for an ingredient...") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search Icon") },
        trailingIcon = {
            IconButton(onClick = {
                if (query.isNotEmpty()) onQueryChange("") else onCloseSearch()
            }) {
                Icon(
                    if (query.isNotEmpty()) Icons.Filled.Clear else Icons.Filled.Close,
                    contentDescription = if (query.isNotEmpty()) "Clear Search" else "Close Search"
                )
            }
        },
        shape = RoundedCornerShape(24.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
        )
    )
}

@Composable
fun FeaturedPairingSection(
    ingredient1Name: String,
    ingredient1ImageUrl: String, // For now, this won't be used directly by an Image Composable
    ingredient2Name: String,
    ingredient2ImageUrl: String, // For now, this won't be used directly
    onWhyPairingClicked: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        shape = RoundedCornerShape(12.dp),
        tonalElevation = 2.dp,
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                IngredientFeatureCard(name = ingredient1Name, imageUrl = ingredient1ImageUrl, modifier = Modifier.weight(1f))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.CompareArrows,
                    contentDescription = "Pairs with",
                    modifier = Modifier.padding(horizontal = 8.dp).size(32.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                IngredientFeatureCard(name = ingredient2Name, imageUrl = ingredient2ImageUrl, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Why it pairs?",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable(onClick = onWhyPairingClicked).padding(8.dp)
            )
        }
    }
}

@Composable
fun IngredientFeatureCard(
    name: String,
    imageUrl: String, // Will be used when an image loading library is added
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.aspectRatio(0.8f), // Maintain an aspect ratio for the card
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize().padding(8.dp)
        ) {
            // Placeholder for Image - replace with actual image loading later
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // Image takes up most space
                    .background(MaterialTheme.colorScheme.secondaryContainer, RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                // When you have an image loading library (e.g., Coil for KMP):
                // AsyncImage(model = imageUrl, contentDescription = name, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                Icon(
                    imageVector = Icons.Filled.BrokenImage, // Placeholder icon
                    contentDescription = "Placeholder for $name",
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.size(48.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                maxLines = 2
            )
        }
    }
}


@Composable
fun FamousPairingCard(pairingName: String, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = pairingName, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun DiscoverMoreButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier
    ) {
        Text("Discover More Pairings")
    }
}

// Previews
@Preview
@Composable
fun MainPairingScreenPreview() {
    MaterialTheme { MainPairingScreen() }
}

@Preview
@Composable
fun SearchActivationBarPreview() {
    MaterialTheme { SearchActivationBar(onClick = {}) }
}

@Preview
@Composable
fun IngredientSearchBarPreview() {
    var query by remember { mutableStateOf("Chicken") }
    MaterialTheme { IngredientSearchBar(query = query, onQueryChange = { query = it }, onCloseSearch = {}) }
}

@Preview
@Composable
fun IngredientSearchBarEmptyPreview() {
    var query by remember { mutableStateOf("") }
    MaterialTheme { IngredientSearchBar(query = query, onQueryChange = { query = it }, onCloseSearch = {}) }
}

@Preview
@Composable
fun FeaturedPairingSectionPreview() {
    MaterialTheme {
        FeaturedPairingSection(
            ingredient1Name = "Strawberry",
            ingredient1ImageUrl = "",
            ingredient2Name = "Balsamic Vinegar",
            ingredient2ImageUrl = "",
            onWhyPairingClicked = {}
        )
    }
}

@Preview
@Composable
fun IngredientFeatureCardPreview() {
    MaterialTheme {
        IngredientFeatureCard(name = "Avocado", imageUrl = "", modifier = Modifier.width(150.dp))
    }
}

@Preview
@Composable
fun FamousPairingCardPreview() {
    MaterialTheme { FamousPairingCard("Tomato & Basil", onClick = {}) }
}

@Preview
@Composable
fun DiscoverMoreButtonPreview() {
    MaterialTheme { DiscoverMoreButton(onClick = {}) }
}