package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizonalns.AISkuNSSKUPropertiesHorizontalContainerV2;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.module.placeorder.biz.components_v2.order_total.galaxy.AEGOrderTotalVH;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuNSPropertiesProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.b2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNSPropertiesProvider$AISkuAncNSPropertiesViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/b2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuAncNSPropertiesViewHolder extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.b2> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinearLayout b;
        public AISkuNSSKUPropertiesHorizontalContainerV2 c;

        @Nullable
        public com.alibaba.global.payment.ui.viewmodel.g d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuAncNSPropertiesViewHolder(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            View viewFindViewById = view.findViewById(2131366440);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.sku_info_container)");
            this.b = (LinearLayout) viewFindViewById;
        }

        public static void T(AISkuAncNSPropertiesViewHolder aISkuAncNSPropertiesViewHolder, com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1931323847")) {
                iSurgeon.surgeon$dispatch("-1931323847", new Object[]{aISkuAncNSPropertiesViewHolder, b2Var, list});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuAncNSPropertiesViewHolder, "this$0");
            if (list != null) {
                aISkuAncNSPropertiesViewHolder.W(list, b2Var, b2Var.V0());
                AISkuNSSKUPropertiesHorizontalContainerV2 aISkuNSSKUPropertiesHorizontalContainerV2 = aISkuAncNSPropertiesViewHolder.c;
                if (aISkuNSSKUPropertiesHorizontalContainerV2 != null) {
                    aISkuNSSKUPropertiesHorizontalContainerV2.setData(list);
                } else {
                    kotlin.jvm.internal.i.o("propsContainer");
                    throw null;
                }
            }
        }

        public static void U(AISkuAncNSPropertiesViewHolder aISkuAncNSPropertiesViewHolder, com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-292750631")) {
                iSurgeon.surgeon$dispatch("-292750631", new Object[]{aISkuAncNSPropertiesViewHolder, b2Var, list});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuAncNSPropertiesViewHolder, "this$0");
            if (list != null) {
                aISkuAncNSPropertiesViewHolder.W(list, b2Var, b2Var.V0());
                AISkuNSSKUPropertiesHorizontalContainerV2 aISkuNSSKUPropertiesHorizontalContainerV2 = aISkuAncNSPropertiesViewHolder.c;
                if (aISkuNSSKUPropertiesHorizontalContainerV2 != null) {
                    aISkuNSSKUPropertiesHorizontalContainerV2.setData(list);
                } else {
                    kotlin.jvm.internal.i.o("propsContainer");
                    throw null;
                }
            }
        }

        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var) {
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-475589804")) {
                iSurgeon.surgeon$dispatch("-475589804", new Object[]{this, b2Var});
                return;
            }
            if (b2Var != null) {
                LinearLayout linearLayout = this.b;
                if (linearLayout.getChildCount() == 0) {
                    linearLayout.removeAllViews();
                    Context context = linearLayout.getContext();
                    kotlin.jvm.internal.i.e(context, "skuInfoContainer.context");
                    AISkuNSSKUPropertiesHorizontalContainerV2 aISkuNSSKUPropertiesHorizontalContainerV2 = new AISkuNSSKUPropertiesHorizontalContainerV2(context, new AISkuNSPropertiesProvider$AISkuAncNSPropertiesViewHolder$onBind$1$1(b2Var.N0()), new AISkuNSPropertiesProvider$AISkuAncNSPropertiesViewHolder$onBind$1$2(b2Var.N0()), S(), new AISkuCustomParam((String) b2Var.N0().F2().d(), b2Var.getComponent().getCompName(), false, 4, null));
                    this.c = aISkuNSSKUPropertiesHorizontalContainerV2;
                    aISkuNSSKUPropertiesHorizontalContainerV2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                    AISkuNSSKUPropertiesHorizontalContainerV2 aISkuNSSKUPropertiesHorizontalContainerV3 = this.c;
                    if (aISkuNSSKUPropertiesHorizontalContainerV3 == null) {
                        kotlin.jvm.internal.i.o("propsContainer");
                        throw null;
                    }
                    linearLayout.addView(aISkuNSSKUPropertiesHorizontalContainerV3);
                }
                AISkuPanelViewModel aISkuPanelViewModelN0 = b2Var.N0();
                JSONObject jSONObjectV0 = b2Var.V0();
                aISkuPanelViewModelN0.J3(jSONObjectV0 != null ? jSONObjectV0.getString("defaultCountry") : null);
                List<GalaxySKUProperty> list = (List) b2Var.N0().f3().d();
                if (list != null) {
                    W(list, b2Var, b2Var.V0());
                    AISkuNSSKUPropertiesHorizontalContainerV2 aISkuNSSKUPropertiesHorizontalContainerV4 = this.c;
                    if (aISkuNSSKUPropertiesHorizontalContainerV4 == null) {
                        kotlin.jvm.internal.i.o("propsContainer");
                        throw null;
                    }
                    aISkuNSSKUPropertiesHorizontalContainerV4.setData(list);
                }
                if (!com.aliexpress.android.moduleaisku.util.z.a.f1()) {
                    androidx.lifecycle.x owner = getOwner();
                    if (owner != null) {
                        b2Var.N0().f3().f(owner, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.o1
                            public final void onChanged(Object obj) {
                                switch (i) {
                                    case 0:
                                        AISkuNSPropertiesProvider.AISkuAncNSPropertiesViewHolder.T((AISkuNSPropertiesProvider.AISkuAncNSPropertiesViewHolder) this, (com.aliexpress.android.moduleaisku.viewmodel.b2) b2Var, (List) obj);
                                        break;
                                    default:
                                        AEGOrderTotalVH.create.1.W(this, b2Var, (String) obj);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                androidx.lifecycle.x owner2 = getOwner();
                if (owner2 != null) {
                    com.alibaba.global.payment.ui.viewmodel.g gVar = this.d;
                    if (gVar != null) {
                        b2Var.N0().f3().k(gVar);
                    }
                    this.d = new com.alibaba.global.payment.ui.viewmodel.g(this, b2Var, 1);
                    LiveData<List<GalaxySKUProperty>> liveDataF3 = b2Var.N0().f3();
                    com.alibaba.global.payment.ui.viewmodel.g gVar2 = this.d;
                    kotlin.jvm.internal.i.c(gVar2);
                    liveDataF3.f(owner2, gVar2);
                }
            }
        }

        public final void W(List<GalaxySKUProperty> list, com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var, JSONObject jSONObject) {
            Object obj;
            String string;
            JSONObject jSONObject2;
            Object next;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1940543271")) {
                iSurgeon.surgeon$dispatch("1940543271", new Object[]{this, list, b2Var, jSONObject});
                return;
            }
            try {
                for (GalaxySKUProperty galaxySKUProperty : list) {
                    JSONObject jSONObjectV0 = b2Var.V0();
                    String string2 = null;
                    if (kotlin.jvm.internal.i.a(jSONObjectV0 != null ? jSONObjectV0.getString("skuPropertyId") : null, galaxySKUProperty.getSkuPropertyId())) {
                        for (GalaxySKUPropertyValue galaxySKUPropertyValue : galaxySKUProperty.getPropValues()) {
                            JSONArray jSONArrayW0 = b2Var.W0();
                            if (jSONArrayW0 == null) {
                                next = null;
                                break;
                                break;
                            }
                            Iterator it = jSONArrayW0.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it.next();
                                    kotlin.jvm.internal.i.d(next, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                                }
                            } while (!kotlin.jvm.internal.i.a(((JSONObject) next).getString("propertyValueId"), galaxySKUPropertyValue.getPropertyValueId()));
                            kotlin.jvm.internal.i.d(next, "null cannot be cast to non-null type com.alibaba.fastjson.JSONObject");
                            String string3 = ((JSONObject) next).getString("name");
                            kotlin.jvm.internal.i.e(string3, "skuPropertyValueFromField.getString(\"name\")");
                            galaxySKUPropertyValue.setName(string3);
                        }
                        galaxySKUProperty.setSkuPropertyName(jSONObject != null ? jSONObject.getString("skuPropertyName") : null);
                        galaxySKUProperty.setDefaultCountry(jSONObject != null ? jSONObject.getString("defaultCountry") : null);
                        if (jSONObject != null) {
                            try {
                                string = jSONObject.getString("countryList");
                            } catch (Throwable th) {
                                obj = Result.constructor-impl(kotlin.g.a(th));
                            }
                        } else {
                            string = null;
                        }
                        obj = Result.constructor-impl(JSON.parseArray(string, GalaxyProductDetail.GalaxyCountryItem.class));
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        galaxySKUProperty.setCountryList((List) obj);
                        galaxySKUProperty.setSkuSizePanelButtonText(jSONObject != null ? jSONObject.getString("skuSizePanelButtonText") : null);
                        galaxySKUProperty.setSkuSizePanelTitle(jSONObject != null ? jSONObject.getString("skuSizePanelTitle") : null);
                        GalaxyProductDetail.GalaxySizeInfo sizeInfo = galaxySKUProperty.getSizeInfo();
                        if (sizeInfo != null) {
                            if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("sizeInfo")) != null) {
                                string2 = jSONObject2.getString(DialogData.ActionBtn.ACTION_URL);
                            }
                            sizeInfo.url = string2;
                        }
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public AISkuNSPropertiesProvider(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740153503")) {
            return (AISkuAncNSPropertiesViewHolder) iSurgeon.surgeon$dispatch("1740153503", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558737, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuAncNSPropertiesViewHolder(viewB, this.a);
    }
}
