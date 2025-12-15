/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.marsphotos.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.marsphotos.R
import com.example.marsphotos.ui.screens.HomeScreen
import com.example.marsphotos.ui.screens.MarsViewModel
import com.example.marsphotos.ui.screens.ResultScreen
import com.example.marsphotos.ui.theme.MarsPhotosTheme

@Composable
fun MarsPhotosApp() {
    // Define el comportamiento de scroll para la TopAppBar
    // enterAlwaysScrollBehavior hace que la app bar se muestre al hacer scroll hacia arriba
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    // Scaffold es el layout principal que proporciona estructura básica de Material Design
    Scaffold(
        // Conecta el comportamiento de scroll con el Scaffold
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        // Incluye la TopAppBar personalizada
        topBar = { MarsTopAppBar(scrollBehavior = scrollBehavior) }
    ) {
        // 'it' aquí se refiere a los PaddingValues que Scaffold proporciona automáticamente
        // para evitar que el contenido se solape con la app bar
        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            // Obtiene una instancia del ViewModel usando la función viewModel()
            // Esto mantiene el ViewModel durante la recomposición
            val marsViewModel: MarsViewModel = viewModel()

            // Llama al composable HomeScreen pasando:
            // - El estado actual de la UI desde el ViewModel
            // - Los padding values para el contenido
            HomeScreen(
                marsUiState = marsViewModel.marsUiState,
                contentPadding = it,
            )
        }
    }
}

@Composable
fun MarsTopAppBar(scrollBehavior: TopAppBarScrollBehavior, modifier: Modifier = Modifier) {
    // TopAppBar centrada (título en el centro)
    CenterAlignedTopAppBar(
        // Aplica el comportamiento de scroll
        scrollBehavior = scrollBehavior,
        title = {
            Text(
                // Obtiene el nombre de la app desde los recursos de strings
                text = stringResource(R.string.app_name),
                // Aplica un estilo de tipografía específico de Material Theme
                style = MaterialTheme.typography.headlineSmall,
            )
        },
        modifier = modifier
    )
}

