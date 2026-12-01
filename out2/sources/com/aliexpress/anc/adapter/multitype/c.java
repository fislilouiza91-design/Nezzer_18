package com.aliexpress.anc.adapter.multitype;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\r\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u0011J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u000bH$¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0013\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00182\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b#\u0010\u001fJ\u0017\u0010$\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b$\u0010\u001fJ\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00152\u0006\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00028\u0001H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00152\u0006\u0010(\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010\u001fJ\u0017\u0010,\u001a\u00020\u00152\u0006\u0010(\u001a\u00028\u0001H\u0016¢\u0006\u0004\b,\u0010\u001fJ!\u0010.\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010-\u001a\u00028\u0000H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00152\u0006\u0010(\u001a\u00028\u0001H\u0016¢\u0006\u0004\b0\u0010\u001fJ\u0017\u00101\u001a\u00020\u00152\u0006\u0010(\u001a\u00028\u0001H\u0016¢\u0006\u0004\b1\u0010\u001fR*\u00103\u001a\u0004\u0018\u0001028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b3\u00104\u0012\u0004\b9\u0010\u0006\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0011\u0010I\u001a\u0002028F¢\u0006\u0006\u001a\u0004\bH\u00106¨\u0006J"}, d2 = {"Lcom/aliexpress/anc/adapter/multitype/c;", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "parent", InitSecurityBridge.BLANK_STRING, "subViewType", "onCreateViewHolder", "(Landroid/content/Context;Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/LayoutInflater;", "inflater", "(Landroid/content/Context;Landroid/view/LayoutInflater;Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "item", "position", "Lkotlin/l;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/lang/Object;I)V", InitSecurityBridge.BLANK_STRING, "payloads", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/lang/Object;Ljava/util/List;I)V", InitSecurityBridge.BLANK_STRING, "getItemId", "(Ljava/lang/Object;)J", "onViewRecycled", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", InitSecurityBridge.BLANK_STRING, "onFailedToRecycleView", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "onViewAttachedToWindow", "onViewDetachedFromWindow", "getSubViewType", "(Ljava/lang/Object;)I", "show", "vh", "onVisibleChanged", "(ZLandroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "onViewWillAppear", "onViewWillDisappear", AHEWrapperView.DATA, "preInitHolder", "(Landroid/view/ViewGroup;Ljava/lang/Object;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onStickyVHAttached", "onStickyVHDetached", "Lct/b;", "_adapter", "Lct/b;", "get_adapter$anc_recyclerview_release", "()Lct/b;", "set_adapter$anc_recyclerview_release", "(Lct/b;)V", "get_adapter$anc_recyclerview_release$annotations", "Landroidx/lifecycle/x;", "lifecycleOwner", "Landroidx/lifecycle/x;", "getLifecycleOwner", "()Landroidx/lifecycle/x;", "setLifecycleOwner", "(Landroidx/lifecycle/x;)V", "Let/b;", "ancViewPool", "Let/b;", "getAncViewPool", "()Let/b;", "setAncViewPool", "(Let/b;)V", "getAdapter", "adapter", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class c<T, VH extends RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private ct.b _adapter;

    @Nullable
    private et.b ancViewPool;

    @Nullable
    private x lifecycleOwner;

    public static /* synthetic */ void get_adapter$anc_recyclerview_release$annotations() {
    }

    @NotNull
    public final ct.b getAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-665707750")) {
            return (ct.b) iSurgeon.surgeon$dispatch("-665707750", new Object[]{this});
        }
        ct.b bVar = this._adapter;
        if (bVar != null) {
            i.c(bVar);
            return bVar;
        }
        throw new IllegalStateException("This " + this + " has not been attached to MultiTypeAdapter yet. You should not call the method before registering the delegate.");
    }

    @Nullable
    public final et.b getAncViewPool() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-917191814") ? (et.b) iSurgeon.surgeon$dispatch("-917191814", new Object[]{this}) : this.ancViewPool;
    }

    public long getItemId(T item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1757285392")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1757285392", new Object[]{this, item})).longValue();
        }
        return -1L;
    }

    @Nullable
    public final x getLifecycleOwner() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-328525534") ? (x) iSurgeon.surgeon$dispatch("-328525534", new Object[]{this}) : this.lifecycleOwner;
    }

    public int getSubViewType(T item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1492487276")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1492487276", new Object[]{this, item})).intValue();
        }
        return -1;
    }

    @Nullable
    public final ct.b get_adapter$anc_recyclerview_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1769908416") ? (ct.b) iSurgeon.surgeon$dispatch("-1769908416", new Object[]{this}) : this._adapter;
    }

    public abstract void onBindViewHolder(@NotNull VH holder, T item, int position);

    public void onBindViewHolder(@NotNull VH holder, T item, @NotNull List<? extends Object> payloads, int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910400665")) {
            iSurgeon.surgeon$dispatch("1910400665", new Object[]{this, holder, item, payloads, Integer.valueOf(position)});
            return;
        }
        i.f(holder, "holder");
        i.f(payloads, "payloads");
        onBindViewHolder(holder, item, position);
    }

    @NotNull
    public abstract VH onCreateViewHolder(@NotNull Context context, @NotNull LayoutInflater inflater, @NotNull ViewGroup parent, int subViewType);

    @NotNull
    public final VH onCreateViewHolder(@NotNull Context context, @NotNull ViewGroup parent, int subViewType) {
        x lifecycleOwner;
        Lifecycle lifecycle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1679145596")) {
            return (VH) iSurgeon.surgeon$dispatch("-1679145596", new Object[]{this, context, parent, Integer.valueOf(subViewType)});
        }
        i.f(context, "context");
        i.f(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        i.e(layoutInflaterFrom, "from(context)");
        AbstractANCViewHolder abstractANCViewHolder = (VH) onCreateViewHolder(context, layoutInflaterFrom, parent, subViewType);
        AbstractANCViewHolder abstractANCViewHolder2 = abstractANCViewHolder instanceof AbstractANCViewHolder ? abstractANCViewHolder : null;
        if (abstractANCViewHolder2 == null || (lifecycleOwner = getLifecycleOwner()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return abstractANCViewHolder;
        }
        lifecycle.a(abstractANCViewHolder2);
        return abstractANCViewHolder;
    }

    public boolean onFailedToRecycleView(@NotNull VH holder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037200469")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1037200469", new Object[]{this, holder})).booleanValue();
        }
        i.f(holder, "holder");
        return false;
    }

    public void onStickyVHAttached(@NotNull VH vh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72619924")) {
            iSurgeon.surgeon$dispatch("-72619924", new Object[]{this, vh});
        } else {
            i.f(vh, "vh");
        }
    }

    public void onStickyVHDetached(@NotNull VH vh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101024350")) {
            iSurgeon.surgeon$dispatch("2101024350", new Object[]{this, vh});
        } else {
            i.f(vh, "vh");
        }
    }

    public void onViewAttachedToWindow(@NotNull VH holder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "439551319")) {
            iSurgeon.surgeon$dispatch("439551319", new Object[]{this, holder});
        } else {
            i.f(holder, "holder");
        }
    }

    public void onViewDetachedFromWindow(@NotNull VH holder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715690630")) {
            iSurgeon.surgeon$dispatch("-1715690630", new Object[]{this, holder});
        } else {
            i.f(holder, "holder");
        }
    }

    public void onViewRecycled(@NotNull VH holder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-86376331")) {
            iSurgeon.surgeon$dispatch("-86376331", new Object[]{this, holder});
        } else {
            i.f(holder, "holder");
        }
    }

    public void onViewWillAppear(@NotNull VH vh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618363423")) {
            iSurgeon.surgeon$dispatch("618363423", new Object[]{this, vh});
        } else {
            i.f(vh, "vh");
        }
    }

    public void onViewWillDisappear(@NotNull VH vh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207062405")) {
            iSurgeon.surgeon$dispatch("-1207062405", new Object[]{this, vh});
        } else {
            i.f(vh, "vh");
        }
    }

    public void onVisibleChanged(boolean show, @NotNull VH vh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1003425229")) {
            iSurgeon.surgeon$dispatch("-1003425229", new Object[]{this, Boolean.valueOf(show), vh});
        } else {
            i.f(vh, "vh");
        }
    }

    @Nullable
    public VH preInitHolder(@NotNull ViewGroup parent, T data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2104314362")) {
            return (VH) iSurgeon.surgeon$dispatch("2104314362", new Object[]{this, parent, data});
        }
        i.f(parent, "parent");
        return null;
    }

    public final void setAncViewPool(@Nullable et.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "929422484")) {
            iSurgeon.surgeon$dispatch("929422484", new Object[]{this, bVar});
        } else {
            this.ancViewPool = bVar;
        }
    }

    public final void setLifecycleOwner(@Nullable x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1766758316")) {
            iSurgeon.surgeon$dispatch("-1766758316", new Object[]{this, xVar});
        } else {
            this.lifecycleOwner = xVar;
        }
    }

    public final void set_adapter$anc_recyclerview_release(@Nullable ct.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1131082498")) {
            iSurgeon.surgeon$dispatch("-1131082498", new Object[]{this, bVar});
        } else {
            this._adapter = bVar;
        }
    }
}
