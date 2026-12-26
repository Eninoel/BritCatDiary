package com.britcat.diary.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

/**
 * Date/time utility functions.
 */
object DateUtils {

    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    private val dateFormat = SimpleDateFormat("d MMMM", Locale.getDefault())
    private val fullDateFormat = SimpleDateFormat("d MMMM yyyy", Locale.getDefault())

    /**
     * Returns start of day (00:00:00) for the given timestamp.
     */
    fun startOfDay(timestamp: Long = System.currentTimeMillis()): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = timestamp
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return calendar.timeInMillis
    }

    /**
     * Returns end of day (23:59:59.999) for the given timestamp.
     */
    fun endOfDay(timestamp: Long = System.currentTimeMillis()): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = timestamp
            set(Calendar.HOUR_OF_DAY, 23)
            set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59)
            set(Calendar.MILLISECOND, 999)
        }
        return calendar.timeInMillis
    }

    /**
     * Returns start of the week (Monday) for the given timestamp.
     */
    fun startOfWeek(timestamp: Long = System.currentTimeMillis()): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = timestamp
            firstDayOfWeek = Calendar.MONDAY
            set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return calendar.timeInMillis
    }

    /**
     * Returns start of the month for the given timestamp.
     */
    fun startOfMonth(timestamp: Long = System.currentTimeMillis()): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = timestamp
            set(Calendar.DAY_OF_MONTH, 1)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return calendar.timeInMillis
    }

    /**
     * Format timestamp as time string (HH:mm).
     */
    fun formatTime(timestamp: Long): String {
        return timeFormat.format(Date(timestamp))
    }

    /**
     * Format timestamp as date string (d MMMM).
     */
    fun formatDate(timestamp: Long): String {
        return dateFormat.format(Date(timestamp))
    }

    /**
     * Format timestamp as full date string (d MMMM yyyy).
     */
    fun formatFullDate(timestamp: Long): String {
        return fullDateFormat.format(Date(timestamp))
    }

    /**
     * Returns a human-readable relative time string (e.g., "3 ч назад", "45 мин назад").
     */
    fun relativeTime(timestamp: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - timestamp

        val hours = TimeUnit.MILLISECONDS.toHours(diff)
        val minutes = TimeUnit.MILLISECONDS.toMinutes(diff)

        return when {
            hours >= 24 -> "${hours / 24} дн назад"
            hours >= 1 -> "$hours ч назад"
            minutes >= 1 -> "$minutes мин назад"
            else -> "только что"
        }
    }

    /**
     * Check if two timestamps are on the same day.
     */
    fun isSameDay(timestamp1: Long, timestamp2: Long): Boolean {
        return startOfDay(timestamp1) == startOfDay(timestamp2)
    }

    /**
     * Check if the timestamp is today.
     */
    fun isToday(timestamp: Long): Boolean {
        return isSameDay(timestamp, System.currentTimeMillis())
    }

    /**
     * Check if the timestamp is yesterday.
     */
    fun isYesterday(timestamp: Long): Boolean {
        val yesterday = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1)
        return isSameDay(timestamp, yesterday)
    }
}
