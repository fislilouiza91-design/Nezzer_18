package com.aliexpress.anc.adapter.base;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.BaseAdapter;
import com.aliexpress.anc.adapter.multitype.c;
import com.aliexpress.anc.recyclerview.WrapperAdapter;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import dt.a;
import et.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u0013J\u000f\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$R$\u0010&\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R0\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010$R\"\u00108\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b8\u0010\u001e\"\u0004\b:\u0010\u001a¨\u0006;"}, d2 = {"Lcom/aliexpress/anc/adapter/base/AbstractANCViewHolder;", "Lcom/aliexpress/anc/adapter/base/AbstractVH;", "Landroidx/lifecycle/w;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Ldt/a;", AHEWrapperView.DATA, InitSecurityBridge.BLANK_STRING, "position", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "payloads", "Lkotlin/l;", "bind", "(Ldt/a;ILjava/util/List;)V", "(Ldt/a;)V", "onViewWillAppear", "()V", "onViewWillDisappear", "onCtxDestroy", "onCtxStop", InitSecurityBridge.BLANK_STRING, "show", "onVisibleChanged", "(Z)V", "getSectionPosition", "()I", "isExposureAlways", "()Z", "onReset", "needScrap", "Landroidx/lifecycle/x;", "owner", "onLifecycleOwnerDestroy", "(Landroidx/lifecycle/x;)V", "Let/b;", "viewPool", "Let/b;", "getViewPool", "()Let/b;", "setViewPool", "(Let/b;)V", "Lcom/aliexpress/anc/adapter/multitype/c;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "delegate", "Lcom/aliexpress/anc/adapter/multitype/c;", "getDelegate", "()Lcom/aliexpress/anc/adapter/multitype/c;", "setDelegate", "(Lcom/aliexpress/anc/adapter/multitype/c;)V", "Landroidx/lifecycle/x;", "getOwner", "()Landroidx/lifecycle/x;", "setOwner", "isStaggered", "Z", "setStaggered", "anc-recyclerview_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class AbstractANCViewHolder extends AbstractVH implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private c<Object, RecyclerView.ViewHolder> delegate;
    private boolean isStaggered;

    @Nullable
    private x owner;

    @Nullable
    private b viewPool;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractANCViewHolder(@NotNull View view) {
        super(view);
        i.f(view, "itemView");
    }

    public void bind(@Nullable a data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1396760809")) {
            iSurgeon.surgeon$dispatch("-1396760809", new Object[]{this, data});
        }
    }

    @Nullable
    public final c<Object, RecyclerView.ViewHolder> getDelegate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1184934313") ? (c) iSurgeon.surgeon$dispatch("1184934313", new Object[]{this}) : this.delegate;
    }

    @Nullable
    public final x getOwner() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "565674134") ? (x) iSurgeon.surgeon$dispatch("565674134", new Object[]{this}) : this.owner;
    }

    public final int getSectionPosition() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-86744911")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-86744911", new Object[]{this})).intValue();
        }
        RecyclerView.Adapter bindingAdapter = getBindingAdapter();
        WrapperAdapter wrapperAdapter = bindingAdapter instanceof WrapperAdapter ? (WrapperAdapter) bindingAdapter : null;
        RecyclerView.Adapter adapterP = wrapperAdapter == null ? null : wrapperAdapter.p();
        BaseAdapter baseAdapter = adapterP instanceof BaseAdapter ? (BaseAdapter) adapterP : null;
        if (baseAdapter == null) {
            return -1;
        }
        return baseAdapter.u(getBindingAdapterPosition());
    }

    @Nullable
    public final b getViewPool() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2070516430") ? (b) iSurgeon.surgeon$dispatch("-2070516430", new Object[]{this}) : this.viewPool;
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractVH
    public boolean isExposureAlways() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "133029690")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("133029690", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean isStaggered() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-946285802") ? ((Boolean) iSurgeon.surgeon$dispatch("-946285802", new Object[]{this})).booleanValue() : this.isStaggered;
    }

    public boolean needScrap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939961949")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("939961949", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractVH
    public void onCtxDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-165337820")) {
            iSurgeon.surgeon$dispatch("-165337820", new Object[]{this});
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractVH
    public void onCtxStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "127879402")) {
            iSurgeon.surgeon$dispatch("127879402", new Object[]{this});
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onLifecycleOwnerDestroy(@NotNull x owner) {
        et.a aVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145629269")) {
            iSurgeon.surgeon$dispatch("-145629269", new Object[]{this, owner});
            return;
        }
        i.f(owner, "owner");
        owner.getLifecycle().c(this);
        this.owner = null;
        this.delegate = null;
        b bVar = this.viewPool;
        if (bVar == null || (aVarB = bVar.b()) == null) {
            return;
        }
        aVarB.a();
    }

    public void onReset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "537790500")) {
            iSurgeon.surgeon$dispatch("537790500", new Object[]{this});
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractVH
    public void onViewWillAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241938123")) {
            iSurgeon.surgeon$dispatch("1241938123", new Object[]{this});
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractVH
    public void onViewWillDisappear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257996295")) {
            iSurgeon.surgeon$dispatch("257996295", new Object[]{this});
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractVH
    public void onVisibleChanged(boolean show) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-73519681")) {
            iSurgeon.surgeon$dispatch("-73519681", new Object[]{this, Boolean.valueOf(show)});
        }
    }

    public final void setDelegate(@Nullable c<Object, RecyclerView.ViewHolder> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253709069")) {
            iSurgeon.surgeon$dispatch("-1253709069", new Object[]{this, cVar});
        } else {
            this.delegate = cVar;
        }
    }

    public final void setOwner(@Nullable x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862415928")) {
            iSurgeon.surgeon$dispatch("-862415928", new Object[]{this, xVar});
        } else {
            this.owner = xVar;
        }
    }

    public void setStaggered(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "884343272")) {
            iSurgeon.surgeon$dispatch("884343272", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.isStaggered = z;
        }
    }

    public final void setViewPool(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252998796")) {
            iSurgeon.surgeon$dispatch("-1252998796", new Object[]{this, bVar});
        } else {
            this.viewPool = bVar;
        }
    }

    public void bind(@Nullable a data, int position, @Nullable List<? extends Object> payloads) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935023683")) {
            iSurgeon.surgeon$dispatch("-935023683", new Object[]{this, data, Integer.valueOf(position), payloads});
        } else {
            bind(data);
        }
    }
}
