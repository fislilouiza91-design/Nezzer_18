package com.aliexpress.anc.adapter.multitype;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\u000e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/anc/adapter/multitype/h;", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Lcom/aliexpress/anc/adapter/multitype/c;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", AHEWrapperView.DATA, "preInitHolder", "(Landroid/view/ViewGroup;Ljava/lang/Object;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getInitialedHolder", "()Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", InitSecurityBridge.BLANK_STRING, "canUseInitHolder", "Z", "initHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "openPreInit", "getOpenPreInit", "()Z", "setOpenPreInit", "(Z)V", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class h<T, VH extends RecyclerView.ViewHolder> extends c<T, VH> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private boolean canUseInitHolder;

    @Nullable
    private VH initHolder;
    private boolean openPreInit;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: preInitHolder$lambda-0, reason: not valid java name */
    public static final void m66preInitHolder$lambda0(h hVar, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463331685")) {
            iSurgeon.surgeon$dispatch("1463331685", new Object[]{hVar, obj});
            return;
        }
        i.f(hVar, "this$0");
        VH vh = hVar.initHolder;
        i.c(vh);
        hVar.onBindViewHolder(vh, obj, -1);
    }

    @Nullable
    public final VH getInitialedHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "636723558")) {
            return (VH) iSurgeon.surgeon$dispatch("636723558", new Object[]{this});
        }
        if (!getOpenPreInit() || !this.canUseInitHolder) {
            return null;
        }
        this.canUseInitHolder = false;
        return this.initHolder;
    }

    public boolean getOpenPreInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2129174754") ? ((Boolean) iSurgeon.surgeon$dispatch("-2129174754", new Object[]{this})).booleanValue() : this.openPreInit;
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    @Nullable
    public VH preInitHolder(@NotNull ViewGroup parent, T data) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441766913")) {
            return (VH) iSurgeon.surgeon$dispatch("441766913", new Object[]{this, parent, data});
        }
        i.f(parent, "parent");
        if (!getOpenPreInit()) {
            return null;
        }
        Context context = parent.getContext();
        i.e(context, "parent.context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        i.e(layoutInflaterFrom, "from(parent.context)");
        this.initHolder = onCreateViewHolder(context, layoutInflaterFrom, parent, 0);
        parent.post(new g(this, data, i));
        this.canUseInitHolder = true;
        return this.initHolder;
    }

    public void setOpenPreInit(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659828626")) {
            iSurgeon.surgeon$dispatch("-659828626", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.openPreInit = z;
        }
    }
}
