package org.iit.weather.util;

public class DateUtil {

    public static String extractYearMonth(String date) {
        // Format: 1/1/2010
        // Format: MM/DD/YYYY
        String[] parts = date.split("/");

        String month = String.format("%02d", Integer.parseInt(parts[0]));
        String year = parts[2];

        return year + "-" + month;
    }
}