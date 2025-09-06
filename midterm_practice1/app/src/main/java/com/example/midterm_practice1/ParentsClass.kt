package com.example.midterm_practice1

// 클래스 상속
// 부모 클래스는 open 한정자를 사용하여 선언
open class Person(school: String) {
    var school = school
    open fun print_school() {
        println(school)
    }
}

// Grade의 부모 클래스인 Person 명시 -> Person(school)
public class Grade constructor(school: String, name: String, score: Int): Person(school) {
    var score = score
    fun change_score(changed_score: Int) {
        score = changed_score
    }
    fun print_score() {
        println(score)
    }
}

fun main() {
    var Kang = Grade("PNU", "Kang", 80)
    Kang.print_score()
    Kang.change_score(95)
    Kang.print_score()
    Kang.print_school()
    // 부모 클래스 메소드 호출
}

