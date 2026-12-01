package com.aliexpress.android.aesearch.recommend.module.tabbar;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.framework.base.AEBasicFragment;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends st.a<h> implements ly.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AEBasicFragment a;

    @Nullable
    public SearchEventBus b;

    @Nullable
    public TabBarView c;
    public boolean d;

    public g(@NotNull AEBasicFragment aEBasicFragment) {
        this.a = aEBasicFragment;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "566013430")) {
            return (TabFloorHolder) iSurgeon.surgeon$dispatch("566013430", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        i.e(context, "parent.context");
        TabBarView tabBarView = new TabBarView(context, null, 0, 6, null);
        tabBarView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        this.c = tabBarView;
        boolean z = !this.d;
        this.d = true;
        return new TabFloorHolder(tabBarView, this.a, z);
    }

    @Override // ly.d
    public final void d(@NotNull SearchEventBus searchEventBus, @NotNull Lifecycle lifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-685340834")) {
            iSurgeon.surgeon$dispatch("-685340834", new Object[]{this, searchEventBus, lifecycle});
            return;
        }
        i.f(searchEventBus, "eventBus");
        i.f(lifecycle, "lifecycle");
        this.b = searchEventBus;
    }

    @Override // ly.d
    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949326645")) {
            iSurgeon.surgeon$dispatch("-1949326645", new Object[]{this});
            return;
        }
        SearchEventBus searchEventBus = this.b;
        if (searchEventBus != null) {
            searchEventBus.h(this);
        }
        this.b = null;
        this.c = null;
    }

    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1758421722")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1758421722", new Object[]{this})).intValue();
        }
        TabBarView tabBarView = this.c;
        if (tabBarView != null) {
            return tabBarView.getHeight();
        }
        return 0;
    }
}
