package com.example.mycity.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mycity.R

/**
 * Pantalla principal de la app que gestiona la navegación y el diseño adaptable
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    val viewModel: MyCityViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    
    val navigationType: MyCityNavigationType
    val contentType: MyCityContentType
    
    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            navigationType = MyCityNavigationType.BOTTOM_NAVIGATION
            contentType = MyCityContentType.LIST_ONLY
        }
        WindowWidthSizeClass.Medium -> {
            navigationType = MyCityNavigationType.NAVIGATION_RAIL
            contentType = MyCityContentType.LIST_ONLY
        }
        WindowWidthSizeClass.Expanded -> {
            navigationType = MyCityNavigationType.PERMANENT_NAVIGATION_DRAWER
            contentType = MyCityContentType.LIST_AND_DETAIL
        }
        else -> {
            navigationType = MyCityNavigationType.BOTTOM_NAVIGATION
            contentType = MyCityContentType.LIST_ONLY
        }
    }
    
    MyCityHomeScreen(
        navigationType = navigationType,
        contentType = contentType,
        uiState = uiState,
        onCategoryClick = { category ->
            viewModel.selectCategory(category)
        },
        onPlaceClick = { place ->
            viewModel.selectPlace(place)
        },
        onBackPressed = {
            if (uiState.currentPlace != null) {
                viewModel.navigateBackToPlacesList()
            } else {
                viewModel.navigateBackToHome()
            }
        },
        getCurrentCategoryPlaces = { viewModel.getCurrentCategoryPlaces() },
        modifier = modifier
    )
}

/**
 * Pantalla de inicio que gestiona la navegación
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityHomeScreen(
    navigationType: MyCityNavigationType,
    contentType: MyCityContentType,
    uiState: MyCityUiState,
    onCategoryClick: (com.example.mycity.data.Category) -> Unit,
    onPlaceClick: (com.example.mycity.data.Place) -> Unit,
    onBackPressed: () -> Unit,
    getCurrentCategoryPlaces: () -> List<com.example.mycity.data.Place>,
    modifier: Modifier = Modifier
) {
    // Determinar el título de la barra superior
    val topBarTitle = when {
        uiState.currentPlace != null -> uiState.currentPlace.name
        uiState.currentCategory != null -> getCategoryName(uiState.currentCategory)
        else -> "Mi Ciudad"
    }
    
    // Manejar el botón de retroceso
    BackHandler {
        onBackPressed()
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(topBarTitle) },
                navigationIcon = {
                    if (!uiState.isShowingHomepage) {
                        IconButton(onClick = onBackPressed) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Atrás"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        if (contentType == MyCityContentType.LIST_AND_DETAIL && 
            uiState.currentCategory != null) {
            // Diseño de dos paneles para pantallas grandes
            Row(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                PlacesListScreen(
                    places = getCurrentCategoryPlaces(),
                    onPlaceClick = onPlaceClick,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                )
                
                if (uiState.currentPlace != null) {
                    PlaceDetailScreen(
                        place = uiState.currentPlace,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                    )
                } else {
                    // Pantalla vacía cuando no hay lugar seleccionado
                    EmptyPlaceDetailScreen(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                    )
                }
            }
        } else {
            // Diseño de un solo panel para pantallas pequeñas y medianas
            when {
                uiState.currentPlace != null -> {
                    PlaceDetailScreen(
                        place = uiState.currentPlace,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
                uiState.currentCategory != null -> {
                    PlacesListScreen(
                        places = getCurrentCategoryPlaces(),
                        onPlaceClick = onPlaceClick,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
                else -> {
                    HomeScreen(
                        onCategoryClick = onCategoryClick,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

/**
 * Pantalla vacía para cuando no hay lugar seleccionado en pantallas grandes
 */
@Composable
fun EmptyPlaceDetailScreen(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        // Pantalla vacía
    }
}
