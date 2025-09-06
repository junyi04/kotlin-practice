package com.example.midterm_practice1

enum class Food{pizza, burger, chicken}

class Lunch(var menu: Food, var price: Int) {
    fun choice_lunch() {
        println("menu : ${menu}, price : ${price}")
    }
}

fun main() {
    // lunch는 Lunch 클래스 객체들의 리스트
    var lunch: MutableList<Lunch> = mutableListOf()
    lunch.add(Lunch(Food.pizza, 15000))
    lunch.add(Lunch(Food.burger, 7000))
    lunch.add(Lunch(Food.chicken, 25000))

    // it은 lunch의 요소 하나하나를 말함
    // it.price <=> (lunch -> lunch.price)와 같이 명시해야 함
    var myLunch = lunch.filter { it.price < 10000 }
    for (lunch in myLunch) {
        lunch.choice_lunch()
    }
}