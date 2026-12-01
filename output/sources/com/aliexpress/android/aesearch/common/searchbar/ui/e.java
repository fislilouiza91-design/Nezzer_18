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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Handler f18862a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public l f18863b;

    public static void a(e this$0, CommonSearchBarViewModel$scheduleNextSwitch$1 commonSearchBarViewModel$scheduleNextSwitch$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1851993160")) {
            iSurgeon.surgeon$dispatch("-1851993160", new Object[]{this$0, commonSearchBarViewModel$scheduleNextSwitch$1});
            return;
        }
        i.f(this$0, "this$0");
        this$0.f18863b = null;
        commonSearchBarViewModel$scheduleNextSwitch$1.invoke();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272997850")) {
            iSurgeon.surgeon$dispatch("1272997850", new Object[]{this});
            return;
        }
        l lVar = this.f18863b;
        if (lVar != null) {
            this.f18862a.removeCallbacks(lVar);
        }
        this.f18863b = null;
    }

    public final void c(long j12, @NotNull CommonSearchBarViewModel$scheduleNextSwitch$1 commonSearchBarViewModel$scheduleNextSwitch$1) {
        int i12 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-614405906")) {
            iSurgeon.surgeon$dispatch("-614405906", new Object[]{this, Long.valueOf(j12), commonSearchBarViewModel$scheduleNextSwitch$1});
            return;
        }
        b();
        l lVar = new l(this, commonSearchBarViewModel$scheduleNextSwitch$1, i12);
        this.f18863b = lVar;
        this.f18862a.postDelayed(lVar, j12);
    }
}
