package com.google.android.gms.internal.auth;

import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t {
    public static final Uri a = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Pattern b;
    public static final Pattern c;
    public static final AtomicBoolean d;
    public static HashMap e;
    public static final HashMap f;
    public static final HashMap g;
    public static final HashMap h;
    public static final HashMap i;
    public static Object j;
    public static final String[] k;

    static {
        Uri.parse("content://com.google.android.gsf.gservices/prefix");
        b = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
        c = Pattern.compile("^(0|false|f|off|no|n)$", 2);
        d = new AtomicBoolean();
        f = new HashMap(16, 1.0f);
        g = new HashMap(16, 1.0f);
        h = new HashMap(16, 1.0f);
        i = new HashMap(16, 1.0f);
        k = new String[0];
    }

    public static void a(Object obj, String str, String str2) {
        synchronized (t.class) {
            try {
                if (obj == j) {
                    e.put(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
