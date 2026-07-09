package it.beatcode.academytest.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import it.beatcode.academytest.R
import it.beatcode.academytest.ui.theme.FavoriteGold

/**
 * Ported from Views/FavoriteButton.swift.
 *
 * The iOS version used a two-way @Binding<Bool> so the button could flip
 * the value directly (`isFavorite.toggle()`). Compose favours one-way data
 * flow: this takes the current value plus an onToggle callback, and the
 * caller (ultimately ItemsListViewModel) owns the actual state change.
 */
@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(onClick = onToggle, modifier = modifier) {
        Icon(
            imageVector = if (isFavorite) Icons.Filled.Star else Icons.Filled.StarBorder,
            contentDescription = stringResource(
                if (isFavorite) R.string.favorite_remove else R.string.favorite_add
            ),
            tint = if (isFavorite) FavoriteGold else LocalContentColor.current,
            modifier = Modifier.size(28.dp)
        )
    }
}
