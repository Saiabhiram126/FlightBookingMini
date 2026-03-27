package com.example.flightbooking.util;

import lombok.experimental.UtilityClass;
import java.time.LocalDateTime;

@UtilityClass
public class DateTimeUtils {

    public boolean isValidDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        if (startDate == null || endDate == null) {
            return false;
        }
        return startDate.isBefore(endDate) || startDate.isEqual(endDate);
    }

    public boolean isLongTimeAgo(LocalDateTime dateTime, int days) {
        LocalDateTime nDaysAgo = LocalDateTime.now().minusDays(days);
        return dateTime.isBefore(nDaysAgo);
    }

    public long getDaysBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) {
            return 0;
        }
        return java.time.temporal.ChronoUnit.DAYS.between(start, end);
    }
}
