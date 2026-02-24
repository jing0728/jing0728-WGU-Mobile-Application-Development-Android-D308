package com.example.vacationscheduler.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DateUtils {
    private static final String DATE_FORMAT = "MM/dd/yyyy";
    private static final SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT, Locale.US);

    static {
        sdf.setLenient(false);
    }

    public static boolean isValidDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            return false;
        }
        try {
            sdf.parse(date.trim());
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public static boolean isEndDateAfterStartDate(String startDate, String endDate) {
        if (!isValidDate(startDate) || !isValidDate(endDate)) {
            return false;
        }
        try {
            Date start = sdf.parse(startDate.trim());
            Date end = sdf.parse(endDate.trim());
            return end.after(start) || end.equals(start);
        } catch (ParseException e) {
            return false;
        }
    }

    public static boolean isDateInRange(String date, String startDate, String endDate) {
        if (!isValidDate(date) || !isValidDate(startDate) || !isValidDate(endDate)) {
            return false;
        }
        try {
            Date targetDate = sdf.parse(date.trim());
            Date start = sdf.parse(startDate.trim());
            Date end = sdf.parse(endDate.trim());
            return (targetDate.equals(start) || targetDate.after(start)) &&
                    (targetDate.equals(end) || targetDate.before(end));
        } catch (ParseException e) {
            return false;
        }
    }

    public static String formatDate(String date) {
        if (!isValidDate(date)) {
            return date;
        }
        try {
            Date parsedDate = sdf.parse(date.trim());
            return sdf.format(parsedDate);
        } catch (ParseException e) {
            return date;
        }
    }
}