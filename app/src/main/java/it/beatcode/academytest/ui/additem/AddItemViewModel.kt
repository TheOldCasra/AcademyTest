package it.beatcode.academytest.ui.additem

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Ported from ViewModels/AddItemViewModel.swift.
 *
 * Deliberately NOT an androidx.lifecycle.ViewModel: like its iOS
 * counterpart (a plain @Observable owned locally by AddItemView via
 * @State), this only needs to live as long as the add-item sheet is on
 * screen. It's created fresh with `remember { AddItemViewModel() }` each
 * time the sheet opens, so the text field always starts blank - see
 * AddItemSheet.kt.
 */
class AddItemViewModel {
    var name by mutableStateOf("")

    val trimmedName: String
        get() = name.trim()

    val canSave: Boolean
        get() = trimmedName.isNotEmpty()
}
