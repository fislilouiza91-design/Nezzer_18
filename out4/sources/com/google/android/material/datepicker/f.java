package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    public static String a(long j) {
        Calendar calendarG = b0.g();
        Calendar calendarH = b0.h(null);
        calendarH.setTimeInMillis(j);
        return calendarG.get(1) == calendarH.get(1) ? b(j, Locale.getDefault()) : c(j, Locale.getDefault());
    }

    public static String b(long j, Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            AtomicReference<x> atomicReference = b0.a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMd", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            return instanceForSkeleton.format(new Date(j));
        }
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) b0.d(2, locale);
        String pattern = simpleDateFormat.toPattern();
        int iB = b0.b(1, 0, pattern, "yY");
        if (iB < pattern.length()) {
            int iB2 = b0.b(1, iB, pattern, "EMd");
            pattern = pattern.replace(pattern.substring(b0.b(-1, iB, pattern, iB2 < pattern.length() ? "EMd," : "EMd") + 1, iB2), " ").trim();
        }
        simpleDateFormat.applyPattern(pattern);
        return simpleDateFormat.format(new Date(j));
    }

    public static String c(long j, Locale locale) {
        if (Build.VERSION.SDK_INT < 24) {
            return b0.d(2, locale).format(new Date(j));
        }
        AtomicReference<x> atomicReference = b0.a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMd", locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        return instanceForSkeleton.format(new Date(j));
    }
}
