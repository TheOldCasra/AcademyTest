package it.beatcode.academytest.data

import java.util.UUID

/**
 * A single item in the list.
 *
 * --- Porting note (iOS -> Android) ---
 * The iOS source (`ViewModels/ItemViewModel.swift`) models this as an
 * `@Observable final class`: a *reference* type. The list screen and the
 * detail screen held the *same* instance, so toggling "favorite" from the
 * detail screen updated the list instantly, for free, via shared identity.
 *
 * On Android/Compose we intentionally use an immutable `data class` instead
 * of trying to recreate that reference-sharing pattern. Compose is built
 * around unidirectional data flow: a single source of truth (the ViewModel)
 * holds the real list, screens receive immutable copies of the data to
 * render, and any change is sent back up as an event (e.g. onToggleFavorite)
 * rather than mutated in place. It's a different idiom for the same UX
 * result, and it's the idiomatic, testable way to do it on this platform -
 * see README.md -> "Architecture notes" for the fuller explanation.
 */
data class Item(
    val id: String = UUID.randomUUID().toString(),
    val creationIndex: Int,
    val name: String,
    val isFavorite: Boolean
)
