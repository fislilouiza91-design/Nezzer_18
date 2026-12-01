package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.taobao.android.trade.event.EventConstants;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z {
    public static final boolean e;

    @ChecksSdkIntAtLeast(api = 28)
    public static final boolean f;
    public static final File g;
    public static volatile z h;

    @GuardedBy("this")
    public int b;

    @GuardedBy("this")
    public boolean c = true;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final int a = EventConstants.EVENT_ID_BASE_DETAIL;

    static {
        int i = Build.VERSION.SDK_INT;
        e = i < 29;
        f = i >= 28;
        g = new File("/proc/self/fd");
    }

    @VisibleForTesting
    public z() {
    }

    public static z a() {
        if (h == null) {
            synchronized (z.class) {
                try {
                    if (h == null) {
                        h = new z();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return h;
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
        return this.a;
    }

    public final boolean c(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        if (z && f && ((!e || this.d.get()) && !z2 && i >= 0 && i2 >= 0)) {
            synchronized (this) {
                try {
                    int i3 = this.b + 1;
                    this.b = i3;
                    if (i3 >= 50) {
                        this.b = 0;
                        this.c = ((long) g.list().length) < ((long) b());
                    }
                    z3 = this.c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z3) {
                return true;
            }
        }
        return false;
    }
}
