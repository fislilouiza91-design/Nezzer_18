package com.alibaba.aliexpress.android.search.image.presenter;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.image.similar.ImageSearchSimilarDelegate;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.solution.AncAppBarLayout;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AncAppBarLayout f7246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ANCContainerView f7247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final d f7248c;

    public c(@NotNull AncAppBarLayout ancAppBarLayout, @NotNull ANCContainerView aNCContainerView, @NotNull d dVar) {
        kotlin.jvm.internal.i.f(ancAppBarLayout, "mAncAppBar");
        kotlin.jvm.internal.i.f(aNCContainerView, "mAncContainer");
        kotlin.jvm.internal.i.f(dVar, "searchSource");
        this.f7246a = ancAppBarLayout;
        this.f7247b = aNCContainerView;
        this.f7248c = dVar;
        C0250e0 c0250e0 = new C0250e0();
        new ArrayList();
        new ArrayList();
        aNCContainerView.setViewModel(new com.aliexpress.anc.core.container.vm.j(c0250e0));
        c0250e0.m(dVar);
        RecyclerView recyclerViewB = b();
        if (recyclerViewB != null) {
            recyclerViewB.setItemAnimator(null);
        }
    }

    public final void a(@NotNull Lifecycle lifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557114770")) {
            iSurgeon.surgeon$dispatch("557114770", new Object[]{this, lifecycle});
        } else {
            kotlin.jvm.internal.i.f(lifecycle, "lifecycle");
            this.f7247b.bindObserver(lifecycle);
        }
    }

    @Nullable
    public final RecyclerView b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "759989058") ? (RecyclerView) iSurgeon.surgeon$dispatch("759989058", new Object[]{this}) : this.f7247b.getRecyclerView();
    }

    public final void c(@NotNull ImageSearchSimilarDelegate imageSearchSimilarDelegate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1397310686")) {
            iSurgeon.surgeon$dispatch("1397310686", new Object[]{this, com.alibaba.aliexpress.android.search.image.similar.a.class, imageSearchSimilarDelegate});
        } else {
            this.f7246a.getAdapterHelper().g(com.alibaba.aliexpress.android.search.image.similar.a.class, imageSearchSimilarDelegate);
        }
    }

    public final void d(@NotNull Class cls, @NotNull com.aliexpress.anc.adapter.multitype.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72054222")) {
            iSurgeon.surgeon$dispatch("-72054222", new Object[]{this, cls, hVar});
        } else {
            this.f7247b.getAdapterHelper().o(cls, hVar);
        }
    }

    public final void e(@NotNull List<? extends IAncItemModel> list, @Nullable List<? extends IAncItemModel> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1377961192")) {
            iSurgeon.surgeon$dispatch("1377961192", new Object[]{this, list, list2});
        } else {
            kotlin.jvm.internal.i.f(list, "remoteData");
            this.f7248c.z(list, list2, (Object) null);
        }
    }

    public final void f(@NotNull ANCContainerView.LayoutType layoutType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "414991760")) {
            iSurgeon.surgeon$dispatch("414991760", new Object[]{this, layoutType});
        } else {
            kotlin.jvm.internal.i.f(layoutType, "layoutType");
            this.f7247b.setLayoutType(layoutType);
        }
    }

    public final void g(@NotNull com.alibaba.aliexpress.android.search.core.loadmore.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996408845")) {
            iSurgeon.surgeon$dispatch("996408845", new Object[]{this, bVar});
        } else {
            this.f7247b.setLoadMoreProvider(bVar);
        }
    }
}
