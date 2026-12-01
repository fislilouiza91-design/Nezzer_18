package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Handler a;

    public a1(@NotNull Handler handler) {
        this.a = handler;
    }

    public final void a(@NotNull Runnable runnable, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1135810637")) {
            iSurgeon.surgeon$dispatch("-1135810637", new Object[]{this, runnable, Long.valueOf(j)});
        } else {
            this.a.postDelayed(runnable, j);
        }
    }

    public final void b(@NotNull Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253936087")) {
            iSurgeon.surgeon$dispatch("-1253936087", new Object[]{this, runnable});
        } else {
            kotlin.jvm.internal.i.f(runnable, "runnable");
            this.a.removeCallbacks(runnable);
        }
    }
}
