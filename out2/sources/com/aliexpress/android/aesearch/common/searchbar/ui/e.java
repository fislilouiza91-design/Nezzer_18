package com.aliexpress.android.aesearch.common.searchbar.ui;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.aliexpresshd.home.manager.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel$scheduleNextSwitch$1;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Handler a = new Handler(Looper.getMainLooper());

    @Nullable
    public l b;

    public static void a(e eVar, CommonSearchBarViewModel$scheduleNextSwitch$1 commonSearchBarViewModel$scheduleNextSwitch$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1851993160")) {
            iSurgeon.surgeon$dispatch("-1851993160", new Object[]{eVar, commonSearchBarViewModel$scheduleNextSwitch$1});
            return;
        }
        i.f(eVar, "this$0");
        eVar.b = null;
        commonSearchBarViewModel$scheduleNextSwitch$1.invoke();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272997850")) {
            iSurgeon.surgeon$dispatch("1272997850", new Object[]{this});
            return;
        }
        Runnable runnable = this.b;
        if (runnable != null) {
            this.a.removeCallbacks(runnable);
        }
        this.b = null;
    }

    public final void c(long j, @NotNull CommonSearchBarViewModel$scheduleNextSwitch$1 commonSearchBarViewModel$scheduleNextSwitch$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614405906")) {
            iSurgeon.surgeon$dispatch("-614405906", new Object[]{this, Long.valueOf(j), commonSearchBarViewModel$scheduleNextSwitch$1});
            return;
        }
        b();
        Runnable lVar = new l(this, commonSearchBarViewModel$scheduleNextSwitch$1, 1);
        this.b = lVar;
        this.a.postDelayed(lVar, j);
    }
}
