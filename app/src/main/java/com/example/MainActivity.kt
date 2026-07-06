package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.*
import com.example.ui.theme.DivineGold
import com.example.ui.theme.MysticalJade
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.SoftGold
import com.example.ui.theme.TextMintWhite
import com.example.ui.theme.TextSoftSage
import coil.compose.AsyncImage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppScaffold()
            }
        }
    }
}

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Beranda : Screen("beranda", "Beranda", Icons.Default.Home)
    object Perpustakaan : Screen("perpustakaan", "Perpustakaan", Icons.Default.Book)
    object Tasbih : Screen("tasbih", "Dzikir", Icons.Default.Adjust) // Center Gold Calligraphy Button
    object Favorit : Screen("favorit", "Hikmah", Icons.Default.AutoAwesome)
    object Kamus : Screen("kamus", "Kamus Rahasia", Icons.AutoMirrored.Filled.MenuBook)
}

@Composable
fun MainAppScaffold() {
    val navController = rememberNavController()
    val viewModel: SufiViewModel = viewModel()
    
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Show bottom navigation bar on root destinations, hide on detail page
    val showBottomBar = currentRoute in listOf(
        Screen.Beranda.route,
        Screen.Perpustakaan.route,
        Screen.Tasbih.route,
        Screen.Kamus.route,
        Screen.Favorit.route
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (showBottomBar) {
                SufiBottomNavigationBar(
                    navController = navController,
                    currentRoute = currentRoute ?: Screen.Beranda.route
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    bottom = if (showBottomBar) innerPadding.calculateBottomPadding() else 0.dp
                )
        ) {
            NavHost(
                navController = navController,
                startDestination = Screen.Beranda.route,
                enterTransition = {
                    fadeIn(animationSpec = tween(350)) + slideInHorizontally(
                        animationSpec = tween(350),
                        initialOffsetX = { fullWidth -> fullWidth / 5 }
                    )
                },
                exitTransition = {
                    fadeOut(animationSpec = tween(350)) + slideOutHorizontally(
                        animationSpec = tween(350),
                        targetOffsetX = { fullWidth -> -fullWidth / 5 }
                    )
                },
                popEnterTransition = {
                    fadeIn(animationSpec = tween(350)) + slideInHorizontally(
                        animationSpec = tween(350),
                        initialOffsetX = { fullWidth -> -fullWidth / 5 }
                    )
                },
                popExitTransition = {
                    fadeOut(animationSpec = tween(350)) + slideOutHorizontally(
                        animationSpec = tween(350),
                        targetOffsetX = { fullWidth -> fullWidth / 5 }
                    )
                }
            ) {
                composable(Screen.Beranda.route) {
                    BerandaScreen(
                        viewModel = viewModel,
                        onNavigateToLibrary = { navController.navigate(Screen.Perpustakaan.route) },
                        onNavigateToDzikir = { navController.navigate(Screen.Tasbih.route) },
                        onNavigateToKamus = { navController.navigate(Screen.Kamus.route) },
                        onNavigateToFavorites = { navController.navigate(Screen.Favorit.route) },
                        onOpenMaterial = { id -> navController.navigate("detail/$id") },
                        onNavigateToAdmin = { navController.navigate("admin") }
                    )
                }
                composable("admin") {
                    AdminDashboardScreen(
                        viewModel = viewModel,
                        onBack = { navController.popBackStack() },
                        onNavigateToDetail = { id -> navController.navigate("detail/$id") }
                    )
                }
                composable(Screen.Perpustakaan.route) {
                    PerpustakaanScreen(
                        viewModel = viewModel,
                        onOpenMaterial = { id -> navController.navigate("detail/$id") }
                    )
                }
                composable(Screen.Tasbih.route) {
                    DzikirRiyadhohScreen(viewModel = viewModel)
                }
                composable(Screen.Kamus.route) {
                    KamusRahasiaScreen(
                        viewModel = viewModel,
                        onOpenMaterial = { id -> navController.navigate("detail/$id") }
                    )
                }
                composable(Screen.Favorit.route) {
                    FavoritesScreen(
                        viewModel = viewModel,
                        onOpenMaterial = { id -> navController.navigate("detail/$id") }
                    )
                }
                composable("detail/{id}") { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id") ?: ""
                    DetailMateriScreen(
                        materialId = id,
                        viewModel = viewModel,
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}

/**
 * Beautiful custom gold and emerald-green bottom navigation bar with a large
 * calligraphic Allah button at the center.
 */
@Composable
fun SufiBottomNavigationBar(
    navController: NavHostController,
    currentRoute: String
) {
    val items = listOf(
        Screen.Beranda,
        Screen.Perpustakaan,
        Screen.Tasbih, // Center button
        Screen.Favorit,
        Screen.Kamus
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding(),
        color = MysticalJade,
        tonalElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { screen ->
                if (screen == Screen.Tasbih) {
                    // Center Large Gold Allah Calligraphy button using the uploaded circular image
                    Box(
                        modifier = Modifier
                            .offset(y = (-8).dp)
                            .size(60.dp)
                            .clip(CircleShape)
                            .border(2.dp, DivineGold, CircleShape)
                            .clickable {
                                if (currentRoute != screen.route) {
                                    navController.navigate(screen.route) {
                                        popUpTo(Screen.Beranda.route) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        AsyncImage(
                            model = com.example.R.drawable.img_logo_allah_circle_1783043735279,
                            contentDescription = "Menu Tasbih",
                            modifier = Modifier.fillMaxSize().clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }
                } else {
                    // Standard Navigation Tab
                    val isSelected = currentRoute == screen.route
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable {
                                if (currentRoute != screen.route) {
                                    navController.navigate(screen.route) {
                                        popUpTo(Screen.Beranda.route) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        IslamicModernIcon(
                            iconKey = screen.title,
                            color = if (isSelected) DivineGold else TextSoftSage,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = screen.title,
                            color = if (isSelected) DivineGold else TextSoftSage,
                            fontSize = 10.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}
