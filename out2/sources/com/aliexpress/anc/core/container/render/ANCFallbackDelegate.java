package com.aliexpress.anc.core.container.render;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import dt.a;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ANCFallbackDelegate extends h<IAncItemModel, ANCFallbackHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public boolean b;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/anc/core/container/render/ANCFallbackDelegate$ANCFallbackHolder;", "Lcom/aliexpress/anc/adapter/base/AbstractANCViewHolder;", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class ANCFallbackHolder extends AbstractANCViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
        public final void bind(@Nullable a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "341583051")) {
                iSurgeon.surgeon$dispatch("341583051", new Object[]{this, aVar});
            }
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final int getSubViewType(Object obj) {
        IAncItemModel iAncItemModel = (IAncItemModel) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336519793")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1336519793", new Object[]{this, iAncItemModel})).intValue();
        }
        i.f(iAncItemModel, "item");
        int i = this.a + 1;
        this.a = i;
        return i;
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        ANCFallbackHolder aNCFallbackHolder = (ANCFallbackHolder) viewHolder;
        IAncItemModel iAncItemModel = (IAncItemModel) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "710551830")) {
            iSurgeon.surgeon$dispatch("710551830", new Object[]{this, aNCFallbackHolder, iAncItemModel, Integer.valueOf(i)});
            return;
        }
        i.f(aNCFallbackHolder, "holder");
        i.f(iAncItemModel, "item");
        aNCFallbackHolder.bind(iAncItemModel);
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966829535")) {
            return (ANCFallbackHolder) iSurgeon.surgeon$dispatch("1966829535", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(context).inflate(this.b ? 2131558758 : 2131558759, viewGroup, false);
        i.e(viewInflate, "itemView");
        return new ANCFallbackHolder(viewInflate);
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1684825658")) {
            iSurgeon.surgeon$dispatch("-1684825658", new Object[]{this, Boolean.TRUE});
        } else {
            this.b = true;
        }
    }
}
