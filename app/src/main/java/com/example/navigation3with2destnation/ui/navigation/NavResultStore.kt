package com.example.navigation3.ui.navigation

class NavResultStore {
    private val _results = mutableMapOf<String, Any?>()
    
    // Set result for a specific key
    fun setResult(key: String, result: Any?) {
        _results[key] = result
    }
    
    // Get result for a key and optionally remove it
    fun getResult(key: String, removeAfterRead: Boolean = true): Any? {
        val result = _results[key]
        if (removeAfterRead) _results.remove(key)
        return result
    }
}
