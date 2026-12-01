package com.taobao.message.opensdk.widget.shimmer;

import ag0.i;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ShimmerLoadingViewHolder extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public ShimmerLoadingViewHolder(ViewGroup viewGroup, View view) {
        super(i.a(viewGroup, 2131560984, viewGroup, false));
        ((ShimmerLayout) ((RecyclerView.ViewHolder) this).itemView).addView(view);
    }

    public void bind() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2006541724")) {
            iSurgeon.surgeon$dispatch("2006541724", new Object[]{this});
        } else {
            ((ShimmerLayout) ((RecyclerView.ViewHolder) this).itemView).startShimmerAnimation();
        }
    }
}
