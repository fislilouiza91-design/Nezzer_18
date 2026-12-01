package com.uc.webview.internal.setup;

import android.content.Context;
import com.uc.webview.base.Log;
import com.uc.webview.base.timing.StartupTimingKeys;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ t b;

    public o(t tVar, boolean z) {
        this.b = tVar;
        this.a = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.uc.webview.internal.setup.t] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.uc.webview.internal.setup.t] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? E = this.b;
        boolean z = this.a;
        v0 v0VarA = E.a();
        Context context = v0VarA.c;
        try {
            s0 s0Var = E.d;
            if (s0Var == null || !s0Var.d) {
                if (z) {
                    Log.d(E.h(), "prepare to saveLRCI");
                    h0.a(context, E.d);
                }
            } else if (z) {
                E = E.e();
                if (E != 0) {
                    return;
                }
            } else {
                h0.a(context);
            }
        } catch (Throwable th) {
            Log.w(E.h(), "handleReuse failed", th);
        }
        new c(context, v0VarA).a(3000L);
        com.uc.webview.base.timing.d.a(1L, StartupTimingKeys.SDK_INIT_READY);
        com.uc.webview.internal.stats.j.a(false);
    }
}
