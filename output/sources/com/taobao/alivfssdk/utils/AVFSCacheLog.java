package com.taobao.alivfssdk.utils;

import a50.a;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import androidx.core.util.c;
import java.text.SimpleDateFormat;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSCacheLog {
    private static SimpleDateFormat sDateFormat;

    public static String bytesIntoHumanReadable(long j12) {
        if (j12 >= 0 && j12 < PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            return j12 + " B";
        }
        if (j12 >= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID && j12 < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return a.d(new StringBuilder(), j12 / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID, " KB");
        }
        if (j12 >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED && j12 < 1073741824) {
            return a.d(new StringBuilder(), j12 / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, " MB");
        }
        if (j12 >= 1073741824 && j12 < 1099511627776L) {
            return a.d(new StringBuilder(), j12 / 1073741824, " GB");
        }
        if (j12 >= 1099511627776L) {
            return a.d(new StringBuilder(), j12 / 1099511627776L, " TB");
        }
        return j12 + " Bytes";
    }

    private static String concat(Object[] objArr) {
        String strA = "";
        for (Object obj : objArr) {
            strA = c.a(b.a(strA), " ", obj);
        }
        return strA;
    }

    public static int d(String str, Throwable th2, Object... objArr) {
        return 0;
    }

    public static String dateString(long j12) {
        return "";
    }

    public static int e(String str, Throwable th2, Object... objArr) {
        return Log.e(str, concat(objArr), th2);
    }

    public static String getStackTraceString(Throwable th2) {
        return "";
    }

    public static int i(String str, Object... objArr) {
        return Log.i(str, concat(objArr));
    }

    public static boolean isLoggable(String str, int i12) {
        return Log.isLoggable(str, i12);
    }

    public static int println(int i12, String str, Object... objArr) {
        return 0;
    }

    public static int v(String str, Throwable th2, Object... objArr) {
        return 0;
    }

    public static int w(String str, Object... objArr) {
        return Log.w(str, concat(objArr));
    }

    public static int wtf(String str, Throwable th2) {
        return Log.wtf(str, th2);
    }

    public static int d(String str, Object... objArr) {
        return 0;
    }

    public static int i(String str, Throwable th2, Object... objArr) {
        return Log.i(str, concat(objArr), th2);
    }

    public static int v(String str, Object... objArr) {
        return 0;
    }

    public static int w(String str, Throwable th2, Object... objArr) {
        return Log.w(str, concat(objArr), th2);
    }

    public static int wtf(String str, Throwable th2, Object... objArr) {
        return Log.wtf(str, concat(objArr), th2);
    }

    public static int e(String str, Object... objArr) {
        return Log.e(str, concat(objArr));
    }

    public static int w(String str, Throwable th2) {
        return Log.w(str, th2);
    }

    public static int wtf(String str, Object... objArr) {
        return Log.wtf(str, concat(objArr));
    }
}
