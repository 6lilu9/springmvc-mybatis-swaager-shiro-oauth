package com.lilu.sleeplogexporter.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class TimeUtils {
    private static final String DATE_TIME = "yyyy-MM-dd HH:mm:ss";
    private static final String DATE = "yyyy-MM-dd";

    public static String toDateTime(long millis) {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME, Locale.getDefault());
        sdf.setTimeZone(TimeZone.getDefault());
        return sdf.format(new Date(millis));
    }

    public static String toDate(long millis) {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE, Locale.getDefault());
        sdf.setTimeZone(TimeZone.getDefault());
        return sdf.format(new Date(millis));
    }

    public static String nowDateTime() {
        return toDateTime(System.currentTimeMillis());
    }

    public static String todayDate() {
        return toDate(System.currentTimeMillis());
    }
}
