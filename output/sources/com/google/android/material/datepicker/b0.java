package com.google.android.material.datepicker;

import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.aliexpress.module.feedback.service.R;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference<x> f45208a = new AtomicReference<>();

    public static long a(long j12) {
        Calendar calendarH = h(null);
        calendarH.setTimeInMillis(j12);
        return c(calendarH).getTimeInMillis();
    }

    public static int b(int i12, int i13, @NonNull String str, @NonNull String str2) {
        while (i13 >= 0 && i13 < str.length() && str2.indexOf(str.charAt(i13)) == -1) {
            if (str.charAt(i13) == '\'') {
                do {
                    i13 += i12;
                    if (i13 < 0 || i13 >= str.length()) {
                        break;
                    }
                } while (str.charAt(i13) != '\'');
            }
            i13 += i12;
        }
        return i13;
    }

    public static Calendar c(Calendar calendar) {
        Calendar calendarH = h(calendar);
        Calendar calendarH2 = h(null);
        calendarH2.set(calendarH.get(1), calendarH.get(2), calendarH.get(5));
        return calendarH2;
    }

    public static DateFormat d(int i12, Locale locale) {
        DateFormat dateInstance = DateFormat.getDateInstance(i12, locale);
        dateInstance.setTimeZone(TimeZone.getTimeZone("UTC"));
        return dateInstance;
    }

    public static SimpleDateFormat e() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((SimpleDateFormat) DateFormat.getDateInstance(3, Locale.getDefault())).toLocalizedPattern().replaceAll("\\s+", ""), Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    public static String f(Resources resources, SimpleDateFormat simpleDateFormat) {
        String localizedPattern = simpleDateFormat.toLocalizedPattern();
        return localizedPattern.replaceAll("d", resources.getString(R.string.mtrl_picker_text_input_day_abbr)).replaceAll("M", resources.getString(R.string.mtrl_picker_text_input_month_abbr)).replaceAll("y", resources.getString(R.string.mtrl_picker_text_input_year_abbr));
    }

    public static Calendar g() {
        f45208a.get();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
        return calendar;
    }

    public static Calendar h(@Nullable Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }
}
