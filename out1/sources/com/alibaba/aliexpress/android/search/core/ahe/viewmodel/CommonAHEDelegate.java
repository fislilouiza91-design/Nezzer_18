package com.alibaba.aliexpress.android.search.core.ahe.viewmodel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.core.ahe.common.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import w8.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class CommonAHEDelegate extends h<b, CommonAHEViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/ahe/viewmodel/CommonAHEDelegate$CommonAHEViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class CommonAHEViewHolder extends BaseViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final c f6939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6940b;

        public CommonAHEViewHolder(@NotNull c cVar) {
            super(cVar.getView());
            this.f6939a = cVar;
        }

        @NotNull
        public final c9.b<b> S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1128827297") ? (c9.b) iSurgeon.surgeon$dispatch("1128827297", new Object[]{this}) : this.f6939a;
        }

        public final boolean isStaggered() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-77940095") ? ((Boolean) iSurgeon.surgeon$dispatch("-77940095", new Object[]{this})).booleanValue() : this.f6940b;
        }

        public final void setStaggered(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2140912275")) {
                iSurgeon.surgeon$dispatch("2140912275", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f6940b = z10;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        CommonAHEViewHolder commonAHEViewHolder = (CommonAHEViewHolder) viewHolder;
        b bVar = (b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837136182")) {
            iSurgeon.surgeon$dispatch("-1837136182", new Object[]{this, commonAHEViewHolder, bVar, Integer.valueOf(i10)});
            return;
        }
        i.f(commonAHEViewHolder, "holder");
        i.f(bVar, "item");
        if (commonAHEViewHolder.S() instanceof c) {
            commonAHEViewHolder.S().d(bVar);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1249728637")) {
            return (CommonAHEViewHolder) iSurgeon.surgeon$dispatch("-1249728637", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        Context context2 = viewGroup.getContext();
        i.e(context2, "parent.context");
        return new CommonAHEViewHolder(new c(context2, viewGroup));
    }
}
