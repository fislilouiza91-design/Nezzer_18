package com.aliexpress.android.aeaicart.viewmodel.ahe;

import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.r0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.render.AHEAdapterDelegate;
import com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate;
import com.aliexpress.android.aeaicart.viewmodel.floor.GroupTitleAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.StoreHeaderAHEFloorViewModel;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.a;
import com.taobao.monitor.procedure.ViewToken;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import mu.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartAheAdapterDelegate extends AHESnapShotAdapterDelegate {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u00022\u00020\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/aeaicart/viewmodel/ahe/CartAheAdapterDelegate$CartAHEHolder;", "Lcom/aliexpress/anc/core/container/render/AHESnapShotAdapterDelegate$Holder;", "Lcom/aliexpress/anc/core/container/render/AHESnapShotAdapterDelegate;", "Lcom/aliexpress/service/eventcenter/a;", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class CartAHEHolder extends AHESnapShotAdapterDelegate.Holder implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public com.aliexpress.android.aeaicart.viewmodel.a o;

        @NotNull
        public xu.a p;

        public CartAHEHolder() {
            throw null;
        }

        @Override // com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate.Holder, com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        public final void S(@NotNull AHERootView aHERootView, @Nullable IAncItemModel iAncItemModel, int i, @Nullable List<? extends Object> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1443155122")) {
                iSurgeon.surgeon$dispatch("-1443155122", new Object[]{this, aHERootView, iAncItemModel, Integer.valueOf(i), list});
                return;
            }
            i.f(aHERootView, "aheRootView");
            com.aliexpress.android.aeaicart.viewmodel.a aVar = iAncItemModel instanceof com.aliexpress.android.aeaicart.viewmodel.a ? (com.aliexpress.android.aeaicart.viewmodel.a) iAncItemModel : null;
            this.o = aVar;
            this.p.b(aVar);
            ((RecyclerView.ViewHolder) this).itemView.setTag(ViewToken.APM_VIEW_TOKEN, "valid_view");
            super.S(aHERootView, iAncItemModel, i, list);
        }

        @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate.AHEHolder
        @NotNull
        public final r0 d0() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2055970821") ? (r0) iSurgeon.surgeon$dispatch("2055970821", new Object[]{this}) : this.p;
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
        public final void onCtxDestroy() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1257088632")) {
                iSurgeon.surgeon$dispatch("-1257088632", new Object[]{this});
            } else {
                super.onCtxDestroy();
                EventCenter.b().f(this);
            }
        }

        public void onEventHandler(@Nullable EventBean event) {
            AHERootView aHERootViewU;
            AHERootView aHERootViewU2;
            JSONObject jSONObject;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1373925529")) {
                iSurgeon.surgeon$dispatch("1373925529", new Object[]{this, event});
                return;
            }
            if (i.a(event != null ? event.getEventName() : null, "AHE_PRODUCT_REFRESH_EVENT") && event.getEventId() == 10000001) {
                com.aliexpress.android.aeaicart.viewmodel.a aVar = this.o;
                if (!(aVar instanceof ProductAHEFloorViewModel)) {
                    if (((aVar instanceof GroupTitleAHEFloorViewModel) || (aVar instanceof StoreHeaderAHEFloorViewModel)) && (aHERootViewU = U()) != null) {
                        S(aHERootViewU, this.o, 0, null);
                        return;
                    }
                    return;
                }
                Object object = event.getObject();
                JSONObject jSONObject2 = object instanceof JSONObject ? (JSONObject) object : null;
                String string = jSONObject2 != null ? jSONObject2.getString("cartId") : null;
                if (string == null) {
                    AHERootView aHERootViewU3 = U();
                    if (aHERootViewU3 != null) {
                        S(aHERootViewU3, this.o, 0, null);
                        return;
                    }
                    return;
                }
                JSONObject fields = ((ProductAHEFloorViewModel) aVar).getData().getFields();
                if (!string.equals((fields == null || (jSONObject = fields.getJSONObject("itemView")) == null) ? null : jSONObject.getString("cartId")) || (aHERootViewU2 = U()) == null) {
                    return;
                }
                S(aHERootViewU2, this.o, 0, null);
            }
        }

        @Override // com.aliexpress.anc.core.container.render.AHESnapShotAdapterDelegate.Holder
        public final void p0(@NotNull AHERootView aHERootView, @Nullable JSONObject jSONObject) {
            JSONObject jSONObjectX0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-455125876")) {
                iSurgeon.surgeon$dispatch("-455125876", new Object[]{this, aHERootView, jSONObject});
                return;
            }
            i.f(aHERootView, "aheRootView");
            com.aliexpress.android.aeaicart.viewmodel.a aVar = this.o;
            if (aVar != null && (jSONObjectX0 = aVar.X0(aHERootView.getContext(), jSONObject)) != null) {
                jSONObject = jSONObjectX0;
            }
            super.p0(aHERootView, jSONObject);
            View childAt = aHERootView.getChildAt(0);
            if (childAt == null) {
                childAt = ((RecyclerView.ViewHolder) this).itemView;
                i.e(childAt, "itemView");
            }
            c cVar = c.a;
            com.aliexpress.android.aeaicart.viewmodel.a aVar2 = this.o;
            cVar.c(childAt, aVar2 != null ? aVar2.S0() : false);
            com.aliexpress.android.aeaicart.viewmodel.a aVar3 = this.o;
            if (aVar3 == null) {
                return;
            }
            aVar3.a1(false);
        }
    }

    @Override // com.aliexpress.anc.core.container.render.AHEAdapterDelegate
    @NotNull
    public final AHEAdapterDelegate.AHEHolder w(@NotNull FrameLayout frameLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1949974857")) {
            return (AHEAdapterDelegate.AHEHolder) iSurgeon.surgeon$dispatch("1949974857", new Object[]{this, frameLayout});
        }
        WeakHashMap<AHERootView, IAncItemModel> weakHashMapA = A();
        i.f(weakHashMapA, "boundViews");
        CartAHEHolder cartAHEHolder = new CartAHEHolder(this, frameLayout, this, weakHashMapA);
        cartAHEHolder.p = new xu.a(0);
        EventCenter.b().e(cartAHEHolder, new EventType[]{EventType.build("AHE_PRODUCT_REFRESH_EVENT", 10000001)});
        return cartAHEHolder;
    }
}
