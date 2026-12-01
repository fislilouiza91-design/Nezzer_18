package com.aliexpress.android.aesearch.recommend.common.testhost;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CommonRecommendTestHostFragment a;

    public d(CommonRecommendTestHostFragment commonRecommendTestHostFragment) {
        this.a = commonRecommendTestHostFragment;
    }

    public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445506255")) {
            iSurgeon.surgeon$dispatch("-1445506255", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            i.f(recyclerView, "recyclerView");
            this.a.K2();
        }
    }
}
