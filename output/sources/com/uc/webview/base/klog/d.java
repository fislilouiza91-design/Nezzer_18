package com.uc.webview.base.klog;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f49202h = Process.myPid();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f49203i = {"d", "i", "w", "e"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f49205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f49206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f49209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Throwable f49210g;

    public d(long j12, int i12, int i13, int i14, String str, String str2, Throwable th2) {
        this.f49204a = i12;
        this.f49205b = i13;
        this.f49206c = j12;
        this.f49207d = i14;
        this.f49208e = TextUtils.isEmpty(str) ? "u4klog" : android.taobao.windvane.embed.a.c("u4klog.", str);
        this.f49209f = str2;
        this.f49210g = th2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0030  */
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.valueOf(this.f49206c));
        sb2.append(" ");
        sb2.append(this.f49204a);
        sb2.append(" ");
        sb2.append(this.f49205b);
        sb2.append(" ");
        int i12 = this.f49207d;
        if (i12 >= 0) {
            String[] strArr = f49203i;
            if (i12 > strArr.length) {
                str = f49203i[0];
            } else {
                str = strArr[i12];
            }
        } else {
            str = f49203i[0];
        }
        sb2.append(str);
        sb2.append(" ");
        sb2.append(this.f49208e);
        sb2.append(" ");
        sb2.append(this.f49209f);
        if (this.f49210g != null) {
            sb2.append("\n");
            sb2.append(Log.getStackTraceString(this.f49210g));
        }
        return sb2.toString();
    }
}
