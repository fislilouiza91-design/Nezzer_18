package com.uc.webview.internal.setup;

import android.content.Context;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.internal.interfaces.IStartupController;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i1 {
    public final e1 a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public HashMap d;
    public g1 e;

    public i1(e1 e1Var) {
        this.a = e1Var;
    }

    public final void a(File file) {
        if (file == null) {
            return;
        }
        System.currentTimeMillis();
        synchronized (g1.f) {
            try {
                g1 g1Var = this.e;
                if (g1Var == null) {
                    return;
                }
                int i = g1Var.d;
                if (i == 2) {
                    return;
                }
                if (i != 1) {
                    return;
                }
                if (!file.equals(g1Var.e)) {
                    Log.e("Setup.prl", "csLib unmatched libDir, now:" + file + ", loaded:" + this.e.e);
                    ErrorCode.LOAD_NATIVE_LIB_NOT_MATCH_WITH_PRELOAD.report();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final s0 b(Context context, File file) {
        s0 s0VarB = this.a.b();
        if (s0VarB == null) {
            v0 v0Var = new v0(1, EnvInfo.h());
            v0Var.c = context.getApplicationContext();
            if (file != null) {
                if (file.isFile()) {
                    v0Var.e = file;
                } else if (file.isDirectory()) {
                    v0Var.g = file;
                }
            }
            s0VarB = new u0(v0Var, null, true).c;
        }
        StringBuilder sb = new StringBuilder("maybeRci:");
        sb.append(s0VarB != null ? s0VarB.b() : "null");
        sb.append(", target:");
        sb.append(file);
        Log.d("Setup.prl", sb.toString());
        return s0VarB;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0121 A[Catch: all -> 0x0097, TryCatch #6 {all -> 0x0097, blocks: (B:30:0x0080, B:32:0x008c, B:37:0x009d, B:38:0x00b2, B:40:0x00b4, B:75:0x0132, B:77:0x0138, B:78:0x013f, B:82:0x016c, B:83:0x0180, B:66:0x0118, B:68:0x0121, B:70:0x0124, B:71:0x012a, B:73:0x012e), top: B:102:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0124 A[Catch: all -> 0x0097, TryCatch #6 {all -> 0x0097, blocks: (B:30:0x0080, B:32:0x008c, B:37:0x009d, B:38:0x00b2, B:40:0x00b4, B:75:0x0132, B:77:0x0138, B:78:0x013f, B:82:0x016c, B:83:0x0180, B:66:0x0118, B:68:0x0121, B:70:0x0124, B:71:0x012a, B:73:0x012e), top: B:102:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x012e A[Catch: all -> 0x0097, TryCatch #6 {all -> 0x0097, blocks: (B:30:0x0080, B:32:0x008c, B:37:0x009d, B:38:0x00b2, B:40:0x00b4, B:75:0x0132, B:77:0x0138, B:78:0x013f, B:82:0x016c, B:83:0x0180, B:66:0x0118, B:68:0x0121, B:70:0x0124, B:71:0x012a, B:73:0x012e), top: B:102:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0132 A[Catch: all -> 0x0097, TryCatch #6 {all -> 0x0097, blocks: (B:30:0x0080, B:32:0x008c, B:37:0x009d, B:38:0x00b2, B:40:0x00b4, B:75:0x0132, B:77:0x0138, B:78:0x013f, B:82:0x016c, B:83:0x0180, B:66:0x0118, B:68:0x0121, B:70:0x0124, B:71:0x012a, B:73:0x012e), top: B:102:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0138 A[Catch: all -> 0x0097, TryCatch #6 {all -> 0x0097, blocks: (B:30:0x0080, B:32:0x008c, B:37:0x009d, B:38:0x00b2, B:40:0x00b4, B:75:0x0132, B:77:0x0138, B:78:0x013f, B:82:0x016c, B:83:0x0180, B:66:0x0118, B:68:0x0121, B:70:0x0124, B:71:0x012a, B:73:0x012e), top: B:102:0x0080 }] */
    public final ClassLoader a(Context context, s0 s0Var, int i, Object[] objArr) {
        int i2;
        long j;
        s0 s0VarB;
        File file;
        if (this.b.get() && s0Var != null && (s0VarB = this.a.b()) != null && (((file = s0Var.k) == null && s0VarB.k == null) || (file != null && file.equals(s0VarB.k)))) {
            Log.d("Setup.prl", "loadDex: use running");
            e1 e1Var = this.a;
            if (!e1Var.b.a(128)) {
                Log.w("Setup.ctrl", "getCoreCL maybe error because of not inited", new Throwable());
            }
            return (ClassLoader) e1Var.c.b.get();
        }
        ClassLoader classLoader = i1.class.getClassLoader();
        if (s0Var.a) {
            Log.d("Setup.prl", "loadDex: thick");
            return classLoader;
        }
        File file2 = s0Var.h;
        ClassLoader classLoaderA = null;
        if (file2 != null && file2.exists()) {
            synchronized (f1.e) {
                try {
                    int iHashCode = file2.getAbsolutePath().hashCode();
                    HashMap map = this.d;
                    f1 f1Var = map != null ? (f1) map.get(Integer.valueOf(iHashCode)) : null;
                    if (f1Var != null) {
                        Log.d("Setup.prl", "loadDex: repeat for " + f1Var.d);
                        return f1Var.d;
                    }
                    f1 f1Var2 = new f1();
                    f1Var2.b = System.currentTimeMillis();
                    try {
                        try {
                            TraceEvent traceEventScoped = TraceEvent.scoped("Setup.prl.dex");
                            try {
                                i2 = 8;
                                try {
                                    com.uc.webview.internal.setup.verify.l.a(context, s0Var.j, file2, i, false);
                                    Log.i("Setup.prl", "loadDex:" + file2.getAbsolutePath());
                                    classLoaderA = e1.a(file2, s0Var.i, s0Var.k);
                                    try {
                                        Class.forName(IStartupController.CORE_CLASS_STARTUP_CONTROLLER, true, classLoaderA);
                                    } catch (Throwable th) {
                                        Log.w("Setup.prl", "entryFailed", th);
                                    }
                                    if (traceEventScoped != null) {
                                        traceEventScoped.close();
                                    }
                                    if (classLoaderA != null) {
                                        f1Var2.d = classLoaderA;
                                        if (this.d == null) {
                                            this.d = new HashMap();
                                        }
                                        this.d.put(Integer.valueOf(iHashCode), f1Var2);
                                        Log.d("Setup.prl", "loadDex: ok for " + f1Var2.d);
                                        f1Var2.c = System.currentTimeMillis();
                                        j = f1Var2.a;
                                        if (j > 0 && j > 0) {
                                            com.uc.webview.base.timing.d.a(j - f1Var2.b, StartupTimingKeys.PRELOAD_CORE_DEX_LEAD_TIME);
                                            com.uc.webview.base.timing.d.a(f1Var2.c - f1Var2.a, StartupTimingKeys.PRELOAD_CORE_DEX_WAIT_TIME);
                                        }
                                    }
                                    return classLoaderA;
                                } catch (Throwable th2) {
                                    th = th2;
                                    Throwable th3 = th;
                                    if (traceEventScoped == null) {
                                        throw th3;
                                    }
                                    try {
                                        traceEventScoped.close();
                                        throw th3;
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                i2 = 8;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            Log.w("Setup.prl", "loadDex failed", th);
                            if (objArr != null) {
                                if (objArr.length >= 1) {
                                    objArr[0] = Integer.valueOf(i2);
                                }
                                if (objArr.length >= 2) {
                                    objArr[1] = th;
                                }
                            }
                            if (classLoaderA != null) {
                                f1Var2.d = classLoaderA;
                                if (this.d == null) {
                                    this.d = new HashMap();
                                }
                                this.d.put(Integer.valueOf(iHashCode), f1Var2);
                                Log.d("Setup.prl", "loadDex: ok for " + f1Var2.d);
                                f1Var2.c = System.currentTimeMillis();
                                j = f1Var2.a;
                                if (j > 0) {
                                    com.uc.webview.base.timing.d.a(j - f1Var2.b, StartupTimingKeys.PRELOAD_CORE_DEX_LEAD_TIME);
                                    com.uc.webview.base.timing.d.a(f1Var2.c - f1Var2.a, StartupTimingKeys.PRELOAD_CORE_DEX_WAIT_TIME);
                                }
                            }
                            return classLoaderA;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        i2 = 8;
                        Log.w("Setup.prl", "loadDex failed", th);
                        if (objArr != null) {
                            if (objArr.length >= 1) {
                                objArr[0] = Integer.valueOf(i2);
                            }
                            if (objArr.length >= 2) {
                                objArr[1] = th;
                            }
                        }
                    }
                } catch (Throwable th8) {
                    throw th8;
                }
            }
        } else {
            if (objArr != null && objArr.length >= 1) {
                objArr[0] = 8;
            }
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01b8, code lost:
    
        if (com.uc.webview.internal.setup.verify.l.a(r6.j, r6.k, null, 1, r11, false, false, null) == false) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(android.content.Context r20, java.io.File r21) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.uc.webview.internal.setup.i1.a(android.content.Context, java.io.File):boolean");
    }

    public final void a(s0 s0Var, boolean z) {
        this.a.a(16, z);
        if (this.e == null) {
            this.e = new g1();
        }
        if (z) {
            Log.d("Setup.prl", "onLoadLibFinish rci:" + s0Var.b() + ", status:" + this.e.d);
            g1 g1Var = this.e;
            g1Var.getClass();
            g1Var.c = System.currentTimeMillis();
            long j = g1Var.a;
            if (j > 0 && j > 0) {
                com.uc.webview.base.timing.d.a(j - g1Var.b, StartupTimingKeys.PRELOAD_CORE_LIB_LEAD_TIME);
                com.uc.webview.base.timing.d.a(g1Var.c - g1Var.a, StartupTimingKeys.PRELOAD_CORE_LIB_WAIT_TIME);
            }
            com.uc.webview.base.timing.d.a(this.e.d, StartupTimingKeys.USE_PRELOAD_CORE_SO);
            return;
        }
        g1 g1Var2 = this.e;
        g1Var2.getClass();
        g1Var2.b = System.currentTimeMillis();
    }

    public static void a(Class cls, ClassLoader classLoader) {
        try {
            Class.forName(cls.getName(), true, classLoader);
        } catch (Throwable unused) {
        }
    }
}
