package it.beatcode.academytest.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import it.beatcode.academytest.ui.detail.ItemDetailScreen
import it.beatcode.academytest.ui.list.ItemsListScreen
import it.beatcode.academytest.ui.list.ItemsListViewModel

private object Routes {
    const val LIST = "items"
    const val DETAIL = "items/{itemId}"
    const val ITEM_ID_ARG = "itemId"
    fun detail(itemId: String) = "items/$itemId"
}

/**
 * Ported from AcademyTestApp.swift + ContentView.swift.
 *
 * iOS used a single NavigationSplitView, so list/detail "selection" was
 * handled declaratively via `selectedItemID` and both panes could be on
 * screen at once. Here we use ordinary Navigation-Compose back-stack
 * navigation between two destinations instead - the simpler, more broadly-
 * tested choice for a phone-first app. A true adaptive list-detail pane
 * (Material 3's ListDetailPaneScaffold) would be the more literal
 * NavigationSplitView equivalent on tablets/foldables; see README.md ->
 * "Architecture notes" for why that was deliberately left as a documented
 * next step rather than implemented blind, un-buildable, in this session.
 *
 * One ItemsListViewModel is created here (scoped to this composable's
 * position in the tree, effectively activity-scoped since AcademyTestNavHost
 * is only ever called once from MainActivity) and shared by both
 * destinations, mirroring how ContentView owned a single
 * ItemsListViewModel and passed it down to its children.
 */
@Composable
fun AcademyTestNavHost(
    navController: NavHostController = rememberNavController()
) {
    val viewModel: ItemsListViewModel = viewModel()
    val items by viewModel.items.collectAsStateWithLifecycle()

    NavHost(navController = navController, startDestination = Routes.LIST) {
        composable(Routes.LIST) {
            ItemsListScreen(
                items = items,
                onItemClick = { itemId -> navController.navigate(Routes.detail(itemId)) },
                onToggleFavorite = { itemId -> viewModel.toggleFavorite(itemId) },
                onDeleteItem = { itemId -> viewModel.delete(itemId) },
                onAddItem = { name -> viewModel.addItem(name) }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument(Routes.ITEM_ID_ARG) { type = NavType.StringType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getString(Routes.ITEM_ID_ARG)
            val item = items.firstOrNull { it.id == itemId }

            // Item can briefly be null on the frame it's deleted, right
            // before popBackStack() finishes - skip drawing the detail
            // screen for that frame instead of crashing on a null item.
            if (item != null) {
                ItemDetailScreen(
                    item = item,
                    onToggleFavorite = { viewModel.toggleFavorite(item.id) },
                    onDelete = {
                        viewModel.delete(item.id)
                        navController.popBackStack()
                    },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}
