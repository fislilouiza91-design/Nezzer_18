package com.taobao.message.opensdk.widget.shimmer;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ShimmerLoadingAdapter extends RecyclerView.Adapter<ShimmerLoadingViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int mItemCount = 10;

    @LayoutRes
    private int mLayoutReference = -1;

    public int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1424674500") ? ((Integer) iSurgeon.surgeon$dispatch("-1424674500", new Object[]{this})).intValue() : this.mItemCount;
    }

    public void setLayoutReference(@LayoutRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049631571")) {
            iSurgeon.surgeon$dispatch("2049631571", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mLayoutReference = i;
        }
    }

    public void setMinItemCount(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85399852")) {
            iSurgeon.surgeon$dispatch("-85399852", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.mItemCount = i;
        }
    }

    public void onBindViewHolder(ShimmerLoadingViewHolder shimmerLoadingViewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "150333693")) {
            iSurgeon.surgeon$dispatch("150333693", new Object[]{this, shimmerLoadingViewHolder, Integer.valueOf(i)});
        } else {
            shimmerLoadingViewHolder.bind();
        }
    }

    public ShimmerLoadingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "304861593") ? (ShimmerLoadingViewHolder) iSurgeon.surgeon$dispatch("304861593", new Object[]{this, viewGroup, Integer.valueOf(i)}) : new ShimmerLoadingViewHolder(viewGroup, LayoutInflater.from(viewGroup.getContext()).inflate(this.mLayoutReference, viewGroup, false));
    }
}
