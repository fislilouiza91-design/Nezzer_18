package qy;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.recommend.module.fallback.FallbackPagerFloorHolder;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicFragment;
import java.lang.reflect.Method;
import kotlin.jvm.internal.i;
import ly.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends st.a<c> implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AEBasicFragment a;

    @NotNull
    public final x0 b;

    @Nullable
    public SearchEventBus c;

    @Nullable
    public FallbackPagerFloorHolder d;

    public a(@NotNull AEBasicFragment aEBasicFragment, @NotNull x0 x0Var) {
        i.f(aEBasicFragment, "hostFragment");
        i.f(x0Var, "aheEngineRouter");
        this.a = aEBasicFragment;
        this.b = x0Var;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "510181558")) {
            return (FallbackPagerFloorHolder) iSurgeon.surgeon$dispatch("510181558", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        FallbackPagerFloorHolder fallbackPagerFloorHolder = this.d;
        if (fallbackPagerFloorHolder == null) {
            FallbackPagerFloorHolder fallbackPagerFloorHolderS = s(viewGroup);
            this.d = fallbackPagerFloorHolderS;
            return fallbackPagerFloorHolderS;
        }
        View view = ((RecyclerView.ViewHolder) fallbackPagerFloorHolder).itemView;
        i.e(view, "cached.itemView");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "123096373")) {
            iSurgeon2.surgeon$dispatch("123096373", new Object[]{this, view});
            return fallbackPagerFloorHolder;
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
        return fallbackPagerFloorHolder;
    }

    @Override // ly.d
    public final void d(@NotNull SearchEventBus searchEventBus, @NotNull Lifecycle lifecycle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179587250")) {
            iSurgeon.surgeon$dispatch("-179587250", new Object[]{this, searchEventBus, lifecycle});
            return;
        }
        i.f(searchEventBus, "eventBus");
        i.f(lifecycle, "lifecycle");
        this.c = searchEventBus;
    }

    @Override // ly.d
    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010095941")) {
            iSurgeon.surgeon$dispatch("-2010095941", new Object[]{this});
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
        c cVar = (c) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103618921")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1103618921", new Object[]{this, viewGroup, cVar});
        }
        i.f(viewGroup, "parent");
        i.f(cVar, AHEWrapperView.DATA);
        if (this.d == null) {
            this.d = s(viewGroup);
        }
        return this.d;
    }

    public final FallbackPagerFloorHolder s(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866741698")) {
            return (FallbackPagerFloorHolder) iSurgeon.surgeon$dispatch("1866741698", new Object[]{this, viewGroup});
        }
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, -1));
        return new FallbackPagerFloorHolder(frameLayout, this.a, this.b);
    }
}
