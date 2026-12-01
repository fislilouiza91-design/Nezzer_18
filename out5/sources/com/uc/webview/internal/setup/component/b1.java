package com.uc.webview.internal.setup.component;

import android.os.Handler;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.UCBuildFlags;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b1 {
    public static final HashMap f = new HashMap();
    public final String a;
    public z0 b;
    public int c = 0;
    public a1 d;
    public int e;

    public b1(String str) {
        this.a = str;
    }

    public static b1 a(String str) {
        b1 b1Var;
        HashMap map = f;
        synchronized (map) {
            try {
                b1Var = (b1) map.get(str);
                if (b1Var == null) {
                    b1Var = new b1(str);
                    map.put(str, b1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b1Var;
    }

    public final void a(String str, c1 c1Var) {
        synchronized (b1.class) {
            try {
                if (this.b == null) {
                    this.b = new z0(this);
                }
                this.b.a(c1Var);
                if (this.b.a.size() == 1) {
                    a(str, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(String str, boolean z) {
        synchronized (this) {
            try {
                if (this.c != 0) {
                    return;
                }
                this.c = 1;
                if (this.d == null) {
                    this.d = new a1(this, str + ".CheckUpgrade");
                }
                this.e++;
                a1 a1Var = this.d;
                int i = i1.d[0] * 1000;
                Handler handler = k1.a;
                handler.removeCallbacks(a1Var);
                long j = i;
                k2.a(j);
                handler.postDelayed(a1Var, j);
                a(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(boolean z) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.a)) {
            map.put("target_product", this.a);
        }
        map.put("browser_arch", EnvInfo.is64Bit() ? "armv8" : "armv7-a");
        map.put("u4_ver", UCBuildFlags.UC_CORE_VERSION);
        map.put("u4_seq", UCBuildFlags.BUILD_TIMESTAMP);
        t tVarA = i1.a(map, this.b, z, this.e);
        z0 z0Var = this.b;
        synchronized (z0Var) {
            try {
                Iterator it = z0Var.a.iterator();
                while (it.hasNext()) {
                    ((c1) it.next()).a(tVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
