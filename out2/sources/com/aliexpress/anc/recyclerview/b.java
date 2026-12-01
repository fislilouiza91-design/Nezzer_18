package com.aliexpress.anc.recyclerview;

import android.annotation.SuppressLint;
import androidx.emoji2.text.flatbuffer.d;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wt.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.AdapterDataObserver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FooterHeaderHelper a;

    @Nullable
    public RecyclerView.Adapter<?> b;

    public b(@NotNull FooterHeaderHelper footerHeaderHelper) {
        i.f(footerHeaderHelper, "footerHelper");
        this.a = footerHeaderHelper;
    }

    public final int a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981589410")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1981589410", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        int iD = this.a.d() + i;
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final void b(@Nullable RecyclerView.Adapter<?> adapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814943396")) {
            iSurgeon.surgeon$dispatch("-814943396", new Object[]{this, adapter});
        } else {
            this.b = adapter;
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void onChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1506483284")) {
            iSurgeon.surgeon$dispatch("1506483284", new Object[]{this});
            return;
        }
        super.onChanged();
        h.a.b("DataObserver", "onChanged");
        RecyclerView.Adapter<?> adapter = this.b;
        if (adapter == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public final void onItemRangeChanged(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "419208568")) {
            iSurgeon.surgeon$dispatch("419208568", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        super.onItemRangeChanged(i, i2);
        int iA = a(i);
        h.a.b("DataObserver", d.a(iA, i2, "onItemRangeChanged: ", " / "));
        RecyclerView.Adapter<?> adapter = this.b;
        if (adapter == null) {
            return;
        }
        adapter.notifyItemRangeChanged(iA, i2);
    }

    public final void onItemRangeInserted(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142062522")) {
            iSurgeon.surgeon$dispatch("-1142062522", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        super.onItemRangeInserted(i, i2);
        int iA = a(i);
        h.a.b("DataObserver", d.a(iA, i2, "onItemRangeInserted: ", " / "));
        RecyclerView.Adapter<?> adapter = this.b;
        if (adapter == null) {
            return;
        }
        adapter.notifyItemRangeInserted(iA, i2);
    }

    public final void onItemRangeMoved(int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373947510")) {
            iSurgeon.surgeon$dispatch("-373947510", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        super.onItemRangeMoved(i, i2, i3);
        int iA = a(i);
        int iA2 = a(i2);
        h.a.b("DataObserver", d.a(iA, iA2, "onItemRangeMoved: ", " / "));
        RecyclerView.Adapter<?> adapter = this.b;
        if (adapter == null) {
            return;
        }
        adapter.notifyItemMoved(iA, iA2);
    }

    public final void onItemRangeRemoved(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-341929140")) {
            iSurgeon.surgeon$dispatch("-341929140", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        super.onItemRangeRemoved(i, i2);
        int iA = a(i);
        h.a.b("DataObserver", d.a(iA, i2, "onItemRangeRemoved: ", " / "));
        RecyclerView.Adapter<?> adapter = this.b;
        if (adapter == null) {
            return;
        }
        adapter.notifyItemRangeRemoved(iA, i2);
    }
}
