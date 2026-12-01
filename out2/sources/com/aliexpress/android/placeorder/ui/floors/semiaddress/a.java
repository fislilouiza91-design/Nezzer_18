package com.aliexpress.android.placeorder.ui.floors.semiaddress;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.ui.h;
import com.aliexpress.android.placeorder.usecase.floors.k;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends h<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final k a = new k();

    @Override // st.a
    @NotNull
    public final ANCHolder<c> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1090655104")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1090655104", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559277, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new SemiAddressHolder(viewB, this.a);
    }
}
