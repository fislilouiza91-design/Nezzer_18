package com.uc.webview.internal.setup;

import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c1 {
    public final AtomicReference a = new AtomicReference(null);
    public final AtomicReference b = new AtomicReference(e1.class.getClassLoader());
    public final /* synthetic */ e1 c;

    public c1(e1 e1Var) {
        this.c = e1Var;
    }

    public final s0 a(v0 v0Var, t tVar) {
        if (((s0) this.a.get()) != null) {
            ErrorCode.REPEAT_INITIALIZATION.report();
        }
        u0 u0Var = new u0(v0Var, tVar, false);
        this.a.set(u0Var.c);
        Log.d("Setup.ctrl", "createRunningCore reason:" + u0Var.d + ", RCI: " + ((s0) this.a.get()).b());
        return (s0) this.a.get();
    }

    public final boolean a() {
        s0 s0Var = (s0) this.a.get();
        if (s0Var != null) {
            return s0Var.v;
        }
        return false;
    }
}
