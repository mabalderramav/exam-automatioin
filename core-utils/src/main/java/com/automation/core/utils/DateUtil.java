package com.automation.core.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class DateUtil {
    private static final Logger LOGGER = LogManager.getLogger(DateUtil.class.getSimpleName());

    public DateUtil() {
    }

    public static Date fromStringToDate(final String dateString, final String dateFormat, final Locale locale) {
        Date date = new Date();
        try {
            date = new SimpleDateFormat(dateFormat, locale).parse(dateString);
        } catch (ParseException e) {
            LOGGER.warn("From string to date couldn't be convert.", e);
        }

        return date;
    }

    public static String fromDateToString(final Date date, final String dateFormat) {
        return new SimpleDateFormat(dateFormat).format(date.getTime());
    }

    public static String fromDateToString(final Date date, final String dateFormat, final long minusDays) {
        var dateString = new SimpleDateFormat(dateFormat).format(date.getTime());
        var formatter = DateTimeFormatter.ofPattern(dateFormat, Locale.ENGLISH);
        var localDate = LocalDate.parse(dateString, formatter).minusDays(minusDays);
        var newDate = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        return new SimpleDateFormat(dateFormat).format(newDate.getTime());
    }

    public static String localDate(final String dateFormat) {
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat);
        return date.format(formatter);
    }

    public static String addDaysToDate(String patterDateFormat, int daysToAdd) {
        return addDaysToDate(new Date(), patterDateFormat, daysToAdd);
    }

    public static String addDaysToDate(final Date date, final String patterDateFormat, final int daysToAdd) {
        SimpleDateFormat sdf = new SimpleDateFormat(patterDateFormat);
        Calendar c = Calendar.getInstance();
        c.setTime(date); // Using today's date
        c.add(Calendar.DATE, daysToAdd); // Adding days
        return sdf.format(c.getTime());
    }

    public static String getDateTimeWithoutSeconds(final String dateTime) {
        final String regexWithoutSeconds = "\\d+[-]\\d+[-]\\d+[T]\\d+[:]\\d+";
        return RegexUtil.getMatchValue(regexWithoutSeconds, dateTime);
    }

    public static String getDateTimeOnText(final String text) {
        final String regexDateTime = "\\d+[-]\\d+[-]\\d+[T]\\d+[:]\\d+[:]\\d+[Z]";
        return RegexUtil.getMatchValue(regexDateTime, text);
    }

    public static List<String> getDateTimeListFromText(final String text) {
        final String regexDateTime = "\\d+[-]\\d+[-]\\d+[T]\\d+[:]\\d+[:]\\d+[Z]";
        return RegexUtil.getMatchValues(regexDateTime, text);
    }
}
