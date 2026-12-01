package com.uc.webview.base.klog;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static final int h = Process.myPid();
    public static final String[] i = {"d", "i", "w", "e"};
    public final int a;
    public final int b;
    public final long c;
    public final int d;
    public final String e;
    public final String f;
    public final Throwable g;

    public d(long j, int i2, int i3, int i4, String str, String str2, Throwable th) {
        this.a = i2;
        this.b = i3;
        this.c = j;
        this.d = i4;
        this.e = TextUtils.isEmpty(str) ? "u4klog" : android.taobao.windvane.embed.a.c("u4klog.", str);
        this.f = str2;
        this.g = th;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0030  */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(this.c));
        sb.append(" ");
        sb.append(this.a);
        sb.append(" ");
        sb.append(this.b);
        sb.append(" ");
        int i2 = this.d;
        if (i2 >= 0) {
            String[] strArr = i;
            if (i2 > strArr.length) {
                str = i[0];
            } else {
                str = strArr[i2];
            }
        } else {
            str = i[0];
        }
        sb.append(str);
        sb.append(" ");
        sb.append(this.e);
        sb.append(" ");
        sb.append(this.f);
        if (this.g != null) {
            sb.append("\n");
            sb.append(Log.getStackTraceString(this.g));
        }
        return sb.toString();
    }
}
