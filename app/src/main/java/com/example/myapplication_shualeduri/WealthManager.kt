package com.example.myapplication_shualeduri

class WealthManager {
    fun calculateK(): Double = (USER_NAME.length + USER_SURNAME.length).toDouble() / BIRTH_DAY

    fun calculateFinalSavings(income: Double, expenses: Double): Double {
        return (income - expenses) * calculateK()
    }

    companion object {
        const val USER_NAME = "Nika"
        const val USER_SURNAME = "Tandashvili"
        const val BIRTH_DAY = 23

        fun isSurnameStartsWithVowel(): Boolean {
            val c = USER_SURNAME.firstOrNull()?.lowercaseChar() ?: return false
            return c in listOf('a', 'e', 'i', 'o', 'u')
        }
    }
}
