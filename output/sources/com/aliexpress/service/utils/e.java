package com.aliexpress.service.utils;

import com.taobao.tlog.adapter.AdapterForTLog;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    public static String a(Object obj) {
        Date dateD = d(obj);
        DateFormat dateInstance = DateFormat.getDateInstance(2);
        dateInstance.setTimeZone(TimeZone.getDefault());
        return dateInstance.format(dateD);
    }

    public static String b(long j12) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j12));
        } catch (Error unused) {
            return "";
        }
    }

    public static void c(String str, Exception exc) {
        try {
            AdapterForTLog.loge("mtopsdk.CheckActivity", str, exc);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static Date d(Object obj) {
        if ((obj instanceof Date) || (obj instanceof Long)) {
            return obj instanceof Long ? new Date(((Long) obj).longValue()) : (Date) obj;
        }
        throw new IllegalArgumentException();
    }
}
