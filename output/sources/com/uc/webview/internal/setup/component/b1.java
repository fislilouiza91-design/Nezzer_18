package com.uc.webview.internal.setup.component;

import android.os.Handler;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.UCBuildFlags;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f49457f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z0 f49459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49460c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a1 f49461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f49462e;

    public b1(String str) {
        this.f49458a = str;
    }

    public static b1 a(String str) {
        b1 b1Var;
        HashMap map = f49457f;
        synchronized (map) {
            try {
                b1Var = (b1) map.get(str);
                if (b1Var == null) {
                    b1Var = new b1(str);
                    map.put(str, b1Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return b1Var;
    }

    public final void a(String str, c1 c1Var) {
        synchronized (b1.class) {
            try {
                if (this.f49459b == null) {
                    this.f49459b = new z0(this);
                }
                this.f49459b.a(c1Var);
                if (this.f49459b.f49639a.size() == 1) {
                    a(str, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a(String str, boolean z12) {
        synchronized (this) {
            try {
                if (this.f49460c != 0) {
                    return;
                }
                this.f49460c = 1;
                if (this.f49461d == null) {
                    this.f49461d = new a1(this, str + ".CheckUpgrade");
                }
                this.f49462e++;
                a1 a1Var = this.f49461d;
                int i12 = i1.f49525d[0] * 1000;
                Handler handler = k1.f49546a;
                handler.removeCallbacks(a1Var);
                long j12 = i12;
                k2.a(j12);
                handler.postDelayed(a1Var, j12);
                a(z12);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a(boolean z12) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.f49458a)) {
            map.put("target_product", this.f49458a);
        }
        map.put("browser_arch", EnvInfo.is64Bit() ? "armv8" : "armv7-a");
        map.put("u4_ver", UCBuildFlags.UC_CORE_VERSION);
        map.put("u4_seq", UCBuildFlags.BUILD_TIMESTAMP);
        t tVarA = i1.a(map, this.f49459b, z12, this.f49462e);
        z0 z0Var = this.f49459b;
        synchronized (z0Var) {
            try {
                Iterator it = z0Var.f49639a.iterator();
                while (it.hasNext()) {
                    ((c1) it.next()).a(tVarA);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
