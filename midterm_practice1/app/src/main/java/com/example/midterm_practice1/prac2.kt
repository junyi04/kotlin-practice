package com.example.midterm_practice1

fun main() {
    while (true) {
        var str = readLine()
        val strA = str!!.filter { it.isLetter() }

        if (str == strA) {
            println(str.lowercase())
        }
        else {
            print(str.replace(Regex("[a-zA-Z]"), ""))
            break
        }
    }
}

