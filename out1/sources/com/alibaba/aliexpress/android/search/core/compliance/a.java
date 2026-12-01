package com.alibaba.aliexpress.android.search.core.compliance;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.h;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends h<d, RcmdBottomComplianceViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        RcmdBottomComplianceViewHolder rcmdBottomComplianceViewHolder = (RcmdBottomComplianceViewHolder) viewHolder;
        d dVar = (d) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012633312")) {
            iSurgeon.surgeon$dispatch("-2012633312", new Object[]{this, rcmdBottomComplianceViewHolder, dVar, Integer.valueOf(i10)});
            return;
        }
        i.f(rcmdBottomComplianceViewHolder, "holder");
        i.f(dVar, "item");
        rcmdBottomComplianceViewHolder.bind(dVar, i10, null);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1794349924")) {
            return (RcmdBottomComplianceViewHolder) iSurgeon.surgeon$dispatch("1794349924", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = layoutInflater.inflate(2131560586, viewGroup, false);
        i.e(viewInflate, "inflater.inflate(R.layou…ompliance, parent, false)");
        return new RcmdBottomComplianceViewHolder(viewInflate);
    }
}
