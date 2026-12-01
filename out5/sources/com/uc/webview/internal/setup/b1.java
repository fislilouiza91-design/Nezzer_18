package com.uc.webview.internal.setup;

import android.os.SystemClock;
import com.uc.webview.base.ErrorCode;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b1 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ c1 b;

    public b1(c1 c1Var, long j) {
        this.b = c1Var;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0 s0VarB;
        Log.i("Setup.ctrl", "longTaskCheck mStatus:" + this.b.c.b.c.get());
        if (this.b.c.b.a(4096) || this.b.c.b.a(8192) || (s0VarB = this.b.c.b()) == null || s0VarB.f) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.a;
        if (jElapsedRealtime < 180000) {
            return;
        }
        Log.e("Setup.ctrl", "longInitTaskTimeout span:" + jElapsedRealtime);
        u uVar = !GlobalSettings.getBoolValue(96) ? null : new u();
        if (uVar != null) {
            uVar.h = s0VarB;
            uVar.i = ErrorCode.LONG_INITIALIZATION_AND_NO_RESPONSE.get();
            uVar.a(1000L);
        }
    }
}
