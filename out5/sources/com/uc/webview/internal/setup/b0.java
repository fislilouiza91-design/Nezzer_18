package com.uc.webview.internal.setup;

import android.content.Context;
import android.text.TextUtils;
import com.uc.webview.base.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ s0 b;

    public b0(Context context, s0 s0Var) {
        this.a = context;
        this.b = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.uc.webview.base.io.d dVar;
        g0 g0Var = new g0(this.a);
        String string = new e0(this.b).toString();
        AtomicInteger atomicInteger = g0.c;
        synchronized (atomicInteger) {
            try {
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                if (string.hashCode() == atomicInteger.get()) {
                    return;
                }
                try {
                    File file = g0Var.a;
                    dVar = new com.uc.webview.base.io.d(file, 10240L, new com.uc.webview.base.io.a());
                    try {
                        if (dVar.f == null) {
                            dVar.f = new com.uc.webview.base.io.c(dVar, file, false);
                        }
                        dVar.f.a(dVar.d != null ? com.uc.webview.base.b.b(string) : string);
                        Log.i("LRCI", "save:".concat(string));
                        dVar.a();
                    } catch (Throwable th) {
                        th = th;
                        try {
                            Log.w("LRCI", "save failed:", th);
                            if (dVar != null) {
                                dVar.a();
                            }
                        } catch (Throwable th2) {
                            if (dVar != null) {
                                dVar.a();
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dVar = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
