package com.google.gson.internal;

import androidx.appcompat.view.menu.c;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PreJava9DateFormatProvider {
    private static String getDateFormatPattern(int i12) {
        if (i12 == 0) {
            return "EEEE, MMMM d, y";
        }
        if (i12 == 1) {
            return "MMMM d, y";
        }
        if (i12 == 2) {
            return "MMM d, y";
        }
        if (i12 == 3) {
            return "M/d/yy";
        }
        throw new IllegalArgumentException(c.a(i12, "Unknown DateFormat style: "));
    }

    private static String getDatePartOfDateTimePattern(int i12) {
        if (i12 == 0) {
            return "EEEE, MMMM d, yyyy";
        }
        if (i12 == 1) {
            return "MMMM d, yyyy";
        }
        if (i12 == 2) {
            return "MMM d, yyyy";
        }
        if (i12 == 3) {
            return "M/d/yy";
        }
        throw new IllegalArgumentException(c.a(i12, "Unknown DateFormat style: "));
    }

    private static String getTimePartOfDateTimePattern(int i12) {
        if (i12 == 0 || i12 == 1) {
            return "h:mm:ss a z";
        }
        if (i12 == 2) {
            return "h:mm:ss a";
        }
        if (i12 == 3) {
            return "h:mm a";
        }
        throw new IllegalArgumentException(c.a(i12, "Unknown DateFormat style: "));
    }

    public static DateFormat getUSDateFormat(int i12) {
        return new SimpleDateFormat(getDateFormatPattern(i12), Locale.US);
    }

    public static DateFormat getUSDateTimeFormat(int i12, int i13) {
        return new SimpleDateFormat(getDatePartOfDateTimePattern(i12) + " " + getTimePartOfDateTimePattern(i13), Locale.US);
    }
}
