package com.uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.utils.FileUtil;
import com.uc.webview.base.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f0 extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f49659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f49662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f49663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f49664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f49665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f49666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f49667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f49668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f49669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f49670m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f49671n;

    public f0(Context context) {
        boolean z12;
        com.uc.webview.base.io.d dVar;
        String strTrim;
        g0 g0Var = new g0(context);
        AtomicInteger atomicInteger = g0.f49677c;
        synchronized (atomicInteger) {
            z12 = false;
            try {
                if (g0Var.f49678a.exists()) {
                    dVar = new com.uc.webview.base.io.d(g0Var.f49678a, FileUtil.LOCAL_REPORT_FILE_MAX_SIZE, new com.uc.webview.base.io.a());
                    try {
                        if (dVar.c()) {
                            String strD = dVar.d();
                            strTrim = TextUtils.isEmpty(strD) ? null : strD.trim();
                            if (TextUtils.isEmpty(strTrim)) {
                                g0Var.f49679b = 16;
                            } else {
                                g0Var.f49679b = 1;
                                atomicInteger.set(strTrim.hashCode());
                            }
                            Log.i("LRCI", "load:" + strTrim);
                            dVar.a();
                        } else {
                            g0Var.f49679b = 15;
                            dVar.a();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            Log.w("LRCI", "load failed:", th);
                            if (dVar != null) {
                                dVar.a();
                            }
                            g0Var.f49679b = 17;
                        } catch (Throwable th3) {
                            if (dVar != null) {
                                dVar.a();
                            }
                            throw th3;
                        }
                    }
                } else {
                    g0Var.f49679b = 0;
                }
            } catch (Throwable th4) {
                th = th4;
                dVar = null;
            }
            strTrim = null;
        }
        String[] strArrSplit = TextUtils.isEmpty(strTrim) ? null : strTrim.split("`");
        int i12 = 2;
        if (strArrSplit != null && strArrSplit.length >= 14) {
            this.f49646a = strArrSplit;
            try {
                if ("2".equals(a(0))) {
                    String strA = a(1);
                    this.f49661d = !TextUtils.isEmpty(strA) ? Integer.valueOf(strA).intValue() : 0;
                    String strA2 = a(2);
                    int iIntValue = !TextUtils.isEmpty(strA2) ? Integer.valueOf(strA2).intValue() : 0;
                    this.f49662e = iIntValue;
                    String strA3 = a(3);
                    this.f49663f = !TextUtils.isEmpty(strA3) ? Boolean.valueOf(strA3).booleanValue() : false;
                    String strA4 = a(4);
                    this.f49664g = strA4;
                    a(5);
                    a(6);
                    String strA5 = a(7);
                    this.f49665h = strA5;
                    this.f49666i = a(8);
                    String strA6 = a(9);
                    this.f49667j = strA6;
                    String strA7 = a(10);
                    this.f49668k = strA7;
                    String strA8 = a(11);
                    this.f49669l = strA8;
                    this.f49670m = a(12);
                    this.f49671n = a(13);
                    if (!TextUtils.isEmpty(strA4) && !TextUtils.isEmpty(strA5) && !TextUtils.isEmpty(strA6) && !TextUtils.isEmpty(strA7) && (!TextUtils.isEmpty(strA8) || iIntValue > 0)) {
                        z12 = true;
                    }
                }
            } catch (Throwable th5) {
                Log.d("LRCI", "getSMI falied", th5);
            }
            this.f49659b = z12;
            this.f49660c = z12 ? 1 : 19;
            return;
        }
        if (strArrSplit == null || strArrSplit.length != 12) {
            this.f49646a = null;
            this.f49659b = false;
            this.f49660c = TextUtils.isEmpty(strTrim) ? g0Var.f49679b : 18;
            return;
        }
        this.f49646a = strArrSplit;
        try {
            String strA9 = a(0);
            this.f49661d = !TextUtils.isEmpty(strA9) ? Integer.valueOf(strA9).intValue() : 0;
            String strA10 = a(1);
            this.f49663f = !TextUtils.isEmpty(strA10) ? Boolean.valueOf(strA10).booleanValue() : false;
            String strA11 = a(2);
            this.f49664g = strA11;
            String strA12 = a(3);
            this.f49665h = strA12;
            String strA13 = a(4);
            this.f49667j = strA13;
            String strA14 = a(5);
            this.f49668k = strA14;
            String strA15 = a(6);
            this.f49669l = strA15;
            this.f49670m = a(7);
            this.f49671n = a(8);
            String strA16 = a(11);
            if (TextUtils.isEmpty(strA16) || !Boolean.valueOf(strA16).booleanValue()) {
                i12 = 1;
            }
            this.f49662e = i12;
            this.f49666i = a(10);
            a(9);
            if (!TextUtils.isEmpty(strA11) && !TextUtils.isEmpty(strA12) && !TextUtils.isEmpty(strA13) && !TextUtils.isEmpty(strA14) && (!TextUtils.isEmpty(strA15) || i12 > 0)) {
                z12 = true;
            }
        } catch (Throwable th6) {
            Log.d("LRCI", "getOSMI falied", th6);
        }
        this.f49659b = z12;
        this.f49660c = z12 ? 1 : 19;
    }
}
