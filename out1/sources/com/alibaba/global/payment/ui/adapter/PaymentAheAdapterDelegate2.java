package com.alibaba.global.payment.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PaymentAheAdapterDelegate2 extends UltronAHEAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final x0 f11221m;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0096\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/alibaba/global/payment/ui/adapter/PaymentAheAdapterDelegate2$OrderAHExtFloorHolder;", "Lcom/aliexpress/anc/core/container/render/UltronAHEAdapterDelegate$Holder;", "Lcom/aliexpress/anc/core/container/render/UltronAHEAdapterDelegate;", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public class OrderAHExtFloorHolder extends UltronAHEAdapterDelegate.Holder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public OrderAHExtFloorHolder() {
            throw null;
        }

        public final void p0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "999404275")) {
                iSurgeon.surgeon$dispatch("999404275", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            i.f(aHERootView, "aheRootView");
            g0(aHERootView, jSONObject, this);
            this.itemView.setPadding(0, 0, 0, 0);
            r0(aHERootView);
        }

        public final void r0(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-93613508")) {
                iSurgeon.surgeon$dispatch("-93613508", new Object[]{this, viewGroup});
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt instanceof AHENativeRecyclerView) {
                    ((AHENativeRecyclerView) childAt).setNestedScrollingEnabled(false);
                    return;
                } else {
                    if (childAt instanceof ViewGroup) {
                        r0((ViewGroup) childAt);
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentAheAdapterDelegate2(@NotNull x0 x0Var) {
        super(x0Var, (c) null);
        i.f(x0Var, "engineRouter");
        this.f11221m = x0Var;
    }

    @NotNull
    public final AHEAdapterDelegate.AHEHolder w(@NotNull FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916957102")) {
            return (AHEAdapterDelegate.AHEHolder) iSurgeon.surgeon$dispatch("-916957102", new Object[]{this, frameLayout});
        }
        frameLayout.setPadding(0, 1, 0, 0);
        WeakHashMap weakHashMapA = A();
        i.f(this.f11221m, "mEngineRouter");
        i.f(weakHashMapA, "boundViews");
        return new OrderAHExtFloorHolder(this, frameLayout, this, weakHashMapA);
    }
}
