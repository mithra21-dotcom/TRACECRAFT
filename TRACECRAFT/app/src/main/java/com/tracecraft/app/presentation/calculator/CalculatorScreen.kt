package com.tracecraft.app.presentation.calculator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.tracecraft.app.presentation.components.EmptyStateCard
import com.tracecraft.app.presentation.components.PageIntro
import com.tracecraft.app.presentation.components.ResponsivePage
import com.tracecraft.app.presentation.components.formatNumber

@Composable
fun CalculatorScreen(
    state: CalculatorUiState,
    onRoofAreaChanged: (String) -> Unit,
    onRainfallChanged: (String) -> Unit,
    onCalculate: () -> Unit,
) {
    ResponsivePage {
        item {
            PageIntro(
                eyebrow = "HARVEST ESTIMATOR",
                title = "Estimate your rainwater.",
                description = "A quick planning estimate based on your roof area and rainfall.",
            )
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    OutlinedTextField(
                        value = state.roofAreaInput,
                        onValueChange = onRoofAreaChanged,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Roof area") },
                        suffix = { Text("m²") },
                        supportingText = { Text("Approximate horizontal catchment area") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    )
                    OutlinedTextField(
                        value = state.rainfallInput,
                        onValueChange = onRainfallChanged,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Rainfall") },
                        suffix = { Text("mm") },
                        supportingText = { Text("Enter rainfall for the period you are planning") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    )
                    Text(
                        text = "Estimate uses an 80% collection factor to account for typical roof and system losses.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    state.errorMessage?.let { message ->
                        Text(
                            text = message,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                    Button(
                        onClick = onCalculate,
                        enabled = !state.isSaving,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        if (state.isSaving) {
                            CircularProgressIndicator(
                                modifier = Modifier.padding(end = 10.dp),
                                color = MaterialTheme.colorScheme.onPrimary,
                            )
                            Text("Saving estimate…")
                        } else {
                            Text("Calculate my estimate", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
        state.result?.let { calculation ->
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                    ),
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "ESTIMATED HARVEST",
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "${formatNumber(calculation.harvestableLiters)} L",
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            style = MaterialTheme.typography.displaySmall,
                        )
                        Text(
                            text = "This estimate is saved to your history. Actual collection varies with weather and system design.",
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
            }
        }
        item {
            EmptyStateCard(
                title = "A simple planning estimate",
                description = "Roof area × rainfall × 0.8 collection factor = estimated litres.",
                icon = Icons.Outlined.Calculate,
            )
        }
    }
}
