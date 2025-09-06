package com.example.practice_two.ui.theme

enum class Food{pizza, burger, chicken}

class Lunch(var menu:Food, var price: Int) {
    fun choice_lunch() {
        println("menu : ${menu}, price : ${price}")
    }
}

fun main() {
    // add 함수는 MutableList<>일 때 사용 가능
    // <T> : Lunch 사용함
    var lunch: MutableList<Lunch> = mutableListOf()
    lunch.add(Lunch(Food.pizza, 15000))
    lunch.add(Lunch(Food.burger, 7000))
    lunch.add(Lunch(Food.chicken, 25000))

    var myLunch = lunch.filter{it.price < 10000}
    for (it in myLunch){
        // lunch.choice_lunch()
        it.choice_lunch()
    }

}
