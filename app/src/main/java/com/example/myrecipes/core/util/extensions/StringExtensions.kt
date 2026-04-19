package com.example.myrecipes.core.util.extensions

fun String.containsNumber(): Boolean {
    val regex = Regex(".*\\d+.*")
    return regex.matches(this)
}

fun String.containsUpperCase(): Boolean {
    val regex = Regex(".*[A-Z]+.*")
    return regex.matches(this)
}

fun String.containsSpecialChar(): Boolean {
    val regex = Regex(".*[^A-Za-z\\d]+.*")
    return regex.matches(this)
}

fun String.toFormattedPhoneNumber(): String {
    if (this.length != 11) {
        throw IllegalArgumentException("O número de telefone deve conter 11 dígitos")
    }

    if (!this.all { it.isDigit() }) {
        throw IllegalArgumentException("O número de telefone deve conter apenas dígitos")
    }

    // XX X XXXX-XXXX
    val areaCode = this.substring(0,2)
    val firstDigit = this.substring(2,3)
    val firstPart = this.substring(3,7)
    val secondPart = this.substring(7,11)

    return "$areaCode $firstDigit $firstPart-$secondPart"
}

fun String.getInitials() : String {
    val nameParts = this.split(" ")
    return if (nameParts.size >= 2) {
        "${nameParts[0].firstOrNull() ?: '?'}${nameParts[1].firstOrNull() ?: '?'}"
    } else if (nameParts.isNotEmpty() && nameParts[0].isNotEmpty()) {
        "${nameParts[0].first()}"
    } else {
        "??"
    }
}