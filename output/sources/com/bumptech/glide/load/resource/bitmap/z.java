package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f41776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @ChecksSdkIntAtLeast(api = 28)
    public static final boolean f41777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final File f41778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile z f41779h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public int f41781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public boolean f41782c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f41783d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f41780a = 20000;

    static {
        int i12 = Build.VERSION.SDK_INT;
        f41776e = i12 < 29;
        f41777f = i12 >= 28;
        f41778g = new File("/proc/self/fd");
    }

    @VisibleForTesting
    public z() {
    }

    public static z a() {
        if (f41779h == null) {
            synchronized (z.class) {
                try {
                    if (f41779h == null) {
                        f41779h = new z();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f41779h;
    }

    public final int b() {
        if (Build.VERSION.SDK_INT == 28) {
            Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
            while (it.hasNext()) {
                if (Build.MODEL.startsWith((String) it.next())) {
                    return 500;
                }
            }
        }
        return this.f41780a;
    }

    public final boolean c(int i12, int i13, boolean z12, boolean z13) {
        boolean z14;
        if (z12 && f41777f && ((!f41776e || this.f41783d.get()) && !z13 && i12 >= 0 && i13 >= 0)) {
            synchronized (this) {
                try {
                    int i14 = this.f41781b + 1;
                    this.f41781b = i14;
                    if (i14 >= 50) {
                        this.f41781b = 0;
                        this.f41782c = ((long) f41778g.list().length) < ((long) b());
                    }
                    z14 = this.f41782c;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z14) {
                return true;
            }
        }
        return false;
    }
}
