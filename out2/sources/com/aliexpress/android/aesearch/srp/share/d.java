package com.aliexpress.android.aesearch.srp.share;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import java.util.List;
import kotlin.collections.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    public final void a(@NotNull pt.b<IAncItemModel> bVar, @NotNull List<? extends IAncItemModel> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324740854")) {
            iSurgeon.surgeon$dispatch("1324740854", new Object[]{this, bVar, list, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "source");
        kotlin.jvm.internal.i.f(list, "floors");
        bVar.D(q.b(list));
        bVar.A(z);
    }

    public final void b(@NotNull o10.a aVar, @NotNull LoadMoreState loadMoreState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1267434319")) {
            iSurgeon.surgeon$dispatch("-1267434319", new Object[]{this, aVar, loadMoreState});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "provider");
        kotlin.jvm.internal.i.f(loadMoreState, "state");
        aVar.b(loadMoreState, null);
    }
}
