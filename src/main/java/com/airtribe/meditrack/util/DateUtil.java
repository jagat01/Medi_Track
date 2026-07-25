package com.airtribe.meditrack.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for Date and LocalDateTime formatting, parsing, and operations.
 */
public final class DateUtil {

    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm";
    public static final String DISPLAY_FORMAT = "dd MMM yyyy, hh:mm a";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern(DISPLAY_FORMAT);

    private DateUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated.");
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) return "N/A";
        return dateTime.format(FORMATTER);
    }

    public static String formatDisplayDateTime(LocalDateTime dateTime) {
        if (dateTime == null) return "N/A";
        return dateTime.format(DISPLAY_FORMATTER);
    }

    public static LocalDateTime parseDateTime(String text) {
        if (text == null || text.trim().isEmpty() || text.equalsIgnoreCase("N/A")) {
            return LocalDateTime.now();
        }
        try {
            return LocalDateTime.parse(text.trim(), FORMATTER);
        } catch (Exception e) {
            // Fallback to ISO parsing if standard fails
            try {
                return LocalDateTime.parse(text.trim());
            } catch (Exception ex) {
                return LocalDateTime.now();
            }
        }
    }

    public static String getCurrentTimestamp() {
        return formatDateTime(LocalDateTime.now());
    }
}
