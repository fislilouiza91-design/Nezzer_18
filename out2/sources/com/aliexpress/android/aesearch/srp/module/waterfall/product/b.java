package com.aliexpress.android.aesearch.srp.module.waterfall.product;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.floor.product.d;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends com.aliexpress.android.aesearch.common.floor.product.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aesearch.common.floor.product.b
    @NotNull
    public ANCHolder<d> s(@NotNull FrameLayout frameLayout, @Nullable RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-41528793")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-41528793", new Object[]{this, frameLayout, recyclerView});
        }
        x0 x0VarU = u();
        com.aliexpress.android.aesearch.common.floor.product.a aVarT = t();
        i.f(aVarT, "callbacks");
        return new SrpItemAHEFloorHolder(frameLayout, x0VarU, recyclerView, aVarT);
    }
}
