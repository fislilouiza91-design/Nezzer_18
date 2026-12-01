package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n extends pt.b<IAncItemModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CategoryFeedFragment$source$1 x;

    @Nullable
    public final CategoryFeedFragment$source$2 y;

    public n(@NotNull CategoryFeedFragment$source$1 categoryFeedFragment$source$1, @Nullable CategoryFeedFragment$source$2 categoryFeedFragment$source$2) {
        this.x = categoryFeedFragment$source$1;
        this.y = categoryFeedFragment$source$2;
        A(false);
        y(true);
    }

    public final void L(@NotNull com.alibaba.arch.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761225260")) {
            iSurgeon.surgeon$dispatch("-761225260", new Object[]{this, hVar});
        } else {
            kotlin.jvm.internal.i.f(hVar, "state");
            E(hVar);
        }
    }

    @Override // pt.e, pt.g
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463783703")) {
            iSurgeon.surgeon$dispatch("1463783703", new Object[]{this});
        } else {
            super.a();
            this.x.invoke();
        }
    }

    @Override // pt.e, pt.g
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "810253885")) {
            iSurgeon.surgeon$dispatch("810253885", new Object[]{this});
            return;
        }
        super.e();
        CategoryFeedFragment$source$2 categoryFeedFragment$source$2 = this.y;
        if (categoryFeedFragment$source$2 != null) {
            categoryFeedFragment$source$2.invoke();
        }
    }
}
