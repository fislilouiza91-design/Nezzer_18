package com.uc.webview.internal.setup;

import android.text.TextUtils;
import com.taobao.process.interaction.utils.MonitorContants;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.export.Build;
import com.uc.webview.export.extension.ICoreVersion;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u extends com.uc.webview.base.task.i {
    public static final /* synthetic */ int j = 0;
    public final String f = "ucbsinit";
    public v0 g;
    public s0 h;
    public UCKnownException i;

    @Override // com.uc.webview.base.task.i
    public final void b() {
        String string;
        ClassLoader classLoader;
        String[][] strArrA;
        r0 r0Var;
        String string2 = null;
        eVar = null;
        com.uc.webview.base.e eVar = null;
        string2 = null;
        string2 = null;
        if (TextUtils.isEmpty(this.f)) {
            Log.w("u", "buildLogInfo invalid type");
        } else {
            UCKnownException uCKnownException = this.i;
            if (uCKnownException == null) {
                s0 s0Var = this.h;
                uCKnownException = (s0Var == null || (r0Var = s0Var.y) == null) ? null : r0Var.a;
            }
            if (uCKnownException == null) {
                Log.w("u", "buildLogInfo invalid exception");
            } else {
                Throwable rootCause = uCKnownException.getRootCause();
                com.uc.webview.base.e eVar2 = new com.uc.webview.base.e(this.f, rootCause);
                ICoreVersion iCoreVersion = ICoreVersion.Instance.get();
                if (iCoreVersion != null) {
                    eVar2.b("coreVersion", iCoreVersion.version()).b("coreTimestamp", iCoreVersion.buildTimestamp());
                }
                int iErrCode = uCKnownException.errCode();
                String strErrMsg = uCKnownException.errMsg();
                if (rootCause instanceof UCKnownException) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(iErrCode);
                    if (!TextUtils.isEmpty(uCKnownException.errCodeDescription())) {
                        sb.append(":");
                        sb.append(uCKnownException.errCodeDescription());
                    }
                    if (!TextUtils.isEmpty(strErrMsg)) {
                        sb.append(":");
                        sb.append(strErrMsg);
                    }
                    string = sb.toString();
                    eVar2.b("stackFunc", string);
                } else {
                    string = rootCause.toString();
                }
                eVar2.b("ucbsVersion", Build.Version.NAME).b("supportMin", Build.Version.SUPPORT_U4_MIN).b("apiLevel", String.valueOf(Build.Version.API_LEVEL)).b("errorCode", String.valueOf(iErrCode)).b(MonitorContants.IpcErrorMessage, strErrMsg).b("k_reason", string);
                if (!ErrorCode.COMPATIABLE_NOT_SUPPORT_ARCH.equals(iErrCode)) {
                    v0 v0Var = this.g;
                    com.uc.webview.base.e eVarA = eVar2.a("setupConfigs", v0Var != null ? v0Var.toString() : "null");
                    s0 s0Var2 = this.h;
                    eVarA.a("runningCore", s0Var2 != null ? s0Var2.toString() : "null").a("rootDirFiles", com.uc.webview.base.io.h.a(EnvInfo.getContext()));
                    s0 s0Var3 = this.h;
                    if (s0Var3 != null && (classLoader = s0Var3.x) != null && (strArrA = EnvInfo.a(classLoader)) != null) {
                        StringBuilder sb2 = new StringBuilder("[name, length, md5, sha1, sha256]\n");
                        for (String[] strArr : strArrA) {
                            sb2.append(Arrays.toString(strArr));
                            sb2.append("\n");
                        }
                        string2 = sb2.toString();
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        eVar2.a("nativeLibsInfo", string2);
                    }
                    HashMap map = PathUtils.a;
                    if (map != null) {
                        eVar2.a("namesMap", map.toString());
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                try {
                    Log.a(sb3);
                } catch (Throwable th) {
                    StringBuilder sb4 = new StringBuilder("flushCachedLogs failed:");
                    int i = Log.c;
                    int i2 = com.uc.webview.base.klog.d.h;
                    sb4.append(android.util.Log.getStackTraceString(th));
                    sb3.append(sb4.toString());
                }
                eVar2.a("init logs", sb3.toString());
                eVar = eVar2;
            }
        }
        if (eVar != null) {
            com.uc.webview.base.f.a(eVar);
        }
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return "u";
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }

    @Override // com.uc.webview.base.task.i
    public final int d() {
        return StartupTimingKeys.FAILURE_REPORTER;
    }
}
