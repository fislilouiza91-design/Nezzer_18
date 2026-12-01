package com.aliexpress.android.aesearch.common.floor.product;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends st.a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    @NotNull
    public a b = new a(null, null, null, null, null, null, null, null, null, null, null, null, 4095);

    public b(@Nullable x0 x0Var) {
        this.a = x0Var;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<d> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-154060359")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-154060359", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return s(frameLayout, viewGroup instanceof RecyclerView ? (RecyclerView) viewGroup : null);
    }

    @NotNull
    public ANCHolder<d> s(@NotNull FrameLayout frameLayout, @Nullable RecyclerView recyclerView) {
        throw null;
    }

    @NotNull
    public final a t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1854065387") ? (a) iSurgeon.surgeon$dispatch("-1854065387", new Object[]{this}) : this.b;
    }

    @Nullable
    public final x0 u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "928870440") ? (x0) iSurgeon.surgeon$dispatch("928870440", new Object[]{this}) : this.a;
    }

    public final void v(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1763180151")) {
            iSurgeon.surgeon$dispatch("1763180151", new Object[]{this, aVar});
        } else {
            this.b = aVar;
        }
    }
}
