package com.uc.webview.internal.setup;

import com.uc.webview.base.Log;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a1 extends com.uc.webview.base.task.i {
    public final /* synthetic */ File f;
    public final /* synthetic */ File g;
    public final /* synthetic */ int h;
    public final /* synthetic */ e1 i;

    public a1(e1 e1Var, File file, File file2, int i) {
        this.i = e1Var;
        this.f = file;
        this.g = file2;
        this.h = i;
    }

    @Override // com.uc.webview.base.task.i
    public final void b() {
        e1 e1Var = this.i;
        File file = this.f;
        File file2 = this.g;
        int i = this.h;
        if (!e1Var.b.a(128)) {
            Log.w("Setup.ctrl", "getCoreCL maybe error because of not inited", new Throwable());
        }
        e1Var.a(file, file2, i, (ClassLoader) e1Var.c.b.get());
    }

    @Override // com.uc.webview.base.task.i
    public final String c() {
        return "Setup.ctrl.vfLib";
    }

    @Override // com.uc.webview.base.task.i, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        return call();
    }
}
