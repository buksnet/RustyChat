package com.buksnet.rustychat.utils

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

fun formatToTimeChatList(dateStr: String): String {
    val instant = Instant.parse(dateStr + "Z")
    val dateTime = instant.atZone(ZoneId.systemDefault()).toLocalDateTime()
    val today = LocalDate.now()
    val messageDate = dateTime.toLocalDate()

    val daysDiff = ChronoUnit.DAYS.between(messageDate, today).toInt()
    val monthsDiff = ChronoUnit.MONTHS.between(messageDate, today).toInt()
    val yearsDiff = ChronoUnit.YEARS.between(messageDate, today).toInt()

    return when {
        daysDiff == 0 -> dateTime.format(DateTimeFormatter.ofPattern("HH:mm"))
        daysDiff == 1 -> "вчера"
        daysDiff in 2..6 -> "$daysDiff дня назад"
        daysDiff in 7..13 -> "неделю назад"
        daysDiff in 14..20 -> "две недели назад"
        daysDiff in 21..27 -> "три недели назад"
        daysDiff in 28..30 -> "четыре недели назад"
        monthsDiff == 1 -> "месяц назад"
        monthsDiff in 2..4 -> "$monthsDiff месяца назад"
        monthsDiff in 5..11 -> "$monthsDiff месяцев назад"
        yearsDiff == 1 -> "год назад"
        yearsDiff in 2..Int.MAX_VALUE -> messageDate.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
        else -> dateTime.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"))
    }
}

fun formatToTime(dateStr: String): String {
    val instant = Instant.parse(dateStr + "Z")
    val localTime = instant.atZone(ZoneId.systemDefault())
    return localTime.format(DateTimeFormatter.ofPattern("HH:mm"))
}