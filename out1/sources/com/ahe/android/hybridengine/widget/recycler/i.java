package com.ahe.android.hybridengine.widget.recycler;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.widget.AHERecyclerLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AHERecyclerLayout f5924a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecyclerView.OnScrollListener f5927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5929f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5925b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5926c = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p4.i f5930g = new p4.i(5288751146867425108L);

    public i(AHERecyclerLayout aHERecyclerLayout) {
        this.f5924a = aHERecyclerLayout;
    }

    public final void b(RecyclerView.OnScrollListener onScrollListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-501090052")) {
            iSurgeon.surgeon$dispatch("-501090052", new Object[]{this, onScrollListener});
        } else {
            this.f5927d = onScrollListener;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168505327")) {
            iSurgeon.surgeon$dispatch("-168505327", new Object[]{this});
            return;
        }
        this.f5925b = 0;
        this.f5926c = -1;
        this.f5928e = 0;
        this.f5929f = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2099022393")) {
            iSurgeon.surgeon$dispatch("-2099022393", new Object[]{this, recyclerView, Integer.valueOf(i10)});
            return;
        }
        if (this.f5925b == 2 && i10 == 0) {
            recyclerView.scrollBy(0, this.f5926c > 0 ? 1 : -1);
        }
        AHERecyclerLayout aHERecyclerLayout = this.f5924a;
        if (i10 == 0 && aHERecyclerLayout != null) {
            aHERecyclerLayout.postEvent(new p4.c(2691126191158604142L));
            aHERecyclerLayout.triggerScrollToWhenScrollByFinish(recyclerView);
        }
        if (i10 == 1 && aHERecyclerLayout != null) {
            aHERecyclerLayout.postEvent(new p4.c(9144262755562405950L));
        }
        this.f5925b = i10;
        RecyclerView.OnScrollListener onScrollListener = this.f5927d;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(recyclerView, i10);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        int startReachedThreshold;
        View childAt;
        int childAdapterPosition;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1600099960")) {
            iSurgeon.surgeon$dispatch("1600099960", new Object[]{this, recyclerView, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        recyclerView.getLayoutManager();
        this.f5926c = i11;
        if (i11 != 0 || i10 != 0) {
            this.f5929f += i10;
            this.f5928e += i11;
        }
        p4.i iVar = this.f5930g;
        iVar.f(i10);
        iVar.g(i11);
        iVar.h(this.f5929f);
        iVar.i(this.f5928e);
        AHERecyclerLayout aHERecyclerLayout = this.f5924a;
        if (aHERecyclerLayout != null) {
            iVar.k(aHERecyclerLayout.getUserId());
            iVar.j(aHERecyclerLayout);
            aHERecyclerLayout.postEvent(iVar);
        }
        RecyclerView.OnScrollListener onScrollListener = this.f5927d;
        if (onScrollListener != null) {
            onScrollListener.onScrolled(recyclerView, i10, i11);
        }
        if (i11 < 0 && (startReachedThreshold = aHERecyclerLayout.getStartReachedThreshold()) >= 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1922744735")) {
                childAdapterPosition = ((Integer) iSurgeon2.surgeon$dispatch("-1922744735", new Object[]{this})).intValue();
            } else {
                RecyclerView recyclerView2 = aHERecyclerLayout.getRecyclerView();
                childAdapterPosition = (recyclerView2 == null || (childAt = recyclerView2.getChildAt(0)) == null) ? -2 : recyclerView2.getChildAdapterPosition(childAt);
            }
            if (childAdapterPosition >= 0 && childAdapterPosition <= startReachedThreshold) {
                b5.a.b("ScrollListener", "滚动到顶部");
                aHERecyclerLayout.postOnStartReachedEvent();
            }
        }
        if (AHEngine.y()) {
            StringBuilder sbB = androidx.recyclerview.widget.b.b(i10, "AHE: ", i11, " dy ", " offsetY ");
            sbB.append(this.f5928e);
            b5.a.b("ScrollListener", sbB.toString());
        }
    }
}
