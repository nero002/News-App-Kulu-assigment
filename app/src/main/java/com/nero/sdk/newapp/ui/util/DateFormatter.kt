package com.nero.sdk.newapp.ui.util

import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Locale

object DateFormatter {
    private val outputFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.US)

    fun format(iso8601: String?): String {
        if (iso8601.isNullOrBlank()) {
            return ""
        }
        return try {
            OffsetDateTime.parse(iso8601).format(outputFormatter)
        } catch (exception: DateTimeParseException) {
            ""
        }
    }
}
