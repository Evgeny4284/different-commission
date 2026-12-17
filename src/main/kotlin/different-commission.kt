fun main() {
    val commission = calculateCommission(
        cardType = "Mastercard",
        transferAmount = 150_000
    )

    if (commission == -1) {
        println("Операция заблокирована")
    } else {
        println("Комиссия: $commission руб.")
    }
}

fun calculateCommission(
    cardType: String = "Мир",
    previousMonthTransfers: Int = 0,
    transferAmount: Int
): Int {
    if (transferAmount <= 0 || previousMonthTransfers < 0) {
        return -1
    }

    if (
        transferAmount > 150_000 ||
        previousMonthTransfers + transferAmount > 600_000
    ) {
        return -1
    }

    return when (cardType) {
        "Mastercard" -> {
            val freeLimitRemainder = if (previousMonthTransfers < 75_000) {
                75_000 - previousMonthTransfers
            } else {
                0
            }

            val amountWithCommission = if (transferAmount > freeLimitRemainder) {
                transferAmount - freeLimitRemainder
            } else {
                0
            }

            if (amountWithCommission > 0) {
                (amountWithCommission * 0.006).toInt() + 20
            } else {
                0
            }
        }

        "Visa" -> {
            val commission = (transferAmount * 0.0075).toInt()

            if (commission < 35) {
                35
            } else {
                commission
            }
        }

        "Мир" -> 0

        else -> -1
    }
}