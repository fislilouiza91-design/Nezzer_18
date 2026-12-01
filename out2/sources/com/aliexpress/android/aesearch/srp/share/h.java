package com.aliexpress.android.aesearch.srp.share;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends pt.b<IAncItemModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchListView$source$1 x;

    @NotNull
    public final kv1.a<l> y;

    public h(@NotNull SearchListView$source$1 searchListView$source$1, @NotNull kv1.a aVar) {
        kotlin.jvm.internal.i.f(aVar, "onLoadMoreTriggered");
        this.x = searchListView$source$1;
        this.y = aVar;
        A(false);
    }

    @Override // pt.e, pt.g
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272323352")) {
            iSurgeon.surgeon$dispatch("-1272323352", new Object[]{this});
            return;
        }
        super.a();
        if (((Boolean) invoke()).booleanValue()) {
            this.y.invoke();
        }
    }
}
