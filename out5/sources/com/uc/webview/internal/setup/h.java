package com.uc.webview.internal.setup;

import android.text.TextUtils;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h {
    public final e1 a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicInteger c = new AtomicInteger(0);
    public boolean d;
    public boolean e;
    public boolean f;
    public f g;
    public g h;

    public h(e1 e1Var) {
        this.a = e1Var;
    }

    public final boolean a() {
        d();
        boolean z = false;
        if (!this.d || !this.e) {
            return false;
        }
        synchronized (this.c) {
            try {
                f fVar = this.g;
                if (fVar != null && fVar.b > 3) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean b() {
        String str;
        if (!this.d) {
            return false;
        }
        String str2 = null;
        try {
            Object[] objArr = {"nativeCrashLibName"};
            com.uc.webview.base.f.a();
            Method methodA = com.uc.webview.base.t.a(com.uc.webview.base.f.b, "getLastExitExtraInfo", String.class);
            str = (String) (methodA != null ? methodA.invoke(com.uc.webview.base.f.c, objArr) : null);
            try {
                Log.d("CrashSdkHelper", "getLastExitExtraInfo result:" + str);
            } catch (Throwable th) {
                th = th;
                str2 = str;
                Log.w("CrashSdkHelper", "getLastExitExtraInfo failed", th);
                str = str2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return !TextUtils.isEmpty(str) && str.contains("webviewuc");
    }

    public final boolean c() {
        int iIntValue;
        if (!this.d) {
            return false;
        }
        try {
            com.uc.webview.base.f.a();
            Method methodA = com.uc.webview.base.t.a(com.uc.webview.base.f.b, "getLastExitTypeEx", (Class[]) null);
            iIntValue = ((Integer) (methodA != null ? methodA.invoke(com.uc.webview.base.f.c, null) : null)).intValue();
            try {
                Log.d("CrashSdkHelper", "getLastExitTypeEx result:" + iIntValue);
            } catch (Throwable th) {
                th = th;
                Log.w("CrashSdkHelper", "getLastExitTypeEx failed", th);
            }
        } catch (Throwable th2) {
            th = th2;
            iIntValue = 0;
        }
        return 13 == iIntValue || 14 == iIntValue;
    }

    public final void d() {
        if (this.b.get()) {
            return;
        }
        synchronized (this.b) {
            try {
                if (this.b.get()) {
                    return;
                }
                this.d = GlobalSettings.getBoolValue(100);
                boolean zC = c();
                boolean zB = zC ? b() : false;
                this.f = zB;
                this.e = zC || zB;
                String str = "enabled: " + this.d + ", nativeCrash: " + this.e + ", coreLibCrash: " + this.f;
                Log.d("NCD", str);
                com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("ucbsNCDFeat", str));
                e();
                this.b.set(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        if (GlobalSettings.getBoolValue(98)) {
            e eVar = new e(this);
            try {
                Class[] clsArr = {String.class, Integer.TYPE, Callable.class};
                Object[] objArr = {"u4sdk-init-logs", 1048593, eVar};
                com.uc.webview.base.f.a();
                Method methodA = com.uc.webview.base.t.a(com.uc.webview.base.f.b, "registerInfoCallback", clsArr);
                if (methodA != null) {
                    methodA.invoke(com.uc.webview.base.f.c, objArr);
                }
                Log.d("CrashSdkHelper", "registerInfoCallback category:u4sdk-init-logs, logType:1048593");
            } catch (Throwable th) {
                Log.w("CrashSdkHelper", "registerInfoCallback failed", th);
            }
        }
    }

    public final void f() {
        d();
        if (this.d) {
            synchronized (this.c) {
                try {
                    f fVar = this.g;
                    if (fVar != null) {
                        Log.d("NCD", "CFlag: clear");
                        for (int i = 1; i <= 3; i++) {
                            String str = fVar.a;
                            com.uc.webview.base.io.h.b(new File(fVar.c, str + "_" + String.valueOf(i)), "NCD-c");
                        }
                    }
                    this.g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized void a(String str) {
        try {
            d();
            Log.d("NCD", "PFlag: process crashed on " + str);
            if (this.d && !TextUtils.isEmpty(str) && str.contains("webviewuc")) {
                if (this.h == null) {
                    this.h = new g();
                }
                g gVar = this.h;
                gVar.a.incrementAndGet();
                com.uc.webview.base.g gVar2 = gVar.b;
                gVar2.getClass();
                gVar.c = System.currentTimeMillis() - gVar2.a;
                String str2 = "count:" + gVar.a.get() + ", " + gVar.c;
                Log.d("NCD", "PFlag: crashed " + str2);
                com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("ucbsNCDProc", str2));
                g gVar3 = this.h;
                if (gVar3.a.get() < 4 || gVar3.c > 60000) {
                    if (this.h.c > 60000) {
                    }
                }
                Log.w("NCD", "PFlag: maybe damaged");
                com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("ucbsProcNativeMaybeDamaged", "crashedCnt:" + this.h.a.get() + ", crashedInterval:" + this.h.c));
                s0 s0VarB = this.a.b();
                if (s0VarB != null) {
                    HashMap map = com.uc.webview.internal.setup.verify.l.a;
                    Log.d("Verifier", "forceVerify");
                    com.uc.webview.internal.setup.verify.l.a(s0VarB);
                    GlobalSettings.set(188, 2);
                }
                Log.d("NCD", "PFlag: reset");
                this.h = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
