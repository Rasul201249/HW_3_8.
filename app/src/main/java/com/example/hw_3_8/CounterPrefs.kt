package com.example.hw_3_8



import android.content.Context
import android.content.SharedPreferences

class CounterPrefs(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREF_NAME = "counter_prefs"
        private const val KEY_COUNTER = "counter_value"
    }

    fun saveCounter(value: Int) {
        prefs.edit().putInt(KEY_COUNTER, value).apply()
    }

    fun getCounter(): Int {
        return prefs.getInt(KEY_COUNTER, 0)
    }
}


