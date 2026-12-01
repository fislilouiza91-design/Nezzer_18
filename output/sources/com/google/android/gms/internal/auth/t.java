package com.google.android.gms.internal.auth;

import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f43714a = Uri.parse("content://com.google.android.gsf.gservices");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f43715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f43716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f43717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HashMap f43718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f43719f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f43720g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f43721h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f43722i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Object f43723j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f43724k;

    static {
        Uri.parse("content://com.google.android.gsf.gservices/prefix");
        f43715b = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
        f43716c = Pattern.compile("^(0|false|f|off|no|n)$", 2);
        f43717d = new AtomicBoolean();
        f43719f = new HashMap(16, 1.0f);
        f43720g = new HashMap(16, 1.0f);
        f43721h = new HashMap(16, 1.0f);
        f43722i = new HashMap(16, 1.0f);
        f43724k = new String[0];
    }

    public static void a(Object obj, String str, String str2) {
        synchronized (t.class) {
            try {
                if (obj == f43723j) {
                    f43718e.put(str, str2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
