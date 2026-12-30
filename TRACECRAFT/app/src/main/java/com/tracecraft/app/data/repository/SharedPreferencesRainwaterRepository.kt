package com.tracecraft.app.data.repository

import android.content.Context
import com.tracecraft.app.domain.model.RainwaterCalculation
import com.tracecraft.app.domain.repository.RainwaterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import kotlinx.coroutines.Dispatchers

class SharedPreferencesRainwaterRepository(context: Context) : RainwaterRepository {
    private val preferences =
        context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)
    private val calculations = MutableStateFlow(readSavedCalculations())

    override fun observeCalculations(): Flow<List<RainwaterCalculation>> =
        calculations.asStateFlow()

    override suspend fun saveCalculation(calculation: RainwaterCalculation) {
        val updated = (calculations.value.filterNot { it.id == calculation.id } + calculation)
            .sortedByDescending { it.createdAtMillis }
        val encoded = JSONArray().apply {
            updated.forEach { item ->
                put(
                    JSONObject()
                        .put("id", item.id)
                        .put("createdAtMillis", item.createdAtMillis)
                        .put("roofAreaSquareMeters", item.roofAreaSquareMeters)
                        .put("rainfallMillimeters", item.rainfallMillimeters)
                        .put("runoffCoefficient", item.runoffCoefficient)
                        .put("harvestableLiters", item.harvestableLiters),
                )
            }
        }.toString()

        withContext(Dispatchers.IO) {
            if (!preferences.edit().putString(CALCULATIONS_KEY, encoded).commit()) {
                throw IOException("Could not save the calculation to local storage.")
            }
            calculations.value = updated
        }
    }

    private fun readSavedCalculations(): List<RainwaterCalculation> {
        val saved = preferences.getString(CALCULATIONS_KEY, null) ?: return emptyList()
        val json = JSONArray(saved)
        return List(json.length()) { index ->
            val item = json.getJSONObject(index)
            RainwaterCalculation(
                id = item.getString("id"),
                createdAtMillis = item.getLong("createdAtMillis"),
                roofAreaSquareMeters = item.getDouble("roofAreaSquareMeters"),
                rainfallMillimeters = item.getDouble("rainfallMillimeters"),
                runoffCoefficient = item.getDouble("runoffCoefficient"),
                harvestableLiters = item.getDouble("harvestableLiters"),
            )
        }.sortedByDescending { it.createdAtMillis }
    }

    private companion object {
        const val PREFERENCES_NAME = "tracecraft_calculations"
        const val CALCULATIONS_KEY = "saved_calculations"
    }
}
