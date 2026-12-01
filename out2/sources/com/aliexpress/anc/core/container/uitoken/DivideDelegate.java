package com.aliexpress.anc.core.container.uitoken;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.anc.view.WrapperDivideLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import qt.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class DivideDelegate extends h<a, DivideHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/anc/core/container/uitoken/DivideDelegate$DivideHolder;", "Lcom/aliexpress/anc/adapter/base/AbstractANCViewHolder;", "anc-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class DivideHolder extends AbstractANCViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public DivideHolder() {
            throw null;
        }

        public final void S(@NotNull a aVar) {
            WrapperDivideLayout wrapperDivideLayout;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1937525911")) {
                iSurgeon.surgeon$dispatch("1937525911", new Object[]{this, aVar});
                return;
            }
            i.f(aVar, "model");
            if (aVar.N0()) {
                View view = ((RecyclerView.ViewHolder) this).itemView;
                wrapperDivideLayout = view instanceof WrapperDivideLayout ? (WrapperDivideLayout) view : null;
                if (wrapperDivideLayout == null) {
                    return;
                }
                wrapperDivideLayout.setDivide(aVar.O0());
                return;
            }
            View view2 = ((RecyclerView.ViewHolder) this).itemView;
            wrapperDivideLayout = view2 instanceof WrapperDivideLayout ? (WrapperDivideLayout) view2 : null;
            if (wrapperDivideLayout == null) {
                return;
            }
            wrapperDivideLayout.clearDivide();
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        DivideHolder divideHolder = (DivideHolder) viewHolder;
        a aVar = (a) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "965507309")) {
            iSurgeon.surgeon$dispatch("965507309", new Object[]{this, divideHolder, aVar, Integer.valueOf(i)});
            return;
        }
        i.f(divideHolder, "holder");
        i.f(aVar, "item");
        divideHolder.S(aVar);
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-860300364")) {
            return (DivideHolder) iSurgeon.surgeon$dispatch("-860300364", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        return new DivideHolder(new WrapperDivideLayout(context, null, 0, 6, null));
    }
}
