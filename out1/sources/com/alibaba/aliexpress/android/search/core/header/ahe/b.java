package com.alibaba.aliexpress.android.search.core.header.ahe;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.h;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends h<d, AncAHEViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        AncAHEViewHolder ancAHEViewHolder = (AncAHEViewHolder) viewHolder;
        d dVar = (d) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-999297263")) {
            iSurgeon.surgeon$dispatch("-999297263", new Object[]{this, ancAHEViewHolder, dVar, Integer.valueOf(i10)});
            return;
        }
        i.f(ancAHEViewHolder, "holder");
        i.f(dVar, "item");
        if (ancAHEViewHolder.S() instanceof AncAHEView) {
            ((AncAHEView) ancAHEViewHolder.S()).j(dVar.O0());
            ancAHEViewHolder.S().d(dVar);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1859759635")) {
            return (AncAHEViewHolder) iSurgeon.surgeon$dispatch("1859759635", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        Context context2 = viewGroup.getContext();
        i.e(context2, "parent.context");
        return new AncAHEViewHolder(new AncAHEView(context2, viewGroup));
    }
}
