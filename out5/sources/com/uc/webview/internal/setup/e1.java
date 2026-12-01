package com.uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.export.extension.ICoreVersion;
import com.uc.webview.export.extension.IRunningCoreInfo;
import com.uc.webview.internal.interfaces.IStartupController;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class e1 {
    public static final /* synthetic */ boolean d = true;
    public final Object a = new Object();
    public final a0 b = new a0();
    public final c1 c = new c1(this);

    public static void a(com.uc.webview.base.task.i iVar) {
        UCKnownException uCKnownException;
        if (iVar != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = iVar.e.get();
            try {
                com.uc.webview.base.task.f fVar = iVar.c;
                if (fVar != null) {
                    fVar.get();
                }
                if (!z) {
                    Log.d(iVar.c(), "waitForFinished cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                uCKnownException = null;
            } catch (UCKnownException e) {
                if (!z) {
                    Log.d(iVar.c(), "waitForFinished cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
                uCKnownException = e;
            } catch (Throwable th) {
                try {
                    UCKnownException uCKnownException2 = new UCKnownException(th);
                    if (!z) {
                        Log.d(iVar.c(), "waitForFinished cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                    uCKnownException = uCKnownException2;
                } catch (Throwable th2) {
                    if (!z) {
                        Log.d(iVar.c(), "waitForFinished cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                    throw th2;
                }
            }
            com.uc.webview.base.task.h hVar = iVar.a;
            if (hVar.f == null) {
                hVar.f = uCKnownException;
            } else {
                Log.w(iVar.c(), "waitForFinished failed", uCKnownException);
            }
            UCKnownException uCKnownException3 = iVar.a.f;
            if (uCKnownException3 != null) {
                throw uCKnownException3;
            }
        }
    }

    public final s0 b() {
        return (s0) this.c.a.get();
    }

    public void c() {
        this.b.a(32, "STARTED", false);
    }

    public final void d() {
        TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.INIT_NOTIFY_SUCCESS);
        try {
            if (!this.b.a(4096, "SUCCESS", false)) {
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                    return;
                }
                return;
            }
            if (com.uc.webview.internal.h.c()) {
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                    return;
                }
                return;
            }
            com.uc.webview.internal.c.a();
            s0 s0VarB = b();
            ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
            s0VarB.u = iCoreVersion;
            s0VarB.r = iCoreVersion.version();
            s0VarB.s = s0VarB.u.buildTimestamp();
            s0VarB.t = s0VarB.u.minSupportVersion();
            com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.INIT_FINISHED);
            a().onSdkReady();
            TraceEvent traceEventScoped2 = TraceEvent.scoped(StartupTimingKeys.U4_PATCH_START);
            try {
                b();
                if (traceEventScoped2 != null) {
                    traceEventScoped2.close();
                }
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                }
            } catch (Throwable th) {
                if (traceEventScoped2 != null) {
                    try {
                        traceEventScoped2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    public static void c(File file, File file2, File file3) {
        if (file != null) {
            GlobalSettings.set(197, file.getAbsolutePath());
            GlobalSettings.set(199, file2.getAbsolutePath());
        }
        GlobalSettings.set(198, file3 == null ? "" : file3.getAbsolutePath());
    }

    public final ClassLoader b(File file, File file2, File file3) {
        String str;
        ClassLoader classLoader;
        long j;
        com.uc.webview.base.task.i iVarA;
        if (!this.b.a(128)) {
            if (file != null) {
                boolean z = d;
                if (!z && !file.exists()) {
                    throw new AssertionError();
                }
                str = "thin";
                i1 i1Var = d1.b;
                i1Var.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (f1.e) {
                    try {
                        String absolutePath = file.getAbsolutePath();
                        int iHashCode = absolutePath.hashCode();
                        HashMap map = i1Var.d;
                        f1 f1Var = map != null ? (f1) map.get(Integer.valueOf(iHashCode)) : null;
                        if (f1Var == null) {
                            Log.d("Setup.prl", "no dex preload for ".concat(absolutePath));
                            classLoader = null;
                            j = 0;
                        } else {
                            f1Var.a = jCurrentTimeMillis;
                            j = 0;
                            long j2 = f1Var.b;
                            if (j2 > 0 && jCurrentTimeMillis > 0) {
                                com.uc.webview.base.timing.d.a(jCurrentTimeMillis - j2, StartupTimingKeys.PRELOAD_CORE_DEX_LEAD_TIME);
                                com.uc.webview.base.timing.d.a(f1Var.c - f1Var.a, StartupTimingKeys.PRELOAD_CORE_DEX_WAIT_TIME);
                            }
                            classLoader = f1Var.d;
                            i1Var.d.remove(Integer.valueOf(iHashCode));
                            Log.d("Setup.prl", "csLoader:" + classLoader);
                            com.uc.webview.base.timing.d.a(classLoader != null ? 1L : 0L, StartupTimingKeys.USE_PRELOAD_CORE_DEX);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (classLoader != null) {
                    c(file, file2, file3);
                    if (!z && this.b.a(64)) {
                        throw new AssertionError();
                    }
                    this.b.a(64, "DEX_VF", false);
                } else {
                    File file4 = ((s0) this.c.a.get()).j;
                    if (this.b.a(64) || this.c.a()) {
                        iVarA = null;
                    } else {
                        HashMap map2 = com.uc.webview.internal.setup.verify.l.a;
                        int intValue = GlobalSettings.getIntValue(188);
                        if (intValue == 0) {
                            Log.d("Setup.ctrl", "vfDex disabled");
                            iVarA = null;
                        } else {
                            iVarA = new z0(this, file4, file, intValue).a(j);
                        }
                    }
                    c(file, file2, file3);
                    classLoader = a(file, file2, file3);
                    a(iVarA);
                }
            } else {
                str = "thick";
                classLoader = e1.class.getClassLoader();
                c(null, null, file3);
            }
            Log.rInfo("Setup.ctrl", str + ", loadCoreDex finished classLoader: " + classLoader);
            c1 c1Var = this.c;
            c1Var.b.set(classLoader);
            s0 s0Var = (s0) c1Var.a.get();
            if (s0Var != null) {
                s0Var.x = (ClassLoader) c1Var.b.get();
            }
            if (this.b.a(128, "DEX_READY", false)) {
                d1.b.b.set(true);
                com.uc.webview.base.t.a = classLoader;
                a();
                com.uc.webview.base.task.l.a(new x0(this), 0L);
            }
        }
        return (ClassLoader) this.c.b.get();
    }

    public static ClassLoader a(File file, File file2, File file3) {
        com.uc.webview.base.loader.e eVar = new com.uc.webview.base.loader.e();
        eVar.f = file;
        eVar.g = file2;
        eVar.h = file3;
        eVar.b = GlobalSettings.getBoolValue(95);
        eVar.c = GlobalSettings.getBoolValue(94);
        eVar.d = new w0();
        return eVar.b();
    }

    public final File a(Context context, boolean z) {
        IRunningCoreInfo iRunningCoreInfoB;
        if (!com.uc.webview.internal.h.b() && !z) {
            iRunningCoreInfoB = b();
            if (iRunningCoreInfoB == null) {
                h0.b(context);
                h0 h0Var = GlobalSettings.getBoolValue(102) ? h0.F : null;
                if (h0Var != null && h0Var.B) {
                    iRunningCoreInfoB = h0Var;
                }
            }
        } else {
            iRunningCoreInfoB = IRunningCoreInfo.Instance.get();
        }
        if (iRunningCoreInfoB == null) {
            return null;
        }
        return new File(iRunningCoreInfoB.path());
    }

    public s0 a(v0 v0Var, t tVar) {
        TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.CREATE_RUNNING_CORE_INFO);
        try {
            s0 s0VarA = this.c.a(v0Var, tVar);
            if (traceEventScoped != null) {
                traceEventScoped.close();
            }
            return s0VarA;
        } catch (Throwable th) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void a(s0 s0Var, int i) {
        File file = s0Var.j;
        File file2 = s0Var.k;
        i1 i1Var = d1.b;
        i1Var.getClass();
        ClassLoader classLoaderA = i1Var.a(EnvInfo.getContext(), s0Var, i, null);
        if (classLoaderA == null) {
            classLoaderA = e1.class.getClassLoader();
        }
        s0Var.x = classLoaderA;
        Log.d("Setup.ctrl", "preVerifyDexAndLib " + s0Var.toString());
        a(file, file2, i, classLoaderA);
    }

    public boolean a(v0 v0Var) {
        if (!this.b.a(2048) && !this.b.a(4096) && !this.b.a(8192) && !this.b.a(128)) {
            Log.d("Setup.ctrl", "restStatus to STARTED");
            this.b.c.set(32);
            c1 c1Var = this.c;
            c1Var.b.set(e1.class.getClassLoader());
            c1Var.a.set(new s0(v0Var));
            ((s0) c1Var.a.get()).g = true;
            Log.i("Setup.ctrl", "createReExtractCoreInfo: {\n" + ((s0) this.c.a.get()).toString() + "\n}");
            return true;
        }
        Log.w("Setup.ctrl", "restStatus: not support for " + this.b.c.get());
        return false;
    }

    public final IStartupController a() {
        if (!this.b.a(128)) {
            Log.w("Setup.ctrl", "getCoreCtrl maybe error because of not inited", new Throwable());
        }
        return IStartupController.Instance.get();
    }

    public final void a(s0 s0Var, String[] strArr) {
        com.uc.webview.base.task.i iVarA;
        TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.SETUP_INIT_CORE_ENGINE);
        try {
            if (this.b.a(2048)) {
                if (traceEventScoped != null) {
                    traceEventScoped.close();
                    return;
                }
                return;
            }
            File file = s0Var.k;
            String absolutePath = file != null ? file.getAbsolutePath() : "";
            TraceEvent traceEventScoped2 = TraceEvent.scoped(StartupTimingKeys.ADD_CRASH_HEADER);
            try {
                com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("ucbsCoreLibPath", absolutePath + " " + System.currentTimeMillis()));
                if (traceEventScoped2 != null) {
                    traceEventScoped2.close();
                }
                d1.b.a(file);
                File file2 = s0Var.j;
                if (this.b.a(1024) || this.c.a()) {
                    iVarA = null;
                } else {
                    HashMap map = com.uc.webview.internal.setup.verify.l.a;
                    int intValue = GlobalSettings.getIntValue(188);
                    if (intValue == 0) {
                        Log.d("Setup.ctrl", "vfLib disabled");
                        iVarA = null;
                    } else {
                        iVarA = new a1(this, file2, file, intValue).a(0L);
                    }
                }
                TraceEvent traceEventScoped3 = TraceEvent.scoped(StartupTimingKeys.CHECK_COMPATIBLE);
                try {
                    com.uc.webview.internal.setup.verify.l.a(strArr, this.c.a());
                    if (traceEventScoped3 != null) {
                        traceEventScoped3.close();
                    }
                    TraceEvent traceEventScoped4 = TraceEvent.scoped(StartupTimingKeys.CONFIRM_RESULT);
                    try {
                        a(iVarA);
                        if (traceEventScoped4 != null) {
                            traceEventScoped4.close();
                        }
                        try {
                            a().initCoreEngine(EnvInfo.getContext());
                        } catch (UCKnownException e) {
                            a(s0Var, e);
                        } catch (Throwable th) {
                            ErrorCode.INIT_CORE_ENGINE_FAILED.report(th);
                        }
                        Log.i("Setup.ctrl", "initCoreEngine finished path:" + absolutePath);
                        if (this.b.a(2048, "ENGINE_INITED", false)) {
                            d1.b.c.set(true);
                        }
                        if (traceEventScoped != null) {
                            traceEventScoped.close();
                        }
                    } catch (Throwable th2) {
                        if (traceEventScoped4 != null) {
                            try {
                                traceEventScoped4.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    if (traceEventScoped3 != null) {
                        try {
                            traceEventScoped3.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                    }
                    throw th4;
                }
            } catch (Throwable th6) {
                if (traceEventScoped2 != null) {
                    try {
                        traceEventScoped2.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        } catch (Throwable th8) {
            if (traceEventScoped != null) {
                try {
                    traceEventScoped.close();
                } catch (Throwable th9) {
                    th8.addSuppressed(th9);
                }
            }
            throw th8;
        }
    }

    public final void a(s0 s0Var, UCKnownException uCKnownException) {
        if (ErrorCode.LOAD_NATIVE_LIB_FAILED.equals(uCKnownException)) {
            if (this.c.a()) {
                File file = s0Var.j;
                if ((s0Var.a || PathUtils.getFileCoreDex(file).exists()) && PathUtils.getFileCoreLib(PathUtils.getDirCoreLib(file)).exists()) {
                    try {
                        com.uc.webview.internal.setup.verify.l.a(s0Var.j, s0Var.k, null, 2, s0Var.x, true, false, null);
                    } catch (Throwable unused) {
                        Log.d("Setup.ctrl", "initNL failed: size invalid");
                        com.uc.webview.internal.setup.verify.l.a(s0Var);
                        ErrorCode.LOAD_NATIVE_LIB_FAILED_AND_FILE_INVALID.report(uCKnownException);
                    }
                } else {
                    Log.d("Setup.ctrl", "initNL failed: maybe no files");
                    throw uCKnownException;
                }
            }
            try {
                Log.d("Setup.ctrl", "initNL: retry");
                a().initCoreEngine(EnvInfo.getContext());
                return;
            } catch (UCKnownException e) {
                Log.d("Setup.ctrl", "initNL: retry failed", e);
                if (ErrorCode.LOAD_NATIVE_LIB_FAILED.equals(e)) {
                    com.uc.webview.internal.setup.verify.l.a(s0Var);
                    throw e;
                }
                throw e;
            } catch (Throwable th) {
                Log.d("Setup.ctrl", "initNL: retry failed", th);
                ErrorCode.INIT_CORE_ENGINE_FAILED.report(th);
                return;
            }
        }
        Log.d("Setup.ctrl", "initNL failed: other exception");
        throw uCKnownException;
    }

    public final void a(int i, boolean z) {
        String str;
        StringBuilder sb = new StringBuilder("onInitStatus");
        sb.append(z ? "F" : "S");
        sb.append(": ");
        sb.append(i);
        Log.d("Setup.ctrl", sb.toString());
        if (256 != i && 512 != i) {
            h hVar = d1.c;
            hVar.d();
            if (hVar.d) {
                if (i == 1 || i == 2 || i == 4 || i == 8 || i == 16) {
                    com.uc.webview.base.task.l.b("NCD", new d(hVar, i, z));
                    return;
                }
                return;
            }
            return;
        }
        if (512 == i) {
            str = "SCLFA";
        } else {
            str = "SCLF";
        }
        this.b.a(i, str, true);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    public static boolean a(File file, boolean z, Object[] objArr) {
        File file2;
        File parentFile;
        Log.d("Setup.ctrl", "verifyCoreFiles target:" + file + ", forceVerify:" + z);
        if (file == null) {
            return false;
        }
        if (file.isFile()) {
            HashMap map = PathUtils.a;
            String name = file.getName();
            if (!TextUtils.isEmpty(name) && name.endsWith(".so")) {
                try {
                    parentFile = file.getParentFile().getParentFile().getParentFile();
                    if (parentFile == null) {
                        parentFile = file.getParentFile();
                    }
                } catch (Throwable unused) {
                }
            } else {
                parentFile = file.getParentFile();
            }
            file2 = parentFile;
        } else {
            file2 = file;
        }
        File file3 = file.isFile() ? file : null;
        boolean zExists = PathUtils.getFileCoreDex(file2).exists();
        boolean z2 = !zExists;
        Log.d("Setup.ctrl", "verifyCoreFiles rootDir:" + file2 + ", targetFile:" + file3);
        try {
            v0 v0Var = new v0(1, z2);
            Context context = EnvInfo.getContext();
            v0Var.c = context;
            v0Var.g = file2;
            if (context == null) {
                try {
                    ErrorCode.CONTEXT_IS_NULL.report();
                } catch (Throwable unused2) {
                    if (objArr != 0 && objArr.length > 0) {
                        objArr[1] = 1;
                    }
                    return false;
                }
            }
            v0Var.a();
            s0 s0Var = new s0(v0Var);
            int i = z ? 2 : 1;
            i1 i1Var = d1.b;
            i1Var.getClass();
            ClassLoader classLoaderA = i1Var.a(EnvInfo.getContext(), s0Var, i, objArr);
            if (file.isFile() && file.equals(s0Var.h)) {
                Log.w("Setup.ctrl", "verifyCoreFiles dex is " + zExists);
                return zExists && classLoaderA != null;
            }
            HashMap map2 = com.uc.webview.internal.setup.verify.l.a;
            return com.uc.webview.internal.setup.verify.l.a(file2, PathUtils.getDirCoreLib(file2), file3, i, classLoaderA, false, true, objArr);
        } catch (Throwable unused3) {
        }
    }

    public final void a(File file, File file2, int i, ClassLoader classLoader) {
        synchronized (this.a) {
            try {
                if (this.b.a(1024)) {
                    Log.d("Setup.ctrl", "verifyLib had finished");
                } else {
                    com.uc.webview.internal.setup.verify.l.a(file, file2, null, i, classLoader, false, false, null);
                    this.b.a(1024, "LIB_VF", false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
