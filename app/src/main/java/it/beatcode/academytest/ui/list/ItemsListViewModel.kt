package it.beatcode.academytest.ui.list

import androidx.lifecycle.ViewModel
import it.beatcode.academytest.data.Item
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Ported from ViewModels/ItemsListViewModel.swift.
 *
 * Owns the single source of truth for the item list and exposes it as a
 * StateFlow the UI collects with collectAsStateWithLifecycle(). Every
 * mutation republishes a new, freshly-sorted list (immutable data +
 * unidirectional flow) instead of mutating shared objects in place - see
 * the doc comment on Item for why that's a deliberate change from the
 * iOS source.
 *
 * Scope: created once via viewModel() where the nav graph is built (see
 * AcademyTestNavHost), then shared by the list screen, the detail screen
 * and the add-item sheet - the same way the iOS ContentView held one
 * ItemsListViewModel and passed it down to its children.
 */
class ItemsListViewModel : ViewModel() {

    private val _items = MutableStateFlow(sorted(defaultItems))
    val items: StateFlow<List<Item>> = _items.asStateFlow()

    private var nextCreationIndex: Int =
        (defaultItems.maxOfOrNull { it.creationIndex } ?: 0) + 1

    /** Looks up a single item by id, for the detail screen. */
    fun item(id: String): Item? = _items.value.firstOrNull { it.id == id }

    @Suppress("unused")
    fun addItem(name: String): Item {
        val trimmedName = name.trim()
        val newItem = Item(
            creationIndex = nextCreationIndex,
            name = trimmedName,
            isFavorite = false
        )
        nextCreationIndex += 1
        _items.value = sorted(_items.value + newItem)
        return newItem
    }

    fun toggleFavorite(id: String) {
        _items.value = sorted(
            _items.value.map { item ->
                if (item.id == id) item.copy(isFavorite = !item.isFavorite) else item
            }
        )
    }

    fun delete(id: String) {
        _items.value = _items.value.filterNot { it.id == id }
    }

    private fun sorted(items: List<Item>): List<Item> =
        items.sortedWith(compareBy({ it.name.lowercase() }, { it.creationIndex }))

    companion object {
        val defaultItems: List<Item> = listOf(
            Item(creationIndex = 0, name = "Lupo 🐺", isFavorite = true),
            Item(creationIndex = 1, name = "Giraffa 🦒", isFavorite = false),
            Item(creationIndex = 2, name = "Leone 🦁", isFavorite = false)
        )
    }
}
