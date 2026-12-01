package com.aliexpress.android.placeorder.ui.floors.semitotal;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends com.aliexpress.android.placeorder.ui.h<h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashSet a = new LinkedHashSet();

    @Override // st.a
    @NotNull
    public final ANCHolder<h> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598090442")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("1598090442", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559278, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new SemiOrderTotalHolder(viewB, this.a);
    }
}
