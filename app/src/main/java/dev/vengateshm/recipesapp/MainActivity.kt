package dev.vengateshm.recipesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import dev.vengateshm.recipesapp.ui.theme.RecipesAppTheme
import kotlinx.serialization.Serializable

@Serializable
sealed interface Screen : NavKey {
    @Serializable
    data object Home : Screen

    @Serializable
    data class Detail(val recipeId: String) : Screen
}

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipesAppTheme {
                // Initialize backstack with the Home screen.
                val backStack = rememberNavBackStack(Screen.Home)

                // Handle back press if there's more than one item in the stack.
                BackHandler(enabled = backStack.size > 1) {
                    backStack.removeAt(backStack.size - 1)
                }

                // Strategy for adaptive List-Detail flow.
                val strategy = rememberListDetailSceneStrategy<NavKey>()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    contentWindowInsets = WindowInsets(0, 0, 0, 0)
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        NavDisplay<NavKey>(
                            backStack = backStack,
                            onBack = {
                                if (backStack.size > 1) {
                                    backStack.removeAt(backStack.size - 1)
                                }
                            },
                            sceneStrategy = strategy,
                            entryProvider = { key ->
                                when (key) {
                                    is Screen.Home -> NavEntry(
                                        key = key,
                                        metadata = ListDetailSceneStrategy.listPane()
                                    ) {
                                        RecipeGrid(
                                            recipes = mockRecipes,
                                            onRecipeClick = { recipe ->
                                                // If already in detail, we could replace, but adding is fine for Nav3.
                                                backStack.add(Screen.Detail(recipe.id))
                                            }
                                        )
                                    }

                                    is Screen.Detail -> {
                                        val recipe = mockRecipes.find { it.id == key.recipeId }
                                        NavEntry(
                                            key = key,
                                            metadata = ListDetailSceneStrategy.detailPane()
                                        ) {
                                            if (recipe != null) {
                                                RecipeDetail(recipe = recipe)
                                            } else {
                                                Box(
                                                    modifier = Modifier.fillMaxSize(),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text("Recipe not found")
                                                }
                                            }
                                        }
                                    }

                                    else -> NavEntry(key) {
                                        Box(
                                            modifier = Modifier.fillMaxSize(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("Unknown Destination")
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
