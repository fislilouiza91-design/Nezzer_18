package com.uc.webview.internal.setup;

import android.text.TextUtils;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.messagekit.base.monitor.monitorthread.tasks.MonitorTask;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.export.Build;
import com.uc.webview.export.extension.ICoreVersion;
import com.uc.webview.export.extension.IRunningCoreInfo;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class s0 extends IRunningCoreInfo {
    public static final /* synthetic */ boolean A = true;
    public boolean a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public File h;
    public File i;
    public File j;
    public File k;
    public File l;
    public com.uc.webview.base.io.g m;
    public File n;
    public String o;
    public final String p;
    public final String q;
    public String r;
    public String s;
    public String t;
    public ICoreVersion u;
    public boolean v;
    public ClassLoader w;
    public ClassLoader x;
    public r0 y;
    public final String z;

    public s0() {
        this.p = Build.CORE_VERSION;
        this.q = Build.CORE_TIME;
        this.y = null;
        this.z = null;
    }

    public final void a(File file) {
        if (!this.a) {
            this.h = PathUtils.getFileCoreDex(file);
            this.i = file;
        }
        File dirCoreLib = PathUtils.getDirCoreLib(file);
        this.k = dirCoreLib;
        this.l = PathUtils.getFileCoreLib(dirCoreLib);
        this.m = new com.uc.webview.base.io.g(file, ".wvf" + GlobalSettings.getStringValue(237));
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(a());
        sb.append(", ");
        File file = this.j;
        sb.append(file != null ? file.getPath() : "noroot");
        return sb.toString();
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo
    public final ClassLoader coreClassLoader() {
        return this.x;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo
    public final ICoreVersion coreVersion() {
        return this.u;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo
    public final IRunningCoreInfo.FailedInfo failedInfo() {
        return this.y;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo
    public final int integrationType() {
        return this.c;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo
    public final boolean isFirstUsed() {
        return this.f;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo
    public final boolean isReUsed() {
        return this.d;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo
    public final String libPath() {
        File file = this.k;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo
    public final String path() {
        File file = this.j;
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo
    public final ClassLoader sdkClassLoader() {
        return this.w;
    }

    public final String toString() {
        StringBuilder sbA = m0.b.a("RCI: ");
        sbA.append(a());
        File file = this.h;
        a(sbA, "dex", file != null ? file.getPath() : null);
        File file2 = this.i;
        a(sbA, "odex", file2 != null ? file2.getPath() : null);
        File file3 = this.j;
        a(sbA, "rootDir", file3 != null ? file3.getPath() : null);
        File file4 = this.k;
        a(sbA, "libDir", file4 != null ? file4.getPath() : null);
        File file5 = this.l;
        a(sbA, "libFile", file5 != null ? file5.getPath() : null);
        File file6 = this.n;
        a(sbA, "compressFile", file6 != null ? file6.getPath() : null);
        a(sbA, ANetBridge.KEY_URL, this.o);
        ClassLoader classLoader = this.w;
        a(sbA, "sdkLoader", classLoader != null ? classLoader.toString() : null);
        if (!this.a) {
            ClassLoader classLoader2 = this.x;
            a(sbA, "coreLoader", classLoader2 != null ? classLoader2.toString() : null);
        }
        r0 r0Var = this.y;
        a(sbA, "failed", r0Var != null ? r0Var.toString() : null);
        return sbA.toString();
    }

    public s0(v0 v0Var) {
        this.p = Build.CORE_VERSION;
        this.q = Build.CORE_TIME;
        this.y = null;
        this.z = null;
        this.a = v0Var.a;
        this.b = v0Var.b;
        this.z = "";
        boolean z = true;
        this.c = 1;
        this.f = false;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.o = null;
        ClassLoader classLoader = s0.class.getClassLoader();
        this.w = classLoader;
        this.x = this.a ? classLoader : null;
        v0Var.a();
        int i = v0Var.j;
        if (i == 1) {
            boolean zA = EnvInfo.a(v0Var.c);
            this.f = false;
            if (zA) {
                File file = new File(EnvInfo.c());
                this.j = file;
                this.k = file;
                File fileCoreLib = PathUtils.getFileCoreLib(file);
                this.l = fileCoreLib;
                if (fileCoreLib.exists()) {
                    return;
                }
                ErrorCode.INVALID_ALLIN_CORE.report();
                return;
            }
            return;
        }
        if (i == 2) {
            File file2 = v0Var.e;
            File file3 = v0Var.f;
            Log.i("RCI", "configCompressedCore: " + file2.getAbsolutePath());
            if (!file2.exists()) {
                ErrorCode.INVALID_COMPRESSED_LIB.report();
            }
            this.n = file2;
            this.c = this.a ? 3 : 2;
            if (file3 != null) {
                this.j = file3;
            } else {
                this.j = new File(PathUtils.a(EnvInfo.getContext()), PathUtils.generateName(file2));
            }
            a(this.j);
            if (this.l.exists()) {
                File file4 = this.j;
                File file5 = new File(file4, com.uc.webview.base.io.f.a(".unz", "_s"));
                File file6 = new File(file4, com.uc.webview.base.io.f.a(".unz", "_f"));
                if (!file5.exists() && file6.exists()) {
                    z = false;
                }
            }
            this.f = z;
            return;
        }
        if (i != 3) {
            if (i != 4) {
                Log.e("RCI", "invalid configs for " + i);
                ErrorCode.NEED_AT_LEAST_ONE_LIB_CONFIG.report();
                return;
            }
            String str = v0Var.h;
            Log.i("RCI", "configUpdateCore: " + str);
            this.f = true;
            this.c = 4;
            this.o = str;
            return;
        }
        File file7 = v0Var.g;
        Log.i("RCI", "configDecompressedCore: " + file7.getAbsolutePath());
        this.f = false;
        this.c = this.a ? 3 : 2;
        this.j = file7;
        a(file7);
        File file8 = this.h;
        if ((file8 == null || file8.exists()) && this.l.exists()) {
            return;
        }
        ErrorCode.INVALID_DECOMPRESSED_DIR.report();
    }

    public final void a(File file, File file2) {
        if (!A && 4 != this.c) {
            throw new AssertionError("Invalid integration type");
        }
        this.f = file != null;
        this.l = file;
        this.j = file2;
        a(file2);
        if (TextUtils.isEmpty(this.o)) {
            return;
        }
        com.uc.webview.base.io.h.a(new File(this.j, String.valueOf(this.o.hashCode()).replace('-', '_')), "upd");
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(new String[]{"UNKNOWN", MonitorTask.NORMAL_REQ, "THIN", "THICK", "UPDATE"}[this.c]);
        } catch (Throwable unused) {
            sb.append("INVALID");
        }
        try {
            sb.append("_");
            sb.append(new String[]{"UK", "LT", "FL", "RI", "LD"}[this.b]);
        } catch (Throwable unused2) {
            sb.append("UK");
        }
        if (this.f) {
            sb.append(", first");
        }
        if (this.g) {
            sb.append(", retry");
        }
        if (this.d) {
            sb.append(", reuse");
        }
        if (this.e) {
            sb.append(", same");
        }
        if (!EnvInfo.is64Bit()) {
            sb.append(", 32b");
        }
        if (this.a != EnvInfo.h()) {
            sb.append(", itcg");
        }
        if (this.v) {
            sb.append(", skv");
        }
        if (!TextUtils.isEmpty(this.z)) {
            sb.append(this.z);
        }
        return sb.toString();
    }

    public final void a(ClassLoader classLoader) {
        try {
            ICoreVersion iCoreVersion = (ICoreVersion) com.uc.webview.base.t.a(null, Class.forName("com.uc.sdk_glue.extension.CoreVersionImpl", true, classLoader), "instance", null, null);
            if (iCoreVersion != null) {
                this.u = iCoreVersion;
                this.r = iCoreVersion.version();
                this.s = this.u.buildTimestamp();
                this.t = this.u.minSupportVersion();
            }
        } catch (Throwable th) {
            Log.w("RCI", "setCv failed", th);
        }
    }

    public static void a(StringBuilder sb, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        com.lazada.msg.ui.component.translationpanel.i.b(sb, "\n  ", str, ": ", str2);
    }
}
