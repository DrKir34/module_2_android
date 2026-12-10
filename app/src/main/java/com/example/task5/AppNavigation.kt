package com.example.task5

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// Главный экран
@Composable
fun HomeScreen(
    viewModel: CounterViewModel,
    onOpenDetails: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Главный экран",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Счётчик: ${viewModel.count}",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.increment()
            }
        ) {
            Text("Увеличить")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onOpenDetails
        ) {
            Text("Перейти к Details")
        }
    }
}

// Экран с информацией
@Composable
fun DetailsScreen(
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Экран Details",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Это информационный экран нашего приложения."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onBack
        ) {
            Text("Назад")
        }
    }
}

// Граф навигации
@Composable
private fun NavigationGraph(
    navController: NavHostController,
    counterViewModel: CounterViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {

        composable("home") {
            HomeScreen(
                viewModel = counterViewModel,
                onOpenDetails = {
                    navController.navigate("details") {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable("details") {
            DetailsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

// Боковая панель навигации
@Composable
private fun NavigationPanel(
    onHome: () -> Unit,
    onDetails: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(180.dp)
            .fillMaxHeight(),

        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "Навигация",
                style = MaterialTheme.typography.titleLarge
            )

            Button(
                onClick = onHome,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Home")
            }

            Button(
                onClick = onDetails,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Details")
            }
        }
    }
}

// Основная функция приложения
@Composable
fun AppNavigation(
    windowWidthSizeClass: WindowWidthSizeClass
) {
    val navController = rememberNavController()

    // ViewModel создаётся на уровне всего приложения.
    val counterViewModel: CounterViewModel = viewModel()

    when (windowWidthSizeClass) {

        // Компактный экран: одна колонка
        WindowWidthSizeClass.Compact -> {

            NavigationGraph(
                navController = navController,
                counterViewModel = counterViewModel,
                modifier = Modifier.fillMaxSize()
            )
        }

        // Средний и расширенный экран: две колонки
        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {

            Row(
                modifier = Modifier.fillMaxSize()
            ) {

                NavigationPanel(
                    onHome = {
                        navController.popBackStack(
                            "home",
                            false
                        )
                    },

                    onDetails = {
                        navController.navigate("details") {
                            launchSingleTop = true
                        }
                    }
                )

                VerticalDivider()

                NavigationGraph(
                    navController = navController,
                    counterViewModel = counterViewModel,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                )
            }
        }

        // На случай другого класса размера
        else -> {
            NavigationGraph(
                navController = navController,
                counterViewModel = counterViewModel,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}