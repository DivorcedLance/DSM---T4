package com.example.mycity.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mycity.R
import com.example.mycity.data.Category

/**
 * Pantalla de inicio que muestra las categorías
 */
@Composable
fun HomeScreen(
    onCategoryClick: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Descubre tu Ciudad",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "Explora las mejores recomendaciones",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        items(Category.entries) { category ->
            CategoryCard(
                category = category,
                onClick = { onCategoryClick(category) }
            )
        }
    }
}

/**
 * Tarjeta de categoría
 */
@Composable
fun CategoryCard(
    category: Category,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = getCategoryIcon(category),
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = getCategoryName(category),
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = getCategoryDescription(category),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Obtiene el ícono para cada categoría
 */
fun getCategoryIcon(category: Category): ImageVector {
    return when (category) {
        Category.CAFETERIAS -> Icons.Default.FavoriteBorder
        Category.RESTAURANTES -> Icons.Default.Star
        Category.PARQUES -> Icons.Default.Place
        Category.MUSEOS -> Icons.Default.Info
    }
}

/**
 * Obtiene el nombre de la categoría
 */
fun getCategoryName(category: Category): String {
    return when (category) {
        Category.CAFETERIAS -> "Cafeterías"
        Category.RESTAURANTES -> "Restaurantes"
        Category.PARQUES -> "Parques"
        Category.MUSEOS -> "Museos"
    }
}

/**
 * Obtiene la descripción de la categoría
 */
fun getCategoryDescription(category: Category): String {
    return when (category) {
        Category.CAFETERIAS -> "Los mejores cafés de la ciudad"
        Category.RESTAURANTES -> "Experiencias gastronómicas únicas"
        Category.PARQUES -> "Espacios verdes para relajarte"
        Category.MUSEOS -> "Arte, historia y cultura"
    }
}
