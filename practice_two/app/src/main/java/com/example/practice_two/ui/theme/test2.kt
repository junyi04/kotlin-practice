package com.example.practice_two.ui.theme

fun main() {
    while (true) {
        val a = readLine() ?: "NPE Test"

        if (!a.all {it.isLetter() && it in 'a'..'z' || it in 'A'..'Z'}) {
            val newA = a.filter { !it.isLetter() }
            println("error with = $newA")
            break
        }
        println(a.uppercase())
    }
}