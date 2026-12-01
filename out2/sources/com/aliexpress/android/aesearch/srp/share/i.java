package com.aliexpress.android.aesearch.srp.share;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ p<Integer, Boolean, l> a;

    /* JADX WARN: Multi-variable type inference failed */
    public i(p<? super Integer, ? super Boolean, l> pVar) {
        this.a = pVar;
    }

    public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551089176")) {
            iSurgeon.surgeon$dispatch("-551089176", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            kotlin.jvm.internal.i.f(recyclerView, "view");
            this.a.invoke(Integer.valueOf(i2), Boolean.valueOf(!recyclerView.canScrollVertically(-1)));
        }
    }
}
