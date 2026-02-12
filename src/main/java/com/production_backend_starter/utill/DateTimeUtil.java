package com.production_backend_starter.utill;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class DateTimeUtil {

    public static String formatLocalDateTimeToString(LocalDateTime dateTime) {
        return Optional.ofNullable(dateTime)
                .map(d -> d.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME))
                .orElse(null);
    }

    public static Timestamp toTimestamp(LocalDateTime dateTime) {
        return Optional.ofNullable(dateTime)
                .map(Timestamp::valueOf)
                .orElse(null);
    }

}
