package com.example.midterm_practice1

// 배송 방식을 enum 클래스를 활용하여 나열
enum class Delivery {STANDARD, EXPEDITED}
class Order(val itemCount: Int)

fun getShopping(
    delivery: Delivery  // Delivery 나열 클래스 타입을 가지는 매개변수
): (Order) -> Double {    // 리턴 타입으로 함다 함수를 가짐
    if(delivery == Delivery.EXPEDITED) {
        // order는 파라미터, -> 뒤는 반환할 식
        return {order -> 6 + 2.1 * order.itemCount}
    }
    return {order -> 61.2 * order.itemCount}
}

fun main() {
    val calculator = getShopping(Delivery.EXPEDITED)
    println("delivery cost : ${calculator(Order(3))}")
}