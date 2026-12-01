package com.aliexpress.anc.core.container;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.view.ParentRecyclerView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements RecyclerView.OnChildAttachStateChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ANCContainerView a;

    public k(ANCContainerView aNCContainerView) {
        this.a = aNCContainerView;
    }

    public static void a(ANCContainerView aNCContainerView, AbstractANCViewHolder abstractANCViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "665402851")) {
            iSurgeon.surgeon$dispatch("665402851", new Object[]{aNCContainerView, abstractANCViewHolder});
        } else {
            ANCAdapterHelper.c(aNCContainerView.K, abstractANCViewHolder, aNCContainerView.R.a(abstractANCViewHolder), 4);
        }
    }

    public final void onChildViewAttachedToWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285277933")) {
            iSurgeon.surgeon$dispatch("1285277933", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        ANCContainerView aNCContainerView = this.a;
        ParentRecyclerView parentRecyclerView = aNCContainerView.E;
        kotlin.jvm.internal.i.c(parentRecyclerView);
        RecyclerView.ViewHolder childViewHolder = parentRecyclerView.getChildViewHolder(view);
        AbstractANCViewHolder abstractANCViewHolder = childViewHolder instanceof AbstractANCViewHolder ? (AbstractANCViewHolder) childViewHolder : null;
        if (abstractANCViewHolder == null) {
            return;
        }
        aNCContainerView.K.k(abstractANCViewHolder);
        ((RecyclerView.ViewHolder) abstractANCViewHolder).itemView.post(new j(aNCContainerView, abstractANCViewHolder, 0));
        aNCContainerView.R.f(abstractANCViewHolder);
    }

    public final void onChildViewDetachedFromWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674983894")) {
            iSurgeon.surgeon$dispatch("-1674983894", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        ANCContainerView aNCContainerView = this.a;
        ParentRecyclerView parentRecyclerView = aNCContainerView.E;
        kotlin.jvm.internal.i.c(parentRecyclerView);
        RecyclerView.ViewHolder childViewHolder = parentRecyclerView.getChildViewHolder(view);
        AbstractANCViewHolder abstractANCViewHolder = childViewHolder instanceof AbstractANCViewHolder ? (AbstractANCViewHolder) childViewHolder : null;
        if (abstractANCViewHolder == null) {
            return;
        }
        aNCContainerView.K.l(abstractANCViewHolder);
        aNCContainerView.K.d(abstractANCViewHolder);
        aNCContainerView.R.b(abstractANCViewHolder);
    }
}
