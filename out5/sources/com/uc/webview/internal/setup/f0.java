package com.uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.uc.webview.base.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 extends d0 {
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;

    public f0(Context context) {
        boolean z;
        com.uc.webview.base.io.d dVar;
        String strTrim;
        g0 g0Var = new g0(context);
        AtomicInteger atomicInteger = g0.c;
        synchronized (atomicInteger) {
            z = false;
            try {
                if (g0Var.a.exists()) {
                    dVar = new com.uc.webview.base.io.d(g0Var.a, 10240L, new com.uc.webview.base.io.a());
                    try {
                        if (dVar.c()) {
                            String strD = dVar.d();
                            strTrim = TextUtils.isEmpty(strD) ? null : strD.trim();
                            if (TextUtils.isEmpty(strTrim)) {
                                g0Var.b = 16;
                            } else {
                                g0Var.b = 1;
                                atomicInteger.set(strTrim.hashCode());
                            }
                            Log.i("LRCI", "load:" + strTrim);
                            dVar.a();
                        } else {
                            g0Var.b = 15;
                            dVar.a();
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            Log.w("LRCI", "load failed:", th);
                            if (dVar != null) {
                                dVar.a();
                            }
                            g0Var.b = 17;
                        } catch (Throwable th2) {
                            if (dVar != null) {
                                dVar.a();
                            }
                            throw th2;
                        }
                    }
                } else {
                    g0Var.b = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                dVar = null;
            }
            strTrim = null;
        }
        String[] strArrSplit = TextUtils.isEmpty(strTrim) ? null : strTrim.split("`");
        int i = 2;
        if (strArrSplit != null && strArrSplit.length >= 14) {
            this.a = strArrSplit;
            try {
                if ("2".equals(a(0))) {
                    String strA = a(1);
                    this.d = !TextUtils.isEmpty(strA) ? Integer.valueOf(strA).intValue() : 0;
                    String strA2 = a(2);
                    int iIntValue = !TextUtils.isEmpty(strA2) ? Integer.valueOf(strA2).intValue() : 0;
                    this.e = iIntValue;
                    String strA3 = a(3);
                    this.f = !TextUtils.isEmpty(strA3) ? Boolean.valueOf(strA3).booleanValue() : false;
                    String strA4 = a(4);
                    this.g = strA4;
                    a(5);
                    a(6);
                    String strA5 = a(7);
                    this.h = strA5;
                    this.i = a(8);
                    String strA6 = a(9);
                    this.j = strA6;
                    String strA7 = a(10);
                    this.k = strA7;
                    String strA8 = a(11);
                    this.l = strA8;
                    this.m = a(12);
                    this.n = a(13);
                    if (!TextUtils.isEmpty(strA4) && !TextUtils.isEmpty(strA5) && !TextUtils.isEmpty(strA6) && !TextUtils.isEmpty(strA7) && (!TextUtils.isEmpty(strA8) || iIntValue > 0)) {
                        z = true;
                    }
                }
            } catch (Throwable th4) {
                Log.d("LRCI", "getSMI falied", th4);
            }
            this.b = z;
            this.c = z ? 1 : 19;
            return;
        }
        if (strArrSplit == null || strArrSplit.length != 12) {
            this.a = null;
            this.b = false;
            this.c = TextUtils.isEmpty(strTrim) ? g0Var.b : 18;
            return;
        }
        this.a = strArrSplit;
        try {
            String strA9 = a(0);
            this.d = !TextUtils.isEmpty(strA9) ? Integer.valueOf(strA9).intValue() : 0;
            String strA10 = a(1);
            this.f = !TextUtils.isEmpty(strA10) ? Boolean.valueOf(strA10).booleanValue() : false;
            String strA11 = a(2);
            this.g = strA11;
            String strA12 = a(3);
            this.h = strA12;
            String strA13 = a(4);
            this.j = strA13;
            String strA14 = a(5);
            this.k = strA14;
            String strA15 = a(6);
            this.l = strA15;
            this.m = a(7);
            this.n = a(8);
            String strA16 = a(11);
            if (TextUtils.isEmpty(strA16) || !Boolean.valueOf(strA16).booleanValue()) {
                i = 1;
            }
            this.e = i;
            this.i = a(10);
            a(9);
            if (!TextUtils.isEmpty(strA11) && !TextUtils.isEmpty(strA12) && !TextUtils.isEmpty(strA13) && !TextUtils.isEmpty(strA14) && (!TextUtils.isEmpty(strA15) || i > 0)) {
                z = true;
            }
        } catch (Throwable th5) {
            Log.d("LRCI", "getOSMI falied", th5);
        }
        this.b = z;
        this.c = z ? 1 : 19;
    }
}
