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

import androidx.lifecycle.ViewModel
import com.example.lunchtray.model.MenuItem.DessertItem
import com.example.lunchtray.model.MenuItem.MainItem
import com.example.lunchtray.model.MenuItem.StarterItem
import com.example.lunchtray.model.OrderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.NumberFormat

class OrderViewModel : ViewModel() {

    private val taxRate = 0.08

    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun updateEntree(entree: StarterItem) {
        _uiState.update { currentState ->
            val previousPrice = currentState.entree?.price ?: 0.0
            val newTotal = currentState.itemTotalPrice - previousPrice + entree.price
            val tax = newTotal * taxRate
            currentState.copy(
                entree = entree,
                itemTotalPrice = newTotal,
                orderTax = tax,
                orderTotalPrice = newTotal + tax
            )
        }
    }

    fun updateSideDish(sideDish: MainItem) {
        _uiState.update { currentState ->
            val previousPrice = currentState.sideDish?.price ?: 0.0
            val newTotal = currentState.itemTotalPrice - previousPrice + sideDish.price
            val tax = newTotal * taxRate
            currentState.copy(
                sideDish = sideDish,
                itemTotalPrice = newTotal,
                orderTax = tax,
                orderTotalPrice = newTotal + tax
            )
        }
    }

    fun updateAccompaniment(accompaniment: DessertItem) {
        _uiState.update { currentState ->
            val previousPrice = currentState.accompaniment?.price ?: 0.0
            val newTotal = currentState.itemTotalPrice - previousPrice + accompaniment.price
            val tax = newTotal * taxRate
            currentState.copy(
                accompaniment = accompaniment,
                itemTotalPrice = newTotal,
                orderTax = tax,
                orderTotalPrice = newTotal + tax
            )
        }
    }

    fun resetOrder() {
        _uiState.value = OrderUiState()
    }
}

fun Double.formatPrice(): String {
    return NumberFormat.getCurrencyInstance().format(this)
}