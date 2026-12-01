package com.huawei.hms.base.log;

import android.os.Process;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f46895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f46896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f46897d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f46900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f46901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f46902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f46903j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f46894a = new StringBuilder();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f46898e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f46899f = 0;

    public c(int i12, String str, int i13, String str2) {
        this.f46896c = "HMS";
        this.f46903j = i12;
        this.f46895b = str;
        this.f46897d = i13;
        if (str2 != null) {
            this.f46896c = str2;
        }
        b();
    }

    public static String a(int i12) {
        if (i12 == 3) {
            return "D";
        }
        if (i12 == 4) {
            return "I";
        }
        if (i12 != 5) {
            return i12 != 6 ? String.valueOf(i12) : "E";
        }
        return "W";
    }

    public final c b() {
        this.f46898e = System.currentTimeMillis();
        Thread threadCurrentThread = Thread.currentThread();
        this.f46899f = threadCurrentThread.getId();
        this.f46901h = Process.myPid();
        StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
        int length = stackTrace.length;
        int i12 = this.f46903j;
        if (length > i12) {
            StackTraceElement stackTraceElement = stackTrace[i12];
            this.f46900g = stackTraceElement.getFileName();
            this.f46902i = stackTraceElement.getLineNumber();
        }
        return this;
    }

    public String c() {
        StringBuilder sb2 = new StringBuilder();
        b(sb2);
        return sb2.toString();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        b(sb2);
        a(sb2);
        return sb2.toString();
    }

    public <T> c a(T t7) {
        this.f46894a.append(t7);
        return this;
    }

    public c a(Throwable th2) {
        a('\n').a(Log.getStackTraceString(th2));
        return this;
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder();
        a(sb2);
        return sb2.toString();
    }

    public final StringBuilder a(StringBuilder sb2) {
        sb2.append(' ');
        sb2.append(this.f46894a.toString());
        return sb2;
    }

    public final StringBuilder b(StringBuilder sb2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        sb2.append('[');
        sb2.append(simpleDateFormat.format(Long.valueOf(this.f46898e)));
        String strA = a(this.f46897d);
        sb2.append(' ');
        sb2.append(strA);
        sb2.append('/');
        sb2.append(this.f46896c);
        sb2.append('/');
        sb2.append(this.f46895b);
        sb2.append(' ');
        sb2.append(this.f46901h);
        sb2.append(':');
        sb2.append(this.f46899f);
        sb2.append(' ');
        sb2.append(this.f46900g);
        sb2.append(':');
        sb2.append(this.f46902i);
        sb2.append(']');
        return sb2;
    }
}
