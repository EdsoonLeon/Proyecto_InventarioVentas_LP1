package util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Parse {
	public static String nullToEmpty(String value) { return value == null ? "" : value; }
	
	public static String emptyToNull(String value) { return value.isEmpty() ? null : value; }
	
	public static Integer parseIntOrNull(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static Double parseDoubleOrNull(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        try {
            return Double.valueOf(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static Date parseDateOrNull(String value, String pattern) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        try {
            return new SimpleDateFormat(pattern).parse(value);
        } catch (ParseException e) {
            return null;
        }
    }

    public static Boolean parseBooleanOrNull(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        return Boolean.parseBoolean(value);
    }
}
