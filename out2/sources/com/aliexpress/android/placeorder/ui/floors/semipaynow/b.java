package com.aliexpress.android.placeorder.ui.floors.semipaynow;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.ui.h;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends h<SemiPayNowViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // st.a
    @NotNull
    public final ANCHolder<SemiPayNowViewModel> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1627972368")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1627972368", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559501, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new SemiPayNowHolder(viewB);
    }
}
