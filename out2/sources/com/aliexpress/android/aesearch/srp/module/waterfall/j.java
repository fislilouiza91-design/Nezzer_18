package com.aliexpress.android.aesearch.srp.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends pt.b<IAncItemModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ItemListModule$source$1 x;

    public j(@NotNull ItemListModule$source$1 itemListModule$source$1) {
        this.x = itemListModule$source$1;
        A(false);
    }

    @Override // pt.e, pt.g
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142582256")) {
            iSurgeon.surgeon$dispatch("-1142582256", new Object[]{this});
        } else {
            super.a();
            invoke();
        }
    }
}
