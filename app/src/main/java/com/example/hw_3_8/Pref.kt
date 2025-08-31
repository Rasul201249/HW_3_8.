package com.example.hw_3_8

import android.content.Context
import android.content.SharedPreferences

class Pref(context: Context) {

    private val pref: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun setValue(value: Int) {
        pref.edit().putInt(KEY_COUNTER, value).apply()
    }

    fun getValue(): Int {
        return pref.getInt(KEY_COUNTER, 0)
    }

    companion object {
        private const val PREF_NAME = "counter_prefs"
        private const val KEY_COUNTER = "counter_value"
    }
}









