package com.aliexpress.android.aesearch.recommend.module.pager;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicFragment;
import java.lang.reflect.Method;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends st.a<d> implements ly.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AEBasicFragment a;

    @NotNull
    public final x0 b;

    @Nullable
    public SearchEventBus c;

    @Nullable
    public PagerFloorHolder d;

    public a(@NotNull AEBasicFragment aEBasicFragment, @NotNull x0 x0Var) {
        i.f(aEBasicFragment, "hostFragment");
        i.f(x0Var, "aheEngineRouter");
        this.a = aEBasicFragment;
        this.b = x0Var;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "704293222")) {
            return (PagerFloorHolder) iSurgeon.surgeon$dispatch("704293222", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        PagerFloorHolder pagerFloorHolder = this.d;
        if (pagerFloorHolder == null) {
            Context context = viewGroup.getContext();
            i.e(context, "parent.context");
            PagerFloorHolder pagerFloorHolderS = s(context);
            this.d = pagerFloorHolderS;
            return pagerFloorHolderS;
        }
        View view = ((RecyclerView.ViewHolder) pagerFloorHolder).itemView;
        i.e(view, "cached.itemView");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-150831712")) {
            iSurgeon2.surgeon$dispatch("-150831712", new Object[]{this, view});
            return pagerFloorHolder;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(view);
            if (view.getParent() != null) {
                try {
                    Method declaredMethod = View.class.getDeclaredMethod("assignParent", ViewParent.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(view, null);
                } catch (Exception unused) {
                }
            }
        }
        return pagerFloorHolder;
    }

    @Override // ly.d
    public final void d(@NotNull SearchEventBus searchEventBus, @NotNull Lifecycle lifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042530631")) {
            iSurgeon.surgeon$dispatch("-2042530631", new Object[]{this, searchEventBus, lifecycle});
            return;
        }
        i.f(searchEventBus, "eventBus");
        i.f(lifecycle, "lifecycle");
        this.c = searchEventBus;
    }

    @Override // ly.d
    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-946510874")) {
            iSurgeon.surgeon$dispatch("-946510874", new Object[]{this});
            return;
        }
        SearchEventBus searchEventBus = this.c;
        if (searchEventBus != null) {
            searchEventBus.h(this);
        }
        this.c = null;
    }

    @Override // com.aliexpress.anc.adapter.multitype.h, com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder preInitHolder(ViewGroup viewGroup, Object obj) {
        d dVar = (d) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1461859277")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1461859277", new Object[]{this, viewGroup, dVar});
        }
        i.f(viewGroup, "parent");
        i.f(dVar, AHEWrapperView.DATA);
        if (this.d == null) {
            Context context = viewGroup.getContext();
            i.e(context, "parent.context");
            this.d = s(context);
        }
        return this.d;
    }

    public final PagerFloorHolder s(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386703947")) {
            return (PagerFloorHolder) iSurgeon.surgeon$dispatch("-1386703947", new Object[]{this, context});
        }
        PagerWaterfallView pagerWaterfallView = new PagerWaterfallView(context, null, 0, 6, null);
        pagerWaterfallView.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        pagerWaterfallView.setBackgroundColor(-1);
        return new PagerFloorHolder(pagerWaterfallView, this.a, this.b);
    }
}
