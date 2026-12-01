package com.aliexpress.android.aesearch.recommend.common.testhost;

import com.alibaba.arch.h;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends pt.b<IAncItemModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CommonRecommendTestHostFragment$source$1 x;

    @NotNull
    public final CommonRecommendTestHostFragment$source$2 y;

    public e(@NotNull CommonRecommendTestHostFragment$source$1 commonRecommendTestHostFragment$source$1, @NotNull CommonRecommendTestHostFragment$source$2 commonRecommendTestHostFragment$source$2) {
        this.x = commonRecommendTestHostFragment$source$1;
        this.y = commonRecommendTestHostFragment$source$2;
        A(false);
        y(true);
    }

    public final void L(@NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943858705")) {
            iSurgeon.surgeon$dispatch("1943858705", new Object[]{this, hVar});
        } else {
            i.f(hVar, "state");
            E(hVar);
        }
    }

    @Override // pt.e, pt.g
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1164214278")) {
            iSurgeon.surgeon$dispatch("-1164214278", new Object[]{this});
        } else {
            super.a();
            invoke();
        }
    }

    @Override // pt.e, pt.g
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045466886")) {
            iSurgeon.surgeon$dispatch("-2045466886", new Object[]{this});
        } else {
            super.e();
            invoke();
        }
    }
}
