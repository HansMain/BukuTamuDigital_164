package uts.pab.butadi_164.utils

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object DateUtils {

    private val localeId_164 = Locale("id", "ID")

    fun formatDateTime(timestamp_164: Long): String {
        val sdf_164 = SimpleDateFormat("dd MMM yyyy, HH:mm:ss", localeId_164)
        return sdf_164.format(Date(timestamp_164))
    }

    fun formatDateOnly(timestamp_164: Long): String {
        val sdf_164 = SimpleDateFormat("EEEE, dd MMMM yyyy", localeId_164)
        return sdf_164.format(Date(timestamp_164))
    }

    fun getStartOfTodayMillis(): Long {
        val calendar_164 = Calendar.getInstance()
        calendar_164.set(Calendar.HOUR_OF_DAY, 0)
        calendar_164.set(Calendar.MINUTE, 0)
        calendar_164.set(Calendar.SECOND, 0)
        calendar_164.set(Calendar.MILLISECOND, 0)
        return calendar_164.timeInMillis
    }

    fun getEndOfTodayMillis(): Long {
        val calendar_164 = Calendar.getInstance()
        calendar_164.set(Calendar.HOUR_OF_DAY, 23)
        calendar_164.set(Calendar.MINUTE, 59)
        calendar_164.set(Calendar.SECOND, 59)
        calendar_164.set(Calendar.MILLISECOND, 999)
        return calendar_164.timeInMillis
    }
}

