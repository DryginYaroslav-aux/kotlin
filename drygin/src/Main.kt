fun main() {
   //ЗАДАНИЕ 1
    val amount = 50002.0
    val commissionRate = 0.0075 // 0.75%
    val minCommission = 35.0
    val calculatedCommission = amount * commissionRate
    val finalCommission = if (calculatedCommission < minCommission) minCommission else calculatedCommission
    println("Сумма перевода: $amount руб.")
    println("Комиссия: $finalCommission руб.")

// ЗАДАНИЕ 2
val likes = 252
val likeWord = when {
    likes % 10 == 1 && likes % 100 != 11 -> "лайк"
    likes % 10 in 2..4 && (likes % 100 < 10 || likes % 100 > 20) -> "лайка"
    else -> "лайков"
}
println("У вас $likes $likeWord.")
        //ЗАДАНИЕ 3
    val purchaseAmount = 12000.0
    val isRegularCustomer = true // Установил true, если пользователь постоянный, иначе false
    var discount = 0.0
    when {
        purchaseAmount > 0 && purchaseAmount <= 1000 -> discount = 0.0
        purchaseAmount in 1001.0..10000.0 -> discount = 100.0
        purchaseAmount > 10000 -> discount = purchaseAmount * 0.05
    }
    if (isRegularCustomer) {
        discount += (purchaseAmount - discount) * 0.01
    }


    val finalAmount = purchaseAmount - discount

    // Вывод результатов
    println("Сумма покупки: $purchaseAmount руб.")
    println("Скидка: $discount руб.")
    println("Итоговая сумма к оплате: $finalAmount руб.")

}
