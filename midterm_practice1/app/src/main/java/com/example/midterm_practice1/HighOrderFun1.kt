package com.example.midterm_practice1

fun main() {
    // a: Int는 여기서 쓰이고 있지 않음.
    fun high_order_fun(a: Int, operation: (Int, Int) -> Int) {
        println("---- high order function ----")
        val result = operation(2, 3)
        println("operation result : $result")
    }

    high_order_fun(1) { a, b ->
        println("function execution")
        a + b
    }
}

// 밑에 함수 호출 부분이 위에 함수 구현 부분의 operation 부분에 해당.
// result에서 operation 호출할 때 그 부분이 들어감.