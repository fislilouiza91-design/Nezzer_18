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
import com.aliexpress.android.moduleaisku.ui.component.propview.flat.AISkuNPSKUPropertiesFlatStyleContainer;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuNPFlatStylePropertiesProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.b2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPFlatStylePropertiesProvider$AISkuNPAncPropertiesViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/b2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuNPAncPropertiesViewHolder extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.b2> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public AISkuNPSKUPropertiesFlatStyleContainer b;

        @Nullable
        public d1 c;

        @Nullable
        public e1 d;

        @Nullable
        public com.aliexpress.android.moduleaisku.viewmodel.b2 e;

        @NotNull
        public final LinearLayout f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuNPAncPropertiesViewHolder(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            View viewFindViewById = view.findViewById(2131366440);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.sku_info_container)");
            this.f = (LinearLayout) viewFindViewById;
        }

        public static void T(AISkuNPAncPropertiesViewHolder aISkuNPAncPropertiesViewHolder, com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-720734380")) {
                iSurgeon.surgeon$dispatch("-720734380", new Object[]{aISkuNPAncPropertiesViewHolder, b2Var, list});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuNPAncPropertiesViewHolder, "this$0");
            if (list != null) {
                aISkuNPAncPropertiesViewHolder.Z(list, b2Var, b2Var.V0());
                AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer = aISkuNPAncPropertiesViewHolder.b;
                if (aISkuNPSKUPropertiesFlatStyleContainer != null) {
                    aISkuNPSKUPropertiesFlatStyleContainer.setData(list);
                } else {
                    kotlin.jvm.internal.i.o("propsContainer");
                    throw null;
                }
            }
        }

        public static void U(AISkuNPAncPropertiesViewHolder aISkuNPAncPropertiesViewHolder, com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1184724861")) {
                iSurgeon.surgeon$dispatch("1184724861", new Object[]{aISkuNPAncPropertiesViewHolder, b2Var, list});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuNPAncPropertiesViewHolder, "this$0");
            if (list != null) {
                aISkuNPAncPropertiesViewHolder.Z(list, b2Var, b2Var.V0());
                AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer = aISkuNPAncPropertiesViewHolder.b;
                if (aISkuNPSKUPropertiesFlatStyleContainer != null) {
                    aISkuNPSKUPropertiesFlatStyleContainer.setData(list);
                } else {
                    kotlin.jvm.internal.i.o("propsContainer");
                    throw null;
                }
            }
        }

        public static void V(com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var, AISkuNPAncPropertiesViewHolder aISkuNPAncPropertiesViewHolder, Boolean bool) {
            List<GalaxySKUProperty> list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "465692940")) {
                iSurgeon.surgeon$dispatch("465692940", new Object[]{b2Var, aISkuNPAncPropertiesViewHolder, bool});
                return;
            }
            kotlin.jvm.internal.i.f(b2Var, "$vm");
            kotlin.jvm.internal.i.f(aISkuNPAncPropertiesViewHolder, "this$0");
            if (!kotlin.jvm.internal.i.a(bool, Boolean.TRUE) || (list = (List) b2Var.N0().f3().d()) == null) {
                return;
            }
            AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer = aISkuNPAncPropertiesViewHolder.b;
            if (aISkuNPSKUPropertiesFlatStyleContainer != null) {
                aISkuNPSKUPropertiesFlatStyleContainer.refreshNonSelectTipsUi(list, b2Var.O0(), b2Var.P0());
            } else {
                kotlin.jvm.internal.i.o("propsContainer");
                throw null;
            }
        }

        public static void W(com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var, AISkuNPAncPropertiesViewHolder aISkuNPAncPropertiesViewHolder, Boolean bool) {
            List<GalaxySKUProperty> list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1708666756")) {
                iSurgeon.surgeon$dispatch("1708666756", new Object[]{b2Var, aISkuNPAncPropertiesViewHolder, bool});
                return;
            }
            kotlin.jvm.internal.i.f(b2Var, "$vm");
            kotlin.jvm.internal.i.f(aISkuNPAncPropertiesViewHolder, "this$0");
            if (!kotlin.jvm.internal.i.a(bool, Boolean.TRUE) || (list = (List) b2Var.N0().f3().d()) == null) {
                return;
            }
            AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer = aISkuNPAncPropertiesViewHolder.b;
            if (aISkuNPSKUPropertiesFlatStyleContainer != null) {
                aISkuNPSKUPropertiesFlatStyleContainer.refreshNonSelectTipsUi(list, b2Var.O0(), b2Var.P0());
            } else {
                kotlin.jvm.internal.i.o("propsContainer");
                throw null;
            }
        }

        public final int X() {
            com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var;
            AISkuPanelViewModel aISkuPanelViewModelN0;
            LiveData<List<GalaxySKUProperty>> liveDataF3;
            List<GalaxySKUProperty> list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "462129712")) {
                return ((Integer) iSurgeon.surgeon$dispatch("462129712", new Object[]{this})).intValue();
            }
            try {
                if (this.b == null || (b2Var = this.e) == null || (aISkuPanelViewModelN0 = b2Var.N0()) == null || (liveDataF3 = aISkuPanelViewModelN0.f3()) == null || (list = (List) liveDataF3.d()) == null) {
                    Result.constructor-impl(kotlin.l.a);
                    return 0;
                }
                AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer = this.b;
                if (aISkuNPSKUPropertiesFlatStyleContainer != null) {
                    return aISkuNPSKUPropertiesFlatStyleContainer.getFrontSelectedPropViewsHeight(list);
                }
                kotlin.jvm.internal.i.o("propsContainer");
                throw null;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        /* JADX WARN: Type inference failed for: r3v10, types: [com.aliexpress.android.moduleaisku.ui.d1] */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.aliexpress.android.moduleaisku.ui.e1] */
        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var) {
            AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1142563000")) {
                iSurgeon.surgeon$dispatch("1142563000", new Object[]{this, b2Var});
                return;
            }
            if (b2Var != null) {
                this.e = b2Var;
                LinearLayout linearLayout = this.f;
                if (linearLayout.getChildCount() == 0) {
                    linearLayout.removeAllViews();
                    if (com.aliexpress.android.moduleaisku.util.z.a.e0((JSONObject) b2Var.N0().o2().d())) {
                        Context context = linearLayout.getContext();
                        kotlin.jvm.internal.i.e(context, "skuInfoContainer.context");
                        aISkuNPSKUPropertiesFlatStyleContainer = new AISkuNPSKUPropertiesFlatStyleContainer(context, new AISkuNPFlatStylePropertiesProvider$AISkuNPAncPropertiesViewHolder$onBind$1$1(b2Var.N0()), new AISkuNPFlatStylePropertiesProvider$AISkuNPAncPropertiesViewHolder$onBind$1$2(b2Var.N0()), S(), b2Var.T0(), b2Var.U0(), b2Var.X0(), null, new AISkuNPFlatStylePropertiesProvider$AISkuNPAncPropertiesViewHolder$onBind$1$3(b2Var.N0()), new AISkuCustomParam((String) b2Var.N0().F2().d(), b2Var.getComponent().getCompName(), false, 4, null), b2Var.S0(), 128, null);
                    } else {
                        Context context2 = linearLayout.getContext();
                        kotlin.jvm.internal.i.e(context2, "skuInfoContainer.context");
                        aISkuNPSKUPropertiesFlatStyleContainer = new AISkuNPSKUPropertiesFlatStyleContainer(context2, new AISkuNPFlatStylePropertiesProvider$AISkuNPAncPropertiesViewHolder$onBind$1$4(b2Var.N0()), new AISkuNPFlatStylePropertiesProvider$AISkuNPAncPropertiesViewHolder$onBind$1$5(b2Var.N0()), S(), b2Var.T0(), b2Var.U0(), b2Var.X0(), new AISkuNPFlatStylePropertiesProvider$AISkuNPAncPropertiesViewHolder$onBind$1$6(b2Var.N0()), null, new AISkuCustomParam((String) b2Var.N0().F2().d(), b2Var.getComponent().getCompName(), false, 4, null), null, 1280, null);
                    }
                    this.b = aISkuNPSKUPropertiesFlatStyleContainer;
                    aISkuNPSKUPropertiesFlatStyleContainer.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                    AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer2 = this.b;
                    if (aISkuNPSKUPropertiesFlatStyleContainer2 == null) {
                        kotlin.jvm.internal.i.o("propsContainer");
                        throw null;
                    }
                    linearLayout.addView(aISkuNPSKUPropertiesFlatStyleContainer2);
                }
                AISkuPanelViewModel aISkuPanelViewModelN0 = b2Var.N0();
                JSONObject jSONObjectV0 = b2Var.V0();
                aISkuPanelViewModelN0.J3(jSONObjectV0 != null ? jSONObjectV0.getString("defaultCountry") : null);
                List<GalaxySKUProperty> list = (List) b2Var.N0().f3().d();
                if (list != null) {
                    Z(list, b2Var, b2Var.V0());
                    AISkuNPSKUPropertiesFlatStyleContainer aISkuNPSKUPropertiesFlatStyleContainer3 = this.b;
                    if (aISkuNPSKUPropertiesFlatStyleContainer3 == null) {
                        kotlin.jvm.internal.i.o("propsContainer");
                        throw null;
                    }
                    aISkuNPSKUPropertiesFlatStyleContainer3.setData(list);
                }
                if (!com.aliexpress.android.moduleaisku.util.z.a.f1()) {
                    androidx.lifecycle.x owner = getOwner();
                    if (owner != null) {
                        b2Var.N0().f3().f(owner, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.f1
                            public final void onChanged(Object obj) {
                                AISkuNPFlatStylePropertiesProvider.AISkuNPAncPropertiesViewHolder.T(this.a, b2Var, (List) obj);
                            }
                        });
                        b2Var.N0().l3().f(owner, new androidx.lifecycle.f0(this) { // from class: com.aliexpress.android.moduleaisku.ui.g1
                            public final /* synthetic */ AISkuNPFlatStylePropertiesProvider.AISkuNPAncPropertiesViewHolder b;

                            {
                                this.b = this;
                            }

                            public final void onChanged(Object obj) {
                                AISkuNPFlatStylePropertiesProvider.AISkuNPAncPropertiesViewHolder.V(b2Var, this.b, (Boolean) obj);
                            }
                        });
                        return;
                    }
                    return;
                }
                androidx.lifecycle.x owner2 = getOwner();
                if (owner2 != null) {
                    d1 d1Var = this.c;
                    if (d1Var != null) {
                        b2Var.N0().f3().k(d1Var);
                    }
                    this.c = new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.d1
                        public final void onChanged(Object obj) {
                            AISkuNPFlatStylePropertiesProvider.AISkuNPAncPropertiesViewHolder.U(this.a, b2Var, (List) obj);
                        }
                    };
                    LiveData<List<GalaxySKUProperty>> liveDataF3 = b2Var.N0().f3();
                    d1 d1Var2 = this.c;
                    kotlin.jvm.internal.i.c(d1Var2);
                    liveDataF3.f(owner2, d1Var2);
                    e1 e1Var = this.d;
                    if (e1Var != null) {
                        b2Var.N0().l3().k(e1Var);
                    }
                    this.d = new androidx.lifecycle.f0(this) { // from class: com.aliexpress.android.moduleaisku.ui.e1
                        public final /* synthetic */ AISkuNPFlatStylePropertiesProvider.AISkuNPAncPropertiesViewHolder b;

                        {
                            this.b = this;
                        }

                        public final void onChanged(Object obj) {
                            AISkuNPFlatStylePropertiesProvider.AISkuNPAncPropertiesViewHolder.W(b2Var, this.b, (Boolean) obj);
                        }
                    };
                    com.aliexpress.android.moduleaisku.viewmodel.n2<Boolean> n2VarL3 = b2Var.N0().l3();
                    e1 e1Var2 = this.d;
                    kotlin.jvm.internal.i.c(e1Var2);
                    n2VarL3.f(owner2, e1Var2);
                }
            }
        }

        public final void Z(List<GalaxySKUProperty> list, com.aliexpress.android.moduleaisku.viewmodel.b2 b2Var, JSONObject jSONObject) {
            Object obj;
            String string;
            JSONObject jSONObject2;
            Object next;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-738179957")) {
                iSurgeon.surgeon$dispatch("-738179957", new Object[]{this, list, b2Var, jSONObject});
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

    public AISkuNPFlatStylePropertiesProvider(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643174992")) {
            return (AISkuNPAncPropertiesViewHolder) iSurgeon.surgeon$dispatch("1643174992", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558736, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuNPAncPropertiesViewHolder(viewB, this.a);
    }
}
