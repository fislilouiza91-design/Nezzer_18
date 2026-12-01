package com.uc.webview.internal.setup;

import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.base.timing.StartupTimingKeys;
import com.uc.webview.base.timing.TraceEvent;
import com.uc.webview.export.extension.U4Engine;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q0 extends t {
    public final v0 j;
    public int l = 2;
    public final p0 k = new p0();

    public q0(v0 v0Var) {
        this.j = v0Var;
    }

    @Override // com.uc.webview.internal.setup.t
    public final v0 a() {
        return this.j;
    }

    @Override // com.uc.webview.internal.setup.t
    public final void b() {
        StringBuilder sb = new StringBuilder("continueInitCoreLibs ");
        s0 s0Var = this.d;
        sb.append(s0Var != null ? s0Var.b() : "null");
        Log.d("Post.init", sb.toString());
        UCKnownException uCKnownException = null;
        try {
            try {
                TraceEvent traceEventScoped = TraceEvent.scoped(StartupTimingKeys.POST_CONTINUE_INIT_LIBS);
                try {
                    h0.a(this.j.c);
                    this.k.a(this.d, this.l);
                    if (traceEventScoped != null) {
                        traceEventScoped.close();
                    }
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
            } catch (UCKnownException e) {
                uCKnownException = e;
            } catch (Exception e2) {
                a(new UCKnownException(e2));
                return;
            }
            a(uCKnownException);
        } catch (Throwable th3) {
            a((UCKnownException) null);
            throw th3;
        }
    }

    @Override // com.uc.webview.internal.setup.t
    public final long c() {
        return GlobalSettings.getIntValue(184);
    }

    @Override // com.uc.webview.internal.setup.t
    public final e1 f() {
        return this.k;
    }

    @Override // com.uc.webview.internal.setup.t
    public final String h() {
        return "Post.init";
    }

    @Override // com.uc.webview.internal.setup.t
    public final int i() {
        return StartupTimingKeys.POST_INITIALIZER;
    }

    @Override // com.uc.webview.internal.setup.t, com.uc.webview.export.extension.U4Engine.Initializer
    public final U4Engine.Initializer setClient(U4Engine.InitializerClient initializerClient) {
        super.setClient(new o0(this, initializerClient));
        return this;
    }

    @Override // com.uc.webview.internal.setup.t
    public final void a(UCKnownException uCKnownException) {
        s0 s0Var;
        boolean z = uCKnownException == null;
        StringBuilder sbA = sf.g.a("onFinished isSuccess:", ", ", z);
        s0 s0Var2 = this.d;
        sbA.append(s0Var2 != null ? s0Var2.toString() : "null");
        Log.d("Post.init", sbA.toString(), uCKnownException);
        s0 s0Var3 = this.d;
        if (s0Var3 != null) {
            i1 i1Var = d1.b;
            File file = s0Var3.h;
            i1Var.getClass();
            if (file != null) {
                synchronized (f1.e) {
                    try {
                        if (i1Var.d != null) {
                            String absolutePath = file.getAbsolutePath();
                            Log.d("Setup.prl", " removeLoader:" + absolutePath);
                            i1Var.d.remove(Integer.valueOf(absolutePath.hashCode()));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        if (z) {
            s0 s0Var4 = this.d;
            s0Var4.a(s0Var4.x);
            h0.a(this.j.c, this.d);
            com.uc.webview.base.io.g gVar = this.d.m;
            if (gVar != null) {
                gVar.c();
            }
        }
        File file2 = (!z || (s0Var = this.d) == null) ? null : s0Var.j;
        v0 v0Var = this.j;
        c cVar = new c(v0Var.c, v0Var);
        if (file2 != null && !cVar.i.contains(file2)) {
            cVar.i.add(file2);
        }
        cVar.a(3000L);
        com.uc.webview.base.timing.d.a(1L, StartupTimingKeys.SDK_INIT_READY);
        com.uc.webview.internal.stats.j.a(false);
    }
}
