package com.example.my_app

import co.touchlab.kermit.Logger
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.time.Clock
import kotlin.time.Instant


class TimeZoneHelperImpl : TimeZoneHelper {

    override fun getTimeZoneStrings(): List<String> {
        return try {
            val zones = TimeZone.availableZoneIds.toList()
            // Якщо система нічого не повернула, даємо список вручну
            if (zones.isEmpty()) {
                listOf(
                    "UTC",
                    "Europe/Kyiv",
                    "Europe/London",
                    "Europe/Paris",
                    "America/New_York",
                    "America/Los_Angeles",
                    "Asia/Tokyo",
                    "Australia/Sydney"
                ).sorted()
            } else {
                zones.sorted()
            }
        } catch (e: Exception) {
            listOf("UTC", "Europe/Kyiv")
        }
    }



    override fun currentTime(): String {
        val currentMoment: Instant = Clock.System.now()
        val dateTime: LocalDateTime = currentMoment
            .toLocalDateTime(TimeZone.currentSystemDefault())
        return formatDateTime(dateTime)
    }

    override fun currentTimeZone(): String {
        return try {
            TimeZone.currentSystemDefault().id
        } catch (e: Exception) {
            "Europe/Kyiv"
        }
    }

    override fun hoursFromTimeZone(otherTimeZoneId: String): Double {
        val currentTimeZone = try {
            TimeZone.currentSystemDefault()
        } catch (e: Exception) {
            TimeZone.of("Europe/Kyiv")
        }
        val currentUTCInstant: Instant = Clock.System.now()
        val otherTimeZone = try {
            TimeZone.of(otherTimeZoneId)
        } catch (e: Exception) {
            TimeZone.UTC
        }

        val currentDateTime: LocalDateTime = currentUTCInstant.toLocalDateTime(currentTimeZone)
        val currentOtherDateTime: LocalDateTime = currentUTCInstant.toLocalDateTime(otherTimeZone)
        return abs((currentDateTime.hour - currentOtherDateTime.hour) * 1.0)
    }

    override fun getTime(timezoneId: String): String {
        return try {
            val timezone = TimeZone.of(timezoneId)
            val currentMoment: Instant = Clock.System.now() // Тепер це має підсвічуватись правильно
            val dateTime: LocalDateTime = currentMoment.toLocalDateTime(timezone)
            formatDateTime(dateTime)
        } catch (e: Exception) {
            "Error Time"
        }
    }

    override fun getDate(timezoneId: String): String {
        return try {
            val timezone = TimeZone.of(timezoneId)
            val currentMoment: Instant = Clock.System.now()
            val dateTime: LocalDateTime = currentMoment.toLocalDateTime(timezone)
            "${dateTime.dayOfWeek.name.lowercase().replaceFirstChar { it.uppercase() }}, " +
                    "${dateTime.month.name.lowercase().replaceFirstChar { it.uppercase() }} ${dateTime.date.dayOfMonth}"
        } catch (e: Exception) {
            "Unknown Date"
        }
    }

    override fun search(
        startHour: Int,
        endHour: Int,
        timezoneStrings: List<String>
    ): List<Int> {
        val goodHours = mutableListOf<Int>()
        val timeRange = IntRange(max(0, startHour), min(23, endHour))

        // Захищаємо отримання поточної зони
        val currentTimeZone = try {
            TimeZone.currentSystemDefault()
        } catch (e: Exception) {
            TimeZone.UTC
        }

        for (hour in timeRange) {
            var isGoodHour = false
            for (zone in timezoneStrings) {
                // Захищаємо створення TimeZone.of(zone)
                val timezone = try {
                    TimeZone.of(zone)
                } catch (e: Exception) {
                    continue // Пропускаємо невідому зону і йдемо далі
                }

                if (timezone == currentTimeZone) {
                    continue
                }

                if (!isValid(
                        timeRange = timeRange,
                        hour = hour,
                        currentTimeZone = currentTimeZone,
                        otherTimeZone = timezone
                    )
                ) {
                    isGoodHour = false
                    break
                } else {
                    isGoodHour = true
                }
            }
            if (isGoodHour) {
                goodHours.add(hour)
            }
        }
        return goodHours
    }

    private fun formatDateTime(dateTime: LocalDateTime): String {
        val stringBuilder = StringBuilder()
        val minute = dateTime.minute
        var hour = dateTime.hour % 12
        if (hour == 0) hour = 12
        val amPm = if (dateTime.hour < 12) " am" else " pm"
        stringBuilder.append(hour.toString())
        stringBuilder.append(":")
        if (minute < 10) {
            stringBuilder.append('0')
        }
        stringBuilder.append(minute.toString())
        stringBuilder.append(amPm)
        return stringBuilder.toString()
    }

    private fun isValid(
        timeRange: IntRange,
        hour: Int,
        currentTimeZone: TimeZone,
        otherTimeZone: TimeZone
    ): Boolean {
        if (hour !in timeRange) {
            return false
        }
        val currentUTCInstant: Instant = Clock.System.now()
        val currentOtherDateTime: LocalDateTime = currentUTCInstant.toLocalDateTime(otherTimeZone)
        val otherDateTimeWithHour = LocalDateTime(
            currentOtherDateTime.year,
            currentOtherDateTime.monthNumber,
            currentOtherDateTime.dayOfMonth,
            hour,
            0,
            0,
            0
        )
        val localInstant = otherDateTimeWithHour.toInstant(currentTimeZone)
        val convertedTime = localInstant.toLocalDateTime(otherTimeZone)
        Logger.d("Hour $hour in Time Range ${otherTimeZone.id} is ${convertedTime.hour}")
        return convertedTime.hour in timeRange
    }
}