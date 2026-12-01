package com.uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.export.Build;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h0 extends s0 {
    public static final AtomicBoolean E = new AtomicBoolean(false);
    public static volatile h0 F = null;
    public final boolean B;
    public final int C;
    public final boolean D;

    /* JADX WARN: Code duplicated, block: B:43:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:50:0x0148 A[Catch: all -> 0x014c, TRY_LEAVE, TryCatch #0 {all -> 0x014c, blocks: (B:48:0x00f3, B:50:0x0148), top: B:68:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x017c  */
    public h0(f0 f0Var) {
        String strA;
        int i;
        File file;
        File file2;
        int i2;
        this.C = 1;
        boolean z = false;
        this.D = false;
        this.d = true;
        this.f = false;
        this.b = f0Var.e;
        this.c = f0Var.d;
        this.a = f0Var.f;
        this.r = f0Var.h;
        this.s = f0Var.i;
        this.t = f0Var.j;
        this.j = new File(f0Var.k);
        if (!TextUtils.isEmpty(f0Var.l)) {
            if (4 == this.c) {
                this.o = f0Var.l;
            } else {
                this.n = new File(f0Var.l);
            }
        }
        ClassLoader classLoader = s0.class.getClassLoader();
        this.w = classLoader;
        this.x = this.a ? classLoader : null;
        a(this.j);
        String str = EnvInfo.is64Bit() ? "arm64" : "arm32";
        if (TextUtils.isEmpty(str) || !str.equals(f0Var.g)) {
            int i3 = Log.c;
            this.C = 6;
        } else if (f0Var.f) {
            String strA2 = c0.a(c0.class.getClassLoader());
            if (TextUtils.isEmpty(strA2) || !strA2.equals(f0Var.m)) {
                int i4 = Log.c;
                this.C = 7;
            } else {
                this.e = true;
                strA = c0.a(f0Var.k, f0Var.f);
                if (!TextUtils.isEmpty(strA) || !strA.equals(f0Var.n)) {
                    int i5 = Log.c;
                    if (TextUtils.isEmpty(strA)) {
                        i = 9;
                    } else {
                        i = 10;
                    }
                    this.C = i;
                    this.D = true;
                    try {
                        File file3 = new File(f0Var.k);
                        String str2 = ".wvf" + GlobalSettings.getStringValue(237);
                        file = new File(file3, str2 + "_s");
                        file2 = new File(file3, str2 + "_f");
                        com.uc.webview.base.io.h.b(file2, "FlagMarker-cl");
                        com.uc.webview.base.io.h.b(file, "FlagMarker-cl");
                        if (!file.exists()) {
                            file2.exists();
                        }
                    } catch (Throwable unused) {
                    }
                } else if (f0Var.f && !EnvInfo.h()) {
                    int i6 = Log.c;
                    this.C = 11;
                    this.D = true;
                }
                File file4 = this.j;
                if ((!this.a || PathUtils.getFileCoreDex(file4).exists()) && PathUtils.getFileCoreLib(PathUtils.getDirCoreLib(file4)).exists()) {
                    boolean z2 = this.D;
                    i2 = new int[]{-1}[0];
                    if (i2 != -1) {
                        this.C = i2;
                    }
                    z = !z2;
                } else {
                    this.C = 12;
                }
            }
        } else if (EnvInfo.isSupportedCoreVersion("LRCI", Build.Version.NAME, Build.Version.SUPPORT_U4_MIN, f0Var.h, f0Var.j)) {
            strA = c0.a(f0Var.k, f0Var.f);
            if (!TextUtils.isEmpty(strA)) {
                int i7 = Log.c;
                if (TextUtils.isEmpty(strA)) {
                    i = 9;
                } else {
                    i = 10;
                }
                this.C = i;
                this.D = true;
                File file5 = new File(f0Var.k);
                String str3 = ".wvf" + GlobalSettings.getStringValue(237);
                file = new File(file5, str3 + "_s");
                file2 = new File(file5, str3 + "_f");
                com.uc.webview.base.io.h.b(file2, "FlagMarker-cl");
                com.uc.webview.base.io.h.b(file, "FlagMarker-cl");
                if (!file.exists()) {
                    file2.exists();
                }
            } else {
                int i8 = Log.c;
                if (TextUtils.isEmpty(strA)) {
                    i = 9;
                } else {
                    i = 10;
                }
                this.C = i;
                this.D = true;
                File file6 = new File(f0Var.k);
                String str4 = ".wvf" + GlobalSettings.getStringValue(237);
                file = new File(file6, str4 + "_s");
                file2 = new File(file6, str4 + "_f");
                com.uc.webview.base.io.h.b(file2, "FlagMarker-cl");
                com.uc.webview.base.io.h.b(file, "FlagMarker-cl");
                if (!file.exists()) {
                    file2.exists();
                }
            }
            File file7 = this.j;
            if (this.a) {
                boolean z3 = this.D;
                i2 = new int[]{-1}[0];
                if (i2 != -1) {
                    this.C = i2;
                }
                z = !z3;
            } else {
                boolean z4 = this.D;
                i2 = new int[]{-1}[0];
                if (i2 != -1) {
                    this.C = i2;
                }
                z = !z4;
            }
        } else {
            int i9 = Log.c;
            this.C = 8;
        }
        this.B = z;
    }

    public static void a(Context context) {
        g0 g0Var = new g0(context);
        synchronized (g0.c) {
            com.uc.webview.base.io.h.b(g0Var.a, "LRCI-cl");
        }
    }

    public static void b(Context context) {
        AtomicBoolean atomicBoolean;
        if (GlobalSettings.getBoolValue(102)) {
            AtomicBoolean atomicBoolean2 = E;
            if (atomicBoolean2.get()) {
                return;
            }
            synchronized (atomicBoolean2) {
                if (atomicBoolean2.get()) {
                    return;
                }
                try {
                    try {
                        try {
                            f0 f0Var = new f0(context);
                            if (f0Var.b) {
                                F = new h0(f0Var);
                            } else {
                                com.uc.webview.base.timing.d.a(f0Var.c, StartupTimingKeys.INVALID_LRCI_REASON);
                                Log.w("LRCI", "init failed: invalid info " + f0Var.c);
                            }
                            atomicBoolean2.set(true);
                        } catch (UCKnownException e) {
                            Log.d("LRCI", "reuse failed:" + e.errMsg(), e);
                            atomicBoolean = E;
                            atomicBoolean.set(true);
                        }
                    } catch (Throwable th) {
                        Log.w("LRCI", "reuse failed:", th);
                        atomicBoolean = E;
                        atomicBoolean.set(true);
                    }
                } catch (Throwable th2) {
                    E.set(true);
                    throw th2;
                }
            }
        }
    }

    public static void a(Context context, s0 s0Var) {
        a(context);
        if (context != null && s0Var != null) {
            if (s0Var.n == null && TextUtils.isEmpty(s0Var.o) && 2 != s0Var.b) {
                Log.d("LRCI", "save: no zip");
                return;
            } else {
                com.uc.webview.base.task.l.a("saveLRCI", new b0(context, s0Var));
                return;
            }
        }
        int i = Log.c;
    }
}
