package com.uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.tao.util.OssImageUrlStrategy;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.cyclone.Cpu;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.export.extension.IRunningCoreInfo;
import com.uc.webview.export.extension.IUrlDownloader;
import com.uc.webview.export.extension.U4Engine;
import com.uc.webview.internal.interfaces.IStartupController;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class t implements U4Engine.Initializer {
    public static final /* synthetic */ int i = 0;
    public final v0 a = new v0(1, EnvInfo.h());
    public U4Engine.InitializerClient b = null;
    public IUrlDownloader c = null;
    public s0 d = null;
    public boolean e = true;
    public int f = 0;
    public int g = 0;
    public UCKnownException h = null;

    static {
        Log.d("Setup.init", "prepare");
        com.uc.webview.base.task.l.a("initEnv", new l());
    }

    public t() {
        com.uc.webview.base.timing.d dVar = com.uc.webview.base.timing.a.a;
    }

    public void a(UCKnownException e) {
        boolean z = e == null;
        String strH = h();
        StringBuilder sbA = sf.g.a("onFinished isSuccess:", ", coreInfo: ", z);
        s0 s0Var = this.d;
        sbA.append(s0Var != null ? s0Var.b() : " null");
        Log.d(strH, sbA.toString(), e);
        if (z) {
            com.uc.webview.internal.h.a(3, 1);
            U4Engine.InitializerClient initializerClient = this.b;
            if (initializerClient != null) {
                initializerClient.onCoreTypeReady(com.uc.webview.internal.h.b.get(), 1);
            }
            f().d();
        } else {
            if (ErrorCode.REPEAT_INITIALIZATION.equals(e) && com.uc.webview.internal.h.b()) {
                a(z);
                return;
            }
            try {
                if (b(e)) {
                    return;
                }
            } catch (UCKnownException e2) {
                e = e2;
            } catch (Throwable th) {
                e = new UCKnownException(th);
            }
            if (GlobalSettings.getBoolValue(ExitType.UNEXP_REASON_CRASH_NATIVE)) {
                Log.d(h(), "fallbackToSystemWebView");
                com.uc.webview.internal.h.a(2, 2);
                U4Engine.InitializerClient initializerClient2 = this.b;
                if (initializerClient2 != null) {
                    initializerClient2.onCoreTypeReady(com.uc.webview.internal.h.b.get(), 2);
                }
            }
            e1 e1VarF = f();
            v0 v0VarA = a();
            if (e1VarF.b.a(8192, "FAILED", false)) {
                com.uc.webview.base.timing.d dVar = com.uc.webview.base.timing.a.a;
                dVar.mark(StartupTimingKeys.INIT_FINISHED);
                if (e != null) {
                    int iErrCode = e.errCode();
                    com.uc.webview.base.timing.d.a(iErrCode, StartupTimingKeys.INIT_FAILED_CODE);
                    Log.rInfo("Setup.ctrl", "u4 init failed", e);
                    com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("wk_ucbsInitFailed", e.toString()));
                    String strErrMsg = e.errMsg();
                    if (!TextUtils.isEmpty(strErrMsg)) {
                        if (ErrorCode.DECOMPRESS_SEVENZIP_ERROR.equals(iErrCode) || ErrorCode.EXTRACT_MULIT_TIMES_AND_ALWAYS_INIT_FAILED.equals(iErrCode)) {
                            try {
                                dVar.mark(StartupTimingKeys.EXTRACTOR_7Z_FAILED_CODE, strErrMsg.substring(8, strErrMsg.length()));
                            } catch (Throwable unused) {
                            }
                        }
                        if (ErrorCode.isUnknownError(iErrCode) || ErrorCode.isErrorHasDetailMessage(iErrCode)) {
                            strErrMsg.replace('`', OssImageUrlStrategy.FIRST_LEVEL_CONCAT).replace('=', OssImageUrlStrategy.FIRST_LEVEL_CONCAT);
                            if (strErrMsg.length() > 128) {
                                strErrMsg = strErrMsg.substring(0, 128);
                            }
                            com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.INIT_FAILED_MESSAGE, strErrMsg);
                        }
                    }
                }
                s0 s0Var2 = (s0) e1VarF.c.a.get();
                if (s0Var2 != null) {
                    s0Var2.y = new r0(e);
                } else {
                    s0Var2 = new s0();
                    s0Var2.y = new r0(e);
                }
                IRunningCoreInfo.Instance.set(s0Var2);
                u uVar = !GlobalSettings.getBoolValue(96) ? null : new u();
                if (uVar != null) {
                    uVar.g = v0VarA;
                    uVar.h = s0Var2;
                    uVar.a(1000L);
                }
                com.uc.webview.internal.stats.j.a(true);
            }
        }
        com.uc.webview.base.timing.d.a(this.g, StartupTimingKeys.RE_EXTRACT_COUNT);
        a(z);
        com.uc.webview.base.task.l.a("handleRCIF", new o(this, z));
        a().getClass();
    }

    public void b() {
        com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.CONTINUE_INIT_LIBS);
        GlobalSettings.getBoolValue(ExitType.UNEXP_REASON_CRASH_JAVA);
        UCKnownException uCKnownException = null;
        try {
            try {
                com.uc.webview.base.u uVar = !GlobalSettings.getBoolValue(ExitType.UNEXP_REASON_CRASH_JAVA) ? null : new com.uc.webview.base.u();
                try {
                    Log.d(h(), "continueInitCoreLibs");
                    EnvInfo.getContext();
                    e1 e1VarF = f();
                    TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.LOAD_DEX);
                    try {
                        s0 s0Var = this.d;
                        ClassLoader classLoaderB = e1VarF.b(s0Var.h, s0Var.i, s0Var.k);
                        U4Engine.InitializerClient initializerClient = this.b;
                        if (initializerClient != null) {
                            initializerClient.onDexReady(classLoaderB);
                        }
                        if (traceEventScoped != null) {
                            traceEventScoped.close();
                        }
                        TraceEvent traceEventScoped2 = TraceEvent.scoped(StartupTimingKeys.INIT_CORE_ENGINE);
                        try {
                            e1VarF.a(this.d, a().d);
                            U4Engine.InitializerClient initializerClient2 = this.b;
                            if (initializerClient2 != null) {
                                initializerClient2.onNativeReady(this.d.k);
                            }
                            if (traceEventScoped2 != null) {
                                traceEventScoped2.close();
                            }
                            IRunningCoreInfo.Instance.set(this.d);
                            if (uVar != null) {
                                Cpu.resetCpuAffinity();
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
                } catch (Throwable th5) {
                    if (uVar != null) {
                        try {
                            Cpu.resetCpuAffinity();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                a((UCKnownException) null);
                throw th7;
            }
        } catch (UCKnownException e) {
            uCKnownException = e;
        } catch (Exception e2) {
            a(new UCKnownException(e2));
            return;
        }
        a(uCKnownException);
    }

    public long c() {
        return 0L;
    }

    public final void d() {
        com.uc.webview.base.timing.a.a.mark(StartupTimingKeys.EXTRACTOR_START);
        k kVar = new k();
        kVar.a = a().c;
        kVar.f = a().e;
        kVar.g = a().f;
        kVar.b = new n(this);
        kVar.start();
    }

    public final boolean e() {
        if (this.d.e && GlobalSettings.getBoolValue(103)) {
            Log.d(h(), "postInit: same core");
            return false;
        }
        int i2 = this.d.b;
        if (2 == i2) {
            Log.d(h(), "postInit: full cap");
            return false;
        }
        if (3 == i2 || 4 == i2) {
            Log.d(h(), "postInit: db");
            return false;
        }
        Log.d(h(), "postInit: start");
        try {
            ((t) ((t) new q0(a()).setClient(this.b)).setDownloader(this.c)).start();
            return true;
        } catch (Throwable th) {
            Log.w(h(), "postInit: failed", th);
            return false;
        }
    }

    public e1 f() {
        return d1.a;
    }

    public final void g() {
        Log.d(h(), "start");
        f().c();
        v0 v0VarA = a();
        v0VarA.getClass();
        if (v0VarA.c == null) {
            ErrorCode.CONTEXT_IS_NULL.report();
        }
        v0VarA.a();
        r rVar = new r(this);
        rVar.b = new q(this);
        rVar.a(c());
    }

    public String h() {
        return "Setup.init";
    }

    public int i() {
        return StartupTimingKeys.INITIALIZER;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setAuthKey(String str) {
        Log.d(h(), "setAuthKey:" + str);
        a().d = new String[]{str};
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public U4Engine.Initializer setClient(U4Engine.InitializerClient initializerClient) {
        Log.d(h(), "setClient:" + initializerClient);
        this.b = initializerClient;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setCompressedFile(File file) {
        String strH = h();
        StringBuilder sb = new StringBuilder("setCompressedFile:");
        sb.append(file != null ? file.getAbsolutePath() : "null");
        Log.d(strH, sb.toString());
        a().e = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setContext(Context context) {
        Log.d(h(), "setContext:" + context);
        a().c = context.getApplicationContext();
        EnvInfo.b(context);
        com.uc.webview.base.task.l.a("initLRCI", new p(context));
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setDecompressedDir(File file) {
        String strH = h();
        StringBuilder sb = new StringBuilder("setDecompressedDir:");
        sb.append(file != null ? file.getAbsolutePath() : "null");
        Log.d(strH, sb.toString());
        a().g = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setDownloader(IUrlDownloader iUrlDownloader) {
        Log.d(h(), "setDownloader:" + iUrlDownloader);
        this.c = iUrlDownloader;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setSpecifiedDir(File file) {
        String strH = h();
        StringBuilder sb = new StringBuilder("setSpecifiedDir:");
        sb.append(file != null ? file.getAbsolutePath() : "null");
        Log.d(strH, sb.toString());
        a().f = file;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setUrl(String str) {
        Log.d(h(), "setUrl:" + str);
        a().h = str;
        return this;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public final void start() {
        UCKnownException e;
        try {
            g();
            e = null;
        } catch (UCKnownException e2) {
            e = e2;
        } catch (Throwable th) {
            e = new UCKnownException(th);
        }
        if (e == null) {
            return;
        }
        a(e);
        throw e;
    }

    @Override // com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setAuthKey(String[] strArr) {
        a().d = strArr;
        return this;
    }

    public final boolean b(UCKnownException uCKnownException) {
        s0 s0Var = this.d;
        if (s0Var == null) {
            Log.d(h(), "tryReExtract: no rci");
            return false;
        }
        if (1 == s0Var.c) {
            Log.d(h(), "tryReExtract: allin");
            return false;
        }
        if (a().g != null) {
            Log.d(h(), "tryReExtract: specific dir");
            return false;
        }
        if (!ErrorCode.isErrorShouldReExtract(uCKnownException.errCode())) {
            uCKnownException.errMsg();
            int i2 = Log.c;
            return false;
        }
        if (!this.e && ErrorCode.VERIFY_LIB_FAILED.equals(uCKnownException)) {
            int i3 = Log.c;
            ErrorCode.CUSTOM_EXTRACTION_AND_VERIFY_FAILED.report(uCKnownException);
            return false;
        }
        if (!this.d.a && ErrorCode.LOAD_NATIVE_LIB_FAILED_AND_FILE_INVALID.equals(uCKnownException)) {
            int i4 = Log.c;
            return false;
        }
        UCKnownException uCKnownException2 = this.h;
        if (uCKnownException2 != null && uCKnownException2.errCode() == uCKnownException.errCode()) {
            uCKnownException.errCode();
            int i5 = Log.c;
            return false;
        }
        this.h = uCKnownException;
        int i6 = this.g + 1;
        this.g = i6;
        com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("ucbsExtractRetry", String.valueOf(i6)));
        if (this.g > this.f) {
            Log.w(h(), "tryReExtract reach max limit:" + this.f + ", error:" + uCKnownException.errMsg());
            ErrorCode.EXTRACT_MULIT_TIMES_AND_ALWAYS_INIT_FAILED.report(uCKnownException.errMsg());
        }
        Log.w(h(), "tryReExtract:" + this.g + ", max:" + this.f + ", error:" + uCKnownException.errMsg());
        e1 e1VarF = f();
        if (!e1VarF.a(a())) {
            return false;
        }
        com.uc.webview.base.io.h.a(h().concat("-re"), this.d.j, false, (ArrayList) null);
        this.d = e1VarF.b();
        if (ErrorCode.DECOMPRESS_SEVENZIP_ERROR_NOSPC.equals(uCKnownException)) {
            v0 v0Var = this.a;
            new c(v0Var.c, v0Var).b();
        }
        d();
        return true;
    }

    public final void a(boolean z) {
        IStartupController iStartupControllerA;
        if (this.b == null) {
            return;
        }
        e1 e1VarF = f();
        if (e1VarF != null && (iStartupControllerA = e1VarF.a()) != null) {
            iStartupControllerA.invoke(11605590, null);
        }
        try {
            IRunningCoreInfo iRunningCoreInfo = IRunningCoreInfo.Instance.get();
            if (z) {
                this.b.onSuccess(iRunningCoreInfo);
            } else {
                this.b.onFailed(iRunningCoreInfo);
            }
        } catch (Throwable th) {
            Log.rInfo(h(), "onFinished: client handle failed", th);
            if (z) {
                u uVar = GlobalSettings.getBoolValue(96) ? new u() : null;
                if (uVar != null) {
                    uVar.g = a();
                    uVar.h = this.d;
                    uVar.i = ErrorCode.EMBEDER_INIT_FINISHED_CALLBACK_FAILED.get(th);
                    uVar.a(1000L);
                }
            }
        }
    }

    public v0 a() {
        return this.a;
    }
}
