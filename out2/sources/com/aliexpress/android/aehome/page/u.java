package com.aliexpress.android.aehome.page;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u implements RecyclerView.OnChildAttachStateChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ NewHomeFragment a;

    public u(NewHomeFragment newHomeFragment) {
        this.a = newHomeFragment;
    }

    public final void onChildViewAttachedToWindow(@NotNull View view) {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "349851688")) {
            iSurgeon.surgeon$dispatch("349851688", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "v");
        ANCContainerView aNCContainerView = this.a.h;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String str = "attach pos=" + childViewHolder.getBindingAdapterPosition() + " vt=" + childViewHolder.getItemViewType() + " vhCls=" + childViewHolder.getClass().getName() + " viewHash=" + view.hashCode();
            StringBuilder sb = new StringBuilder("CrashHunt: ");
            sb.append("attach pos=" + childViewHolder.getBindingAdapterPosition() + " vt=" + childViewHolder.getItemViewType() + " vhCls=" + childViewHolder.getClass().getName() + " viewHash=" + view.hashCode());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    public final void onChildViewDetachedFromWindow(@NotNull View view) {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1323526821")) {
            iSurgeon.surgeon$dispatch("1323526821", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "v");
        ANCContainerView aNCContainerView = this.a.h;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String str = "detach pos=" + childViewHolder.getBindingAdapterPosition() + " vt=" + childViewHolder.getItemViewType() + " viewHash=" + view.hashCode();
            StringBuilder sb = new StringBuilder("CrashHunt: ");
            sb.append("detach pos=" + childViewHolder.getBindingAdapterPosition() + " vt=" + childViewHolder.getItemViewType() + " viewHash=" + view.hashCode());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }
}
