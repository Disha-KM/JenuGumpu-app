package com.jenugumpu.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

object BatchIdGenerator {
    fun generate(): String {
        val dateFormat = SimpleDateFormat("yyMMdd", Locale.getDefault())
        val date = dateFormat.format(Date())
        val randomPart = Random.nextInt(1000, 9999)
        return "JG-$date-$randomPart"
    }
}
