package com.easybank.presentation.navigation

import kotlinx.serialization.Serializable

// Root-level routes
@Serializable
data object LoginRoute

@Serializable
data object MainRoute

// Bottom navigation tab routes
@Serializable
data object HomeRoute

@Serializable
data object PaymentsRoute

@Serializable
data object CardsRoute

@Serializable
data object ProfileRoute
