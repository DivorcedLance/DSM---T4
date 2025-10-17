package com.example.mycity.data

import androidx.annotation.DrawableRes
import com.example.mycity.R

/**
 * Categorías de lugares en la ciudad
 */
enum class Category {
    CAFETERIAS,
    RESTAURANTES,
    PARQUES,
    MUSEOS
}

/**
 * Modelo de datos para un lugar recomendado
 */
data class Place(
    val id: Int,
    val name: String,
    val category: Category,
    val description: String,
    val address: String,
    @DrawableRes val imageRes: Int
)

/**
 * Datos de ejemplo para la app
 */
object LocalPlacesDataProvider {
    
    val allPlaces = listOf(
        // Cafeterías
        Place(
            id = 1,
            name = "Café Central",
            category = Category.CAFETERIAS,
            description = "Café acogedor con excelente café de origen y pasteles artesanales. Ambiente perfecto para trabajar o reunirse con amigos.",
            address = "Calle Principal 123",
            imageRes = R.drawable.cafe_1
        ),
        Place(
            id = 2,
            name = "Coffee Lab",
            category = Category.CAFETERIAS,
            description = "Especialistas en métodos de preparación alternativos. Baristas expertos y granos de comercio justo.",
            address = "Avenida del Sol 456",
            imageRes = R.drawable.cafe_2
        ),
        Place(
            id = 3,
            name = "La Taza Dorada",
            category = Category.CAFETERIAS,
            description = "Cafetería tradicional con más de 50 años de historia. Famosos por su café con leche y churros.",
            address = "Plaza Mayor 789",
            imageRes = R.drawable.cafe_3
        ),
        
        // Restaurantes
        Place(
            id = 4,
            name = "El Buen Sabor",
            category = Category.RESTAURANTES,
            description = "Cocina tradicional con ingredientes locales. Especialidad en carnes a la parrilla y platos típicos.",
            address = "Calle Gastronómica 321",
            imageRes = R.drawable.restaurant_1
        ),
        Place(
            id = 5,
            name = "Sushi Zen",
            category = Category.RESTAURANTES,
            description = "Auténtica cocina japonesa. Chef con experiencia en Tokio. Sushi fresco y ramen casero.",
            address = "Boulevard Moderno 654",
            imageRes = R.drawable.restaurant_2
        ),
        Place(
            id = 6,
            name = "Pizzería Napoli",
            category = Category.RESTAURANTES,
            description = "Pizza al horno de leña con recetas napolitanas auténticas. Masa madre y productos importados.",
            address = "Avenida Italia 987",
            imageRes = R.drawable.restaurant_3
        ),
        
        // Parques
        Place(
            id = 7,
            name = "Parque del Lago",
            category = Category.PARQUES,
            description = "Amplio parque con lago artificial, senderos para caminar y áreas de picnic. Ideal para familias.",
            address = "Zona Norte, entrada por Calle Verde",
            imageRes = R.drawable.park_1
        ),
        Place(
            id = 8,
            name = "Jardín Botánico",
            category = Category.PARQUES,
            description = "Colección de más de 500 especies de plantas. Tours guiados disponibles los fines de semana.",
            address = "Calle de las Flores 111",
            imageRes = R.drawable.park_2
        ),
        Place(
            id = 9,
            name = "Parque Central",
            category = Category.PARQUES,
            description = "El corazón verde de la ciudad. Juegos infantiles, pista de jogging y eventos culturales gratuitos.",
            address = "Centro Ciudad",
            imageRes = R.drawable.park_3
        ),
        
        // Museos
        Place(
            id = 10,
            name = "Museo de Arte Moderno",
            category = Category.MUSEOS,
            description = "Colección permanente de arte contemporáneo y exposiciones temporales de artistas internacionales.",
            address = "Calle Cultural 222",
            imageRes = R.drawable.museum_1
        ),
        Place(
            id = 11,
            name = "Museo Histórico",
            category = Category.MUSEOS,
            description = "Historia de la ciudad desde su fundación. Exhibiciones interactivas y visitas guiadas.",
            address = "Plaza Histórica 333",
            imageRes = R.drawable.museum_2
        ),
        Place(
            id = 12,
            name = "Museo de Ciencias",
            category = Category.MUSEOS,
            description = "Exhibiciones interactivas de ciencia y tecnología. Planetario y talleres para niños.",
            address = "Avenida del Conocimiento 444",
            imageRes = R.drawable.museum_3
        )
    )
    
    fun getPlacesByCategory(category: Category): List<Place> {
        return allPlaces.filter { it.category == category }
    }
    
    fun getPlaceById(id: Int): Place? {
        return allPlaces.firstOrNull { it.id == id }
    }
}
