/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.lunchtray.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.lunchtray.R
import com.example.lunchtray.datasource.DataSource
import com.example.lunchtray.model.MenuItem.StarterItem

@Composable
fun EntreeMenuScreen(
    options: List<StarterItem>,
    onCancelButtonClicked: () -> Unit,
    onNextButtonClicked: () -> Unit,
    onSelectionChanged: (StarterItem) -> Unit,
    modifier: Modifier = Modifier
) {
    // Pass the modifier through — BaseMenuScreen will apply it to its scrollable Column
    BaseMenuScreen(
        options = options,
        onCancelButtonClicked = onCancelButtonClicked,
        onNextButtonClicked = onNextButtonClicked,
        onSelectionChanged = { item ->
            // Safe cast: only call if it's a StarterItem (which it always is here)
            if (item is StarterItem) {
                onSelectionChanged(item)
            }
        },
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun EntreeMenuPreview() {
    // For preview, we can use fillMaxSize + padding (scroll handled internally)
    EntreeMenuScreen(
        options = DataSource.starterMenuItems,
        onCancelButtonClicked = {},
        onNextButtonClicked = {},
        onSelectionChanged = {},
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.padding_medium))
        // ❌ No need for .verticalScroll() here — BaseMenuScreen handles it
    )
}