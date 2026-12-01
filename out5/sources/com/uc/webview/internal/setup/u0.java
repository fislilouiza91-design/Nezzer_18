package com.uc.webview.internal.setup;

import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.uc.webview.base.EnvInfo;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.build.CoreType;
import com.uc.webview.base.io.PathUtils;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.export.extension.U4Engine;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class u0 {
    public final String a;
    public final boolean b;
    public final s0 c;
    public final int d;

    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    public u0(v0 v0Var, t tVar, boolean z) {
        s0 s0Var;
        File file;
        com.uc.webview.base.io.g gVar;
        int i;
        this.d = 0;
        this.a = z ? "RCIDP" : "RCID";
        this.b = z;
        try {
            s0Var = new s0(v0Var);
        } catch (UCKnownException e) {
            if (!this.b) {
                throw e;
            }
            s0Var = null;
        }
        boolean z2 = true;
        if (s0Var == null || !(3 == (i = s0Var.b) || 4 == i)) {
            h0.b(v0Var.c);
            h0 h0Var = GlobalSettings.getBoolValue(102) ? h0.F : null;
            if (h0Var == null) {
                this.d = 0;
            } else {
                if (!this.b) {
                    String str = this.a;
                    StringBuilder sb = new StringBuilder("prepareToDecide {\n  initializingRCI: ");
                    sb.append(s0Var != null ? s0Var.b() : "null");
                    sb.append("\n  existingRCI: ");
                    sb.append(h0Var.b());
                    sb.append("\n}");
                    Log.d(str, sb.toString());
                }
                if (s0Var != null && (((file = s0Var.k) == null && h0Var.k == null) || (file != null && file.equals(h0Var.k)))) {
                    this.d = 5;
                    h0Var.e = true;
                } else if (tVar == null) {
                    this.d = h0Var.C;
                    if (h0Var.B) {
                    }
                } else {
                    U4Engine.InitializerClient initializerClient = tVar.b;
                    s0 s0Var2 = initializerClient != null ? (s0) initializerClient.onDecideCore(s0Var, h0Var) : null;
                    if (s0Var2 != null) {
                        this.d = s0Var2 == s0Var ? 3 : 4;
                        s0Var = s0Var2;
                    } else {
                        this.d = h0Var.C;
                        if (h0Var.B) {
                        }
                    }
                }
                s0Var = h0Var;
            }
        } else {
            s0Var.v = true;
            this.d = 2;
        }
        this.c = s0Var;
        if (z && s0Var == null) {
            return;
        }
        if (!s0Var.v) {
            if (1 != s0Var.c && !s0Var.d && ((gVar = s0Var.m) == null || !gVar.b())) {
                File file2 = s0Var.j;
                HashMap map = PathUtils.a;
                File file3 = new File(file2, com.uc.webview.base.io.f.a(".fc", "_s"));
                File file4 = new File(file2, com.uc.webview.base.io.f.a(".fc", "_f"));
                if (file3.exists() || !file4.exists()) {
                    z2 = false;
                }
            }
            s0Var.v = z2;
        }
        if (this.b) {
            Log.i(this.a, "preDecidedRCI: " + s0Var.b() + ", reason:" + this.d);
            return;
        }
        Log.i(this.a, "decided" + s0Var.toString() + ", reason:" + this.d);
        if (!s0Var.f) {
            h hVar = d1.c;
            File file5 = s0Var.j;
            hVar.d();
            if (hVar.d) {
                try {
                    if (CoreType.CORE_THICK != CoreType.Type || (file5 != null && !EnvInfo.c().startsWith(file5.getAbsolutePath()))) {
                        synchronized (hVar.c) {
                            hVar.g = new f(file5);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            if (hVar.a()) {
                com.uc.webview.base.timing.d.a(1L, StartupTimingKeys.DETECT_LIBS_MAYBE_DAMAGED);
                Log.d(this.a, "createRCI: maybe damaged");
                com.uc.webview.base.task.l.b("addHeaderInfo", new com.uc.webview.base.d("wk_ucbsMainNativeMaybeDamaged", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
                s0Var.v = false;
                hVar.f();
                HashMap map2 = com.uc.webview.internal.setup.verify.l.a;
                Log.d("Verifier", "forceVerify");
                com.uc.webview.internal.setup.verify.l.a(s0Var);
                GlobalSettings.set(188, 2);
            }
        }
        com.uc.webview.base.task.l.a(aq0.a0.b(new StringBuilder(), this.a, "-MK"), new t0(this));
    }
}
