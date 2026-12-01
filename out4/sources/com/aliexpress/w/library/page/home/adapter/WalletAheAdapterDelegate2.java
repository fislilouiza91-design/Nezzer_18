package com.aliexpress.w.library.page.home.adapter;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.render.AHEAdapterDelegate;
import com.aliexpress.anc.core.container.render.UltronAHEAdapterDelegate;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import nt.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class WalletAheAdapterDelegate2 extends UltronAHEAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final x0 m;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/w/library/page/home/adapter/WalletAheAdapterDelegate2$OrderAHExtFloorHolder;", "Lcom/aliexpress/anc/core/container/render/UltronAHEAdapterDelegate$Holder;", "Lcom/aliexpress/anc/core/container/render/UltronAHEAdapterDelegate;", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public class OrderAHExtFloorHolder extends UltronAHEAdapterDelegate.Holder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public OrderAHExtFloorHolder() {
            throw null;
        }

        public final void p0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1579646733")) {
                iSurgeon.surgeon$dispatch("-1579646733", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            i.f(aHERootView, "aheRootView");
            g0(aHERootView, jSONObject, this);
            ((RecyclerView.ViewHolder) this).itemView.setPadding(0, 0, 0, 0);
            r0(aHERootView);
        }

        public final void r0(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1793918012")) {
                iSurgeon.surgeon$dispatch("1793918012", new Object[]{this, viewGroup});
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AHENativeRecyclerView childAt = viewGroup.getChildAt(i);
                if (childAt instanceof AHENativeRecyclerView) {
                    childAt.setNestedScrollingEnabled(false);
                    return;
                } else {
                    if (childAt instanceof ViewGroup) {
                        r0((ViewGroup) childAt);
                    }
                }
            }
        }
    }

    public WalletAheAdapterDelegate2(@NotNull x0 x0Var) {
        super(x0Var, (c) null);
        this.m = x0Var;
    }

    @NotNull
    public final AHEAdapterDelegate.AHEHolder w(@NotNull FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745508782")) {
            return (AHEAdapterDelegate.AHEHolder) iSurgeon.surgeon$dispatch("-1745508782", new Object[]{this, frameLayout});
        }
        frameLayout.setPadding(0, 1, 0, 0);
        WeakHashMap weakHashMapA = A();
        i.f(this.m, "mEngineRouter");
        i.f(weakHashMapA, "boundViews");
        return new OrderAHExtFloorHolder(this, frameLayout, this, weakHashMapA);
    }
}
