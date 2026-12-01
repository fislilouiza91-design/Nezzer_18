package com.aliexpress.android.placeorder.ui.ahe;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.r0;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.render.AHEAdapterDelegate;
import com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.taobao.monitor.procedure.ViewToken;
import g80.a;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PlaceOrderAHEAdapterDelegate extends AHESnapShotAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/ahe/PlaceOrderAHEAdapterDelegate$PlaceOrderAHEHolder;", "Lcom/aliexpress/anc/core/container/render/AHESnapShotAdapterDelegate$Holder;", "Lcom/aliexpress/anc/core/container/render/AHESnapShotAdapterDelegate;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class PlaceOrderAHEHolder extends AHESnapShotAdapterDelegate.Holder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public a o;

        public PlaceOrderAHEHolder() {
            throw null;
        }

        @Override // com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate.Holder, com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        public final void S(@NotNull AHERootView aHERootView, @Nullable IAncItemModel iAncItemModel, int i, @Nullable List<? extends Object> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1643733675")) {
                iSurgeon.surgeon$dispatch("1643733675", new Object[]{this, aHERootView, iAncItemModel, Integer.valueOf(i), list});
                return;
            }
            i.f(aHERootView, "aheRootView");
            this.o.b(iAncItemModel instanceof com.aliexpress.android.placeorder.viewmodel.i ? (com.aliexpress.android.placeorder.viewmodel.i) iAncItemModel : null);
            super.S(aHERootView, iAncItemModel, i, list);
        }

        @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        @Nullable
        public final r0 d0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-257240030") ? (r0) iSurgeon.surgeon$dispatch("-257240030", new Object[]{this}) : this.o;
        }

        @Override // com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate.Holder
        public final void p0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-673943959")) {
                iSurgeon.surgeon$dispatch("-673943959", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            i.f(aHERootView, "aheRootView");
            aHERootView.setTag(ViewToken.APM_VIEW_TOKEN, "valid_view");
            JSONObject jSONObject2 = jSONObject.getJSONObject(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
            if (jSONObject2 != null && jSONObject2.containsKey("needViewModelRefresh") && jSONObject2.get("needViewModelRefresh") != null) {
                jSONObject = JSON.parseObject(jSONObject.toJSONString());
            }
            super.p0(aHERootView, jSONObject);
            r0(aHERootView);
        }

        public final void r0(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "518103558")) {
                iSurgeon.surgeon$dispatch("518103558", new Object[]{this, viewGroup});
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

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    public final AHEAdapterDelegate.AHEHolder w(FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593498845")) {
            return (AHESnapShotAdapterDelegate.Holder) iSurgeon.surgeon$dispatch("593498845", new Object[]{this, frameLayout});
        }
        WeakHashMap<AHERootView, IAncItemModel> weakHashMapA = A();
        i.f(weakHashMapA, "boundViews");
        PlaceOrderAHEHolder placeOrderAHEHolder = new PlaceOrderAHEHolder(this, frameLayout, this, weakHashMapA);
        placeOrderAHEHolder.o = new a();
        return placeOrderAHEHolder;
    }
}
