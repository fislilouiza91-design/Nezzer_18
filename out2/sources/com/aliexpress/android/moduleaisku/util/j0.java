package com.aliexpress.android.moduleaisku.util;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j0 extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ DetailLayoutStateTracker a;

    public j0(DetailLayoutStateTracker detailLayoutStateTracker) {
        this.a = detailLayoutStateTracker;
    }

    public final void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393279606")) {
            iSurgeon.surgeon$dispatch("-393279606", new Object[]{this, recyclerView, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
        DetailLayoutStateTracker detailLayoutStateTracker = this.a;
        if (i == 0) {
            DetailLayoutStateTracker.i(detailLayoutStateTracker);
        } else {
            if (i != 1) {
                return;
            }
            detailLayoutStateTracker.p++;
            detailLayoutStateTracker.y = false;
        }
    }

    public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302738773")) {
            iSurgeon.surgeon$dispatch("302738773", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
        if (i == 0 && i2 == 0) {
            return;
        }
        DetailLayoutStateTracker detailLayoutStateTracker = this.a;
        detailLayoutStateTracker.y = true;
        detailLayoutStateTracker.p++;
    }
}
