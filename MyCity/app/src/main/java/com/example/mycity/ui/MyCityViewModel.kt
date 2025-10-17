package com.example.mycity.ui

import androidx.lifecycle.ViewModel
import com.example.mycity.data.Category
import com.example.mycity.data.LocalPlacesDataProvider
import com.example.mycity.data.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado de la UI de la app
 */
data class MyCityUiState(
    val currentCategory: Category? = null,
    val currentPlace: Place? = null,
    val categories: List<Category> = Category.entries,
    val isShowingHomepage: Boolean = true
)

/**
 * ViewModel para la app MyCity
 */
class MyCityViewModel : ViewModel() {
    
    private val _uiState = MutableStateFlow(MyCityUiState())
    val uiState: StateFlow<MyCityUiState> = _uiState.asStateFlow()
    
    /**
     * Actualiza la categoría seleccionada y navega a la lista de lugares
     */
    fun selectCategory(category: Category) {
        _uiState.update { currentState ->
            currentState.copy(
                currentCategory = category,
                currentPlace = null,
                isShowingHomepage = false
            )
        }
    }
    
    /**
     * Selecciona un lugar y navega a los detalles
     */
    fun selectPlace(place: Place) {
        _uiState.update { currentState ->
            currentState.copy(
                currentPlace = place
            )
        }
    }
    
    /**
     * Navega de vuelta a la lista de lugares
     */
    fun navigateBackToPlacesList() {
        _uiState.update { currentState ->
            currentState.copy(
                currentPlace = null
            )
        }
    }
    
    /**
     * Navega de vuelta a la página de inicio
     */
    fun navigateBackToHome() {
        _uiState.update { currentState ->
            currentState.copy(
                currentCategory = null,
                currentPlace = null,
                isShowingHomepage = true
            )
        }
    }
    
    /**
     * Obtiene los lugares de la categoría actual
     */
    fun getCurrentCategoryPlaces(): List<Place> {
        return _uiState.value.currentCategory?.let { category ->
            LocalPlacesDataProvider.getPlacesByCategory(category)
        } ?: emptyList()
    }
}
