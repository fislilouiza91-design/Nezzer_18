package com.aliexpress.android.aehome.page;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ NewHomeFragment a;

    public t(NewHomeFragment newHomeFragment) {
        this.a = newHomeFragment;
    }

    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576926224")) {
            iSurgeon.surgeon$dispatch("-1576926224", new Object[]{this, recyclerView, Integer.valueOf(i)});
        } else {
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            NewHomeFragment.Q2(this.a, recyclerView, i);
        }
    }

    public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549075409")) {
            iSurgeon.surgeon$dispatch("-549075409", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
            NewHomeFragment.R2(this.a, recyclerView, i, i2);
        }
    }
}
