package com.aliexpress.android.moduleaisku.ui;

import android.app.Activity;
import android.content.Context;
import android.text.Spannable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarButtons;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarData;
import com.aliexpress.android.moduleaisku.data.bottombar.AISkuBottomBarRight;
import com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.types.findsimilar.FindSimilarRouteParams;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.AISkuSKUBottomBarView;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuAddToShopcartResultPdpExtend;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuGalaxyBottomBarVMV2;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.module.addon.anc.biz.components.search.ANCSearchVH;
import com.aliexpress.module.cart.dynamic_island.data.IslandAtmos;
import com.aliexpress.module.product.service.pojo.BottomBarBtnInfo;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.module.push.service.pojo.NotificationDialogConfig;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.setting.fragment.WalletSettingFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPANCBottomBarVHV2;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/AISkuGalaxyBottomBarVMV2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuNPANCBottomBarVHV2 extends AISkuNativeViewHolder<AISkuGalaxyBottomBarVMV2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public AISkuSKUBottomBarView b;
    public AISkuGalaxyBottomBarVMV2 c;
    public androidx.lifecycle.x d;

    @NotNull
    public final Activity e;

    @NotNull
    public final com.aliexpress.anc.core.container.f f;

    @NotNull
    public final com.aliexpress.anc.core.container.g g;

    public static final class a<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2111288001")) {
                iSurgeon.surgeon$dispatch("2111288001", new Object[]{this, t});
            }
        }
    }

    public static final class b<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final b a = new b();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "15752379")) {
                iSurgeon.surgeon$dispatch("15752379", new Object[]{this, t});
            }
        }
    }

    public static final class c<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final c a = new c();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1331908377")) {
                iSurgeon.surgeon$dispatch("-1331908377", new Object[]{this, t});
            }
        }
    }

    public static final class d<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final d a = new d();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "779381992")) {
                iSurgeon.surgeon$dispatch("779381992", new Object[]{this, t});
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuNPANCBottomBarVHV2(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view, wVar);
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        Context context = view.getContext();
        kotlin.jvm.internal.i.d(context, "null cannot be cast to non-null type android.app.Activity");
        this.e = (Activity) context;
        this.f = new com.aliexpress.anc.core.container.f(this, 1);
        this.g = new com.aliexpress.anc.core.container.g(this, 1);
    }

    public static void T(View view, AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, i70.c.a aVar) {
        ProductUltronDetail.RibbonInfo ribbonInfo;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1621823875")) {
            iSurgeon.surgeon$dispatch("-1621823875", new Object[]{aVar, aISkuNPANCBottomBarVHV2, view});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "$pageParams");
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        ProductUltronDetail productUltronDetailF = aVar.F();
        if (productUltronDetailF == null || (ribbonInfo = productUltronDetailF.footRibbonInfo) == null || (str = ribbonInfo.url) == null) {
            return;
        }
        ke.i.F("SKUSelecting", "Button_Ribbon_Click", (Map) null);
        androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) aISkuNPANCBottomBarVHV2).itemView, str);
    }

    public static void U(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1376783144")) {
            iSurgeon.surgeon$dispatch("1376783144", new Object[]{aISkuNPANCBottomBarVHV2, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCBottomBarVHV2.S();
        if (wVarS != null) {
            com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_BottomBar_share_Click", "bottombar", "share", null, 120);
        }
        com.aliexpress.android.moduleaisku.util.p pVar = com.aliexpress.android.moduleaisku.util.p.a;
        Context context = view.getContext();
        kotlin.jvm.internal.i.e(context, "it.context");
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        JSONObject jSONObject = (JSONObject) aISkuGalaxyBottomBarVMV2.N0().o2().d();
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) aISkuGalaxyBottomBarVMV3.N0().Q2().d();
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        i70.c.a aVarS1 = aISkuGalaxyBottomBarVMV4.s1();
        pVar.b(context, jSONObject, galaxySKUInfo, aVarS1 != null ? aVarS1.R() : null);
    }

    public static void V(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, Integer num) {
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051079504")) {
            iSurgeon.surgeon$dispatch("-1051079504", new Object[]{aISkuNPANCBottomBarVHV2, num});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        String string = null;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (kotlin.jvm.internal.i.a(aISkuGalaxyBottomBarVMV2.N0().G2().d(), Boolean.TRUE)) {
            AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
            if (aISkuSKUBottomBarView == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            kotlin.jvm.internal.i.e(num, "quantity");
            int iIntValue = num.intValue();
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            AISkuPanelViewModel aISkuPanelViewModelN0 = aISkuGalaxyBottomBarVMV3.N0();
            if (aISkuPanelViewModelN0 != null && (e0VarO2 = aISkuPanelViewModelN0.o2()) != null) {
                if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                    objD = e0VarO2.d();
                } else {
                    LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                    Object obj = linkedHashMap.get(JSONObject.class);
                    if (obj == null) {
                        obj = d0.a;
                        linkedHashMap.put(JSONObject.class, obj);
                    }
                    androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                    objD = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
                }
                JSONObject jSONObject2 = (JSONObject) objD;
                if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("i18n")) != null) {
                    string = jSONObject.getString("Added@Add_to_cart");
                }
            }
            aISkuSKUBottomBarView.updateAddedCountTextV2(iIntValue, string);
        }
    }

    public static void W(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257955055")) {
            iSurgeon.surgeon$dispatch("1257955055", new Object[]{aISkuNPANCBottomBarVHV2});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        com.alibaba.arch.i iVar = (com.alibaba.arch.i) aISkuGalaxyBottomBarVMV2.j1().d();
        if (kotlin.jvm.internal.i.a(iVar != null ? iVar.a : null, com.alibaba.arch.h.e)) {
            AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
            if (aISkuSKUBottomBarView != null) {
                aISkuSKUBottomBarView.setAddCartLoadingViewVisibility(true);
            } else {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
        }
    }

    public static void X(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, GalaxySKUPropertyValue[] galaxySKUPropertyValueArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1282621379")) {
            iSurgeon.surgeon$dispatch("1282621379", new Object[]{aISkuNPANCBottomBarVHV2, galaxySKUPropertyValueArr});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (!aISkuGalaxyBottomBarVMV2.N0().x1(true)) {
            aISkuNPANCBottomBarVHV2.x0();
            return;
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV3 != null) {
            aISkuNPANCBottomBarVHV2.w0((JSONObject) aISkuGalaxyBottomBarVMV3.N0().d2().d());
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    public static void Y(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, Ref.IntRef intRef, View view) {
        String string;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997726976")) {
            iSurgeon.surgeon$dispatch("1997726976", new Object[]{aISkuNPANCBottomBarVHV2, intRef, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (zVar.s1((JSONObject) aISkuGalaxyBottomBarVMV2.N0().o2().d())) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!aISkuGalaxyBottomBarVMV3.N0().x1(false)) {
                return;
            }
        }
        com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCBottomBarVHV2.S();
        if (wVarS != null) {
            com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BottomBar_qty_decrease", "bottombar", "qty_decrease", null, 120);
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        Integer num = (Integer) aISkuGalaxyBottomBarVMV4.t1().d();
        int iIntValue = (num == null ? 1 : num.intValue()) - 1;
        intRef.element = iIntValue;
        if (iIntValue >= 0) {
            if (iIntValue > 0) {
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV5 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV5 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuGalaxyBottomBarVMV5.N0().H2().m(Integer.valueOf(intRef.element));
            }
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV6 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV6 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuGalaxyBottomBarVMV6.K1(intRef.element);
            AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
            if (aISkuSKUBottomBarView == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            int i = intRef.element;
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV7 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV7 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            AISkuPanelViewModel aISkuPanelViewModelN0 = aISkuGalaxyBottomBarVMV7.N0();
            if (aISkuPanelViewModelN0 == null || (e0VarO2 = aISkuPanelViewModelN0.o2()) == null) {
                string = null;
            } else {
                if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                    objD = e0VarO2.d();
                } else {
                    LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                    Object obj = linkedHashMap.get(JSONObject.class);
                    if (obj == null) {
                        obj = a0.a;
                        linkedHashMap.put(JSONObject.class, obj);
                    }
                    androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                    objD = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
                }
                JSONObject jSONObject2 = (JSONObject) objD;
                if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("i18n")) == null) {
                    string = null;
                } else {
                    string = jSONObject.getString("Added@Add_to_cart");
                }
            }
            aISkuSKUBottomBarView.updateAddedCountTextV2(i, string);
            ConstraintLayout constraintLayout = aISkuNPANCBottomBarVHV2.b;
            if (constraintLayout == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            Runnable runnable = aISkuNPANCBottomBarVHV2.f;
            constraintLayout.removeCallbacks(runnable);
            ConstraintLayout constraintLayout2 = aISkuNPANCBottomBarVHV2.b;
            if (constraintLayout2 != null) {
                constraintLayout2.postDelayed(runnable, 500L);
            } else {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
        }
    }

    public static void Z(View view, AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, i70.c.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160466966")) {
            iSurgeon.surgeon$dispatch("160466966", new Object[]{aISkuNPANCBottomBarVHV2, aVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        kotlin.jvm.internal.i.f(aVar, "$pageParams");
        if (com.aliexpress.android.moduleaisku.util.z.a.B()) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            JSONObject fields = aISkuGalaxyBottomBarVMV2.getComponent().getFields();
            if (fields != null ? kotlin.jvm.internal.i.a(fields.getBoolean("localFake"), Boolean.TRUE) : false) {
                return;
            }
        }
        com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCBottomBarVHV2.S();
        if (wVarS != null) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_SKU_BuyNow_Click", null, "buynow", com.aliexpress.android.moduleaisku.util.o.a.c(aISkuGalaxyBottomBarVMV3.s1(), false), SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED);
        }
        u0(aISkuNPANCBottomBarVHV2, aVar, null, 6);
    }

    public static void a0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2088959371")) {
            iSurgeon.surgeon$dispatch("-2088959371", new Object[]{aISkuNPANCBottomBarVHV2, str});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        Context context = ((RecyclerView.ViewHolder) aISkuNPANCBottomBarVHV2).itemView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        AISkuAddCartToastActivity.INSTANCE.a(activity, str, aISkuNPANCBottomBarVHV2.S());
    }

    public static void b0(View view, AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, i70.c.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111199854")) {
            iSurgeon.surgeon$dispatch("-1111199854", new Object[]{aISkuNPANCBottomBarVHV2, aVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        kotlin.jvm.internal.i.f(aVar, "$pageParams");
        com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCBottomBarVHV2.S();
        if (wVarS != null) {
            com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_BottomBar_groupbuy_Click", "bottombar", "groupbuy", null, 120);
        }
        u0(aISkuNPANCBottomBarVHV2, aVar, null, 4);
    }

    public static void c0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1322430928")) {
            iSurgeon.surgeon$dispatch("-1322430928", new Object[]{aISkuNPANCBottomBarVHV2, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCBottomBarVHV2.S();
        if (wVarS != null) {
            com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_SKU_RemindMe_Click", null, "remindme", null, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE);
        }
        com.alibaba.droid.ripper.c.getServiceInstance(IPushService.class).checkNotificationSetting(view.getContext(), "Detail", (NotificationDialogConfig) null, new y(aISkuNPANCBottomBarVHV2));
    }

    public static void d0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, GalaxySKUInfo galaxySKUInfo) {
        Spannable spannableC;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        AISkuBottomBarRight right;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488723786")) {
            iSurgeon.surgeon$dispatch("488723786", new Object[]{aISkuNPANCBottomBarVHV2, galaxySKUInfo});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        if (galaxySKUInfo != null) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            com.aliexpress.android.moduleaisku.ui.component.bottombar.e eVar = (com.aliexpress.android.moduleaisku.ui.component.bottombar.e) aISkuGalaxyBottomBarVMV2.z1().d();
            if (eVar != null) {
                AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
                if (aISkuSKUBottomBarView == null) {
                    kotlin.jvm.internal.i.o("bottomBarView");
                    throw null;
                }
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                AISkuBottomBarData aISkuBottomBarDataO1 = aISkuGalaxyBottomBarVMV3.o1();
                aISkuSKUBottomBarView.setStateV2(eVar, (aISkuBottomBarDataO1 == null || (right = aISkuBottomBarDataO1.getRight()) == null) ? null : right.getButtonArrangement(), false);
            }
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            JSONObject jSONObject4 = (JSONObject) aISkuGalaxyBottomBarVMV4.N0().o2().d();
            JSONObject jSONObject5 = (jSONObject4 == null || (jSONObject = jSONObject4.getJSONObject("localSyncInfo")) == null || (jSONObject2 = jSONObject.getJSONObject("skuPriceMap")) == null || (jSONObject3 = jSONObject2.getJSONObject(String.valueOf(galaxySKUInfo.getSkuId()))) == null) ? null : jSONObject3.getJSONObject("price");
            String string = jSONObject5 != null ? jSONObject5.getString("displayPrice") : null;
            if (string != null && string.length() > 0) {
                AISkuSKUBottomBarView aISkuSKUBottomBarView2 = aISkuNPANCBottomBarVHV2.b;
                if (aISkuSKUBottomBarView2 != null) {
                    aISkuSKUBottomBarView2.updatePrice4GroupBuyBtn(null, string);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("bottomBarView");
                    throw null;
                }
            }
            String string2 = jSONObject5 != null ? jSONObject5.getString("priceLocalConfig") : null;
            String string3 = jSONObject5 != null ? jSONObject5.getString("sellPriceLocal") : null;
            if (string2 == null || string3 == null) {
                return;
            }
            vh0.a aVarE = new vh0.d("detail", string2, string3).e();
            String string4 = (aVarE == null || (spannableC = aVarE.c()) == null) ? null : spannableC.toString();
            if (string4 != null) {
                AISkuSKUBottomBarView aISkuSKUBottomBarView3 = aISkuNPANCBottomBarVHV2.b;
                if (aISkuSKUBottomBarView3 != null) {
                    aISkuSKUBottomBarView3.updatePrice4GroupBuyBtn(jSONObject5 != null ? jSONObject5.getString("secondPrice") : null, vh0.d.c.a(string4));
                } else {
                    kotlin.jvm.internal.i.o("bottomBarView");
                    throw null;
                }
            }
        }
    }

    public static void e0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, com.aliexpress.android.moduleaisku.ui.component.bottombar.e eVar) {
        Object objD;
        AISkuBottomBarRight right;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1882646292")) {
            iSurgeon.surgeon$dispatch("1882646292", new Object[]{aISkuNPANCBottomBarVHV2, eVar});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        String buttonArrangement = null;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        androidx.lifecycle.d0<com.aliexpress.android.moduleaisku.ui.component.bottombar.e> d0VarZ1 = aISkuGalaxyBottomBarVMV2.z1();
        ConstraintLayout constraintLayout = aISkuNPANCBottomBarVHV2.b;
        if (constraintLayout == null) {
            kotlin.jvm.internal.i.o("bottomBarView");
            throw null;
        }
        constraintLayout.setVisibility(0);
        if (d0VarZ1 == null || d0VarZ1.e()) {
            objD = d0VarZ1.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(com.aliexpress.android.moduleaisku.ui.component.bottombar.e.class);
            if (obj == null) {
                obj = c0.a;
                linkedHashMap.put(com.aliexpress.android.moduleaisku.ui.component.bottombar.e.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0VarZ1, f0Var, f0Var);
        }
        com.aliexpress.android.moduleaisku.ui.component.bottombar.e eVar2 = (com.aliexpress.android.moduleaisku.ui.component.bottombar.e) objD;
        if (eVar2 != null) {
            AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
            if (aISkuSKUBottomBarView == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            AISkuBottomBarData aISkuBottomBarDataO1 = aISkuGalaxyBottomBarVMV3.o1();
            if (aISkuBottomBarDataO1 != null && (right = aISkuBottomBarDataO1.getRight()) != null) {
                buttonArrangement = right.getButtonArrangement();
            }
            aISkuSKUBottomBarView.setStateV2(eVar2, buttonArrangement, false);
        }
    }

    public static void f0(View view, AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, i70.c.a aVar) {
        AISkuBottomBarButtons aISkuBottomBarButtons;
        AISkuBottomBarButtons.ExtraMap extraMap;
        AISkuBottomBarRight right;
        List<AISkuBottomBarButtons> buttons;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718200909")) {
            iSurgeon.surgeon$dispatch("-718200909", new Object[]{aISkuNPANCBottomBarVHV2, aVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        kotlin.jvm.internal.i.f(aVar, "$pageParams");
        com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCBottomBarVHV2.S();
        if (wVarS != null) {
            com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_BottomBar_solobuy_Click", "bottombar", "solobuy", null, 120);
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        String str = null;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        AISkuBottomBarData aISkuBottomBarDataO1 = aISkuGalaxyBottomBarVMV2.o1();
        if (aISkuBottomBarDataO1 == null || (right = aISkuBottomBarDataO1.getRight()) == null || (buttons = right.getButtons()) == null) {
            aISkuBottomBarButtons = null;
        } else {
            Iterator<T> it = buttons.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.i.a(((AISkuBottomBarButtons) next).type, "buyNow"));
            aISkuBottomBarButtons = (AISkuBottomBarButtons) next;
        }
        if (aISkuBottomBarButtons != null && (extraMap = aISkuBottomBarButtons.extraMap) != null) {
            str = extraMap.leftBottomSource;
        }
        u0(aISkuNPANCBottomBarVHV2, aVar, str, 2);
    }

    public static void g0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585664657")) {
            iSurgeon.surgeon$dispatch("1585664657", new Object[]{aISkuNPANCBottomBarVHV2, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        if (iVar.a.a()) {
            AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
            if (aISkuSKUBottomBarView != null) {
                aISkuSKUBottomBarView.setAddCartLoadingViewVisibility(false);
                return;
            } else {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
        }
        com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
        com.alibaba.arch.h hVar2 = iVar.a;
        if (kotlin.jvm.internal.i.a(hVar2, hVar)) {
            AISkuSKUBottomBarView aISkuSKUBottomBarView2 = aISkuNPANCBottomBarVHV2.b;
            if (aISkuSKUBottomBarView2 != null) {
                aISkuSKUBottomBarView2.setAddCartLoadingViewVisibility(false);
                return;
            } else {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
        }
        if (kotlin.jvm.internal.i.a(hVar2, com.alibaba.arch.h.e)) {
            ConstraintLayout constraintLayout = aISkuNPANCBottomBarVHV2.b;
            if (constraintLayout == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            Runnable runnable = aISkuNPANCBottomBarVHV2.g;
            constraintLayout.removeCallbacks(runnable);
            ConstraintLayout constraintLayout2 = aISkuNPANCBottomBarVHV2.b;
            if (constraintLayout2 != null) {
                constraintLayout2.postDelayed(runnable, 300L);
            } else {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
        }
    }

    public static void h0(JSONObject jSONObject, JSONArray jSONArray, AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, String str, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1957137837")) {
            iSurgeon.surgeon$dispatch("-1957137837", new Object[]{jSONObject, jSONArray, aISkuNPANCBottomBarVHV2, str, list});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        Boolean bool = jSONObject != null ? jSONObject.getBoolean("needMergeCart") : null;
        if (jSONArray == null || !(!jSONArray.isEmpty())) {
            AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
            if (aISkuSKUBottomBarView != null) {
                AISkuSKUBottomBarView.setupBottomTipsFlipper$default(aISkuSKUBottomBarView, list, null, 2, null);
                return;
            } else {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(jSONArray));
        for (Object obj : jSONArray) {
            JSONObject jSONObject2 = obj instanceof JSONObject ? (JSONObject) obj : null;
            arrayList.add(jSONObject2 != null ? jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null);
        }
        Boolean bool2 = jSONObject.getBoolean("highPriority");
        ArrayList arrayList2 = new ArrayList();
        if (kotlin.jvm.internal.i.a(bool, Boolean.TRUE)) {
            kotlin.jvm.internal.i.e(bool2, "highPriority");
            if (bool2.booleanValue()) {
                arrayList2.addAll(kotlin.collections.y.j0(arrayList));
                kotlin.jvm.internal.i.e(list, "it");
                arrayList2.addAll(kotlin.collections.y.j0(list));
            } else {
                kotlin.jvm.internal.i.e(list, "it");
                arrayList2.addAll(kotlin.collections.y.j0(list));
                arrayList2.addAll(kotlin.collections.y.j0(arrayList));
            }
        } else {
            arrayList2.addAll(kotlin.collections.y.j0(arrayList));
        }
        AISkuSKUBottomBarView aISkuSKUBottomBarView2 = aISkuNPANCBottomBarVHV2.b;
        if (aISkuSKUBottomBarView2 == null) {
            kotlin.jvm.internal.i.o("bottomBarView");
            throw null;
        }
        aISkuSKUBottomBarView2.setupBottomTipsFlipper(arrayList2, str);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x013a  */
    public static void j0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, Ref.IntRef intRef, View view) {
        String string;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "771481185")) {
            iSurgeon.surgeon$dispatch("771481185", new Object[]{aISkuNPANCBottomBarVHV2, intRef, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (zVar.s1((JSONObject) aISkuGalaxyBottomBarVMV2.N0().o2().d())) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!aISkuGalaxyBottomBarVMV3.N0().x1(false)) {
                return;
            }
        }
        com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCBottomBarVHV2.S();
        if (wVarS != null) {
            com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BottomBar_qty_increase", "bottombar", "qty_increase", null, 120);
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        Integer num = (Integer) aISkuGalaxyBottomBarVMV4.t1().d();
        int iIntValue = (num == null ? 1 : num.intValue()) + 1;
        intRef.element = iIntValue;
        if (iIntValue > 0) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV5 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuGalaxyBottomBarVMV5.N0().P3();
            IntRange intRangeE = kotlin.ranges.h.e(1, intRef.element);
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV6 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV6 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            Integer num2 = (Integer) aISkuGalaxyBottomBarVMV6.N0().x2().d();
            if (num2 != null && intRangeE.contains(num2.intValue())) {
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV7 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV7 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                androidx.lifecycle.e0<String> e0VarK3 = aISkuGalaxyBottomBarVMV7.N0().k3();
                String string2 = com.aidc.immortal.a.a.getString(2131890940);
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV8 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV8 != null) {
                    e0VarK3.m(com.aliexpress.android.moduleaisku.util.j.a(string2, aISkuGalaxyBottomBarVMV8.N0().x2().d()));
                    return;
                } else {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }
            AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
            if (aISkuSKUBottomBarView == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            int i = intRef.element;
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV9 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV9 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            AISkuPanelViewModel aISkuPanelViewModelN0 = aISkuGalaxyBottomBarVMV9.N0();
            if (aISkuPanelViewModelN0 == null || (e0VarO2 = aISkuPanelViewModelN0.o2()) == null) {
                string = null;
            } else {
                if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                    objD = e0VarO2.d();
                } else {
                    LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                    Object obj = linkedHashMap.get(JSONObject.class);
                    if (obj == null) {
                        obj = z.a;
                        linkedHashMap.put(JSONObject.class, obj);
                    }
                    androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                    objD = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
                }
                JSONObject jSONObject2 = (JSONObject) objD;
                if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("i18n")) == null) {
                    string = null;
                } else {
                    string = jSONObject.getString("Added@Add_to_cart");
                }
            }
            aISkuSKUBottomBarView.updateAddedCountTextV2(i, string);
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV10 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV10 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuGalaxyBottomBarVMV10.N0().H2().m(Integer.valueOf(intRef.element));
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV11 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV11 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuGalaxyBottomBarVMV11.K1(intRef.element);
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV12 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV12 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuGalaxyBottomBarVMV12.N0().k2().m(Boolean.TRUE);
            ConstraintLayout constraintLayout = aISkuNPANCBottomBarVHV2.b;
            if (constraintLayout == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            Runnable runnable = aISkuNPANCBottomBarVHV2.f;
            constraintLayout.removeCallbacks(runnable);
            ConstraintLayout constraintLayout2 = aISkuNPANCBottomBarVHV2.b;
            if (constraintLayout2 != null) {
                constraintLayout2.postDelayed(runnable, 500L);
            } else {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:238:0x032f  */
    /* JADX WARN: Code duplicated, block: B:244:0x033e  */
    /* JADX WARN: Code duplicated, block: B:246:0x0342  */
    /* JADX WARN: Code duplicated, block: B:269:0x038c  */
    /* JADX WARN: Code duplicated, block: B:271:0x0390  */
    /* JADX WARN: Code duplicated, block: B:274:0x039b  */
    /* JADX WARN: Code duplicated, block: B:276:0x039f  */
    /* JADX WARN: Code duplicated, block: B:278:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:281:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:283:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:285:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:307:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    public static void k0(View view, AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, i70.c.a aVar) {
        Object objD;
        Object objD2;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4;
        String string;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD3;
        Object objD4;
        Object objD5;
        String strB;
        Activity activity;
        GalaxyAmount displayPrice;
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "553465911")) {
            iSurgeon.surgeon$dispatch("553465911", new Object[]{aISkuNPANCBottomBarVHV2, aVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        kotlin.jvm.internal.i.f(aVar, "$pageParams");
        if (com.aliexpress.android.moduleaisku.util.z.a.B()) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV5 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            JSONObject fields = aISkuGalaxyBottomBarVMV5.getComponent().getFields();
            if (fields != null ? kotlin.jvm.internal.i.a(fields.getBoolean("localFake"), Boolean.TRUE) : false) {
                return;
            }
        }
        com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCBottomBarVHV2.S();
        com.aliexpress.android.moduleaisku.util.o oVar = com.aliexpress.android.moduleaisku.util.o.a;
        if (wVarS != null) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV6 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV6 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            i70.c.a aVarS1 = aISkuGalaxyBottomBarVMV6.s1();
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV7 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV7 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (aISkuGalaxyBottomBarVMV7.N0().z2()) {
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV8 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV8 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                i70.a aVar2 = (i70.a) aISkuGalaxyBottomBarVMV8.N0().c2().d();
                if (aVar2 != null && aVar2.d()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_SKU_AddToCart_Click", null, "addtocart", oVar.c(aVarS1, z), SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED);
            kotlin.l lVar = kotlin.l.a;
        }
        String strX = aVar.x();
        if (strX == null) {
            strX = "from_detail";
        }
        String str = strX;
        String strG = aVar.G();
        String str2 = InitSecurityBridge.BLANK_STRING;
        String str3 = strG == null ? InitSecurityBridge.BLANK_STRING : strG;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV9 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV9 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        LiveData<GalaxySKUInfo> liveDataV1 = aISkuGalaxyBottomBarVMV9.v1();
        if (!(liveDataV1 instanceof androidx.lifecycle.d0) || liveDataV1.e()) {
            objD = liveDataV1.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(GalaxySKUInfo.class);
            if (obj == null) {
                obj = e0.a;
                linkedHashMap.put(GalaxySKUInfo.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = bc0.c.a(liveDataV1, f0Var, f0Var);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
        long skuId = galaxySKUInfo != null ? galaxySKUInfo.getSkuId() : 0L;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV10 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV10 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        LiveData<GalaxySKUInfo> liveDataV2 = aISkuGalaxyBottomBarVMV10.v1();
        if (!(liveDataV2 instanceof androidx.lifecycle.d0) || liveDataV2.e()) {
            objD2 = liveDataV2.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap2.get(GalaxySKUInfo.class);
            if (obj2 == null) {
                obj2 = f0.a;
                linkedHashMap2.put(GalaxySKUInfo.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = bc0.c.a(liveDataV2, f0Var2, f0Var2);
        }
        GalaxySKUInfo galaxySKUInfo2 = (GalaxySKUInfo) objD2;
        String str4 = (galaxySKUInfo2 == null || (displayPrice = galaxySKUInfo2.getDisplayPrice()) == null) ? null : displayPrice.amountCent;
        oVar.a(skuId, str, str3, str4 != null ? str4.toString() : null);
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV11 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV11 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aISkuGalaxyBottomBarVMV11.H1()) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV12 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV12 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!aISkuGalaxyBottomBarVMV12.N0().x1(false) || aISkuNPANCBottomBarVHV2.t0()) {
                return;
            }
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV13 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV13 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuGalaxyBottomBarVMV13.I1(aVar.d());
            Context context = view.getContext();
            activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.finish();
                kotlin.l lVar2 = kotlin.l.a;
                return;
            }
            return;
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV14 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV14 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aISkuGalaxyBottomBarVMV14.B1()) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV15 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV15 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!aISkuGalaxyBottomBarVMV15.N0().x1(false) || aISkuNPANCBottomBarVHV2.t0()) {
                return;
            }
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV16 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV16 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuGalaxyBottomBarVMV16.Y0();
            Context context2 = view.getContext();
            activity = context2 instanceof Activity ? (Activity) context2 : null;
            if (activity != null) {
                activity.finish();
                kotlin.l lVar3 = kotlin.l.a;
                return;
            }
            return;
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV17 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV17 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aISkuGalaxyBottomBarVMV17.D1()) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV18 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV18 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!aISkuGalaxyBottomBarVMV18.N0().x1(false) || aISkuNPANCBottomBarVHV2.t0()) {
                return;
            }
            Context context3 = view.getContext();
            Activity activity2 = context3 instanceof Activity ? (Activity) context3 : null;
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV19 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV19 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (aISkuGalaxyBottomBarVMV19.F1()) {
                if (activity2 != null) {
                    AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV20 = aISkuNPANCBottomBarVHV2.c;
                    if (aISkuGalaxyBottomBarVMV20 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    aISkuGalaxyBottomBarVMV20.a1(activity2);
                    kotlin.l lVar4 = kotlin.l.a;
                    return;
                }
                return;
            }
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV21 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV21 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (aISkuGalaxyBottomBarVMV21.E1()) {
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV22 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV22 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuGalaxyBottomBarVMV22.Z0();
            } else {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV23 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV23 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                LiveData<GalaxySKUInfo> liveDataV3 = aISkuGalaxyBottomBarVMV23.v1();
                if (!(liveDataV3 instanceof androidx.lifecycle.d0) || liveDataV3.e()) {
                    objD4 = liveDataV3.d();
                } else {
                    LinkedHashMap linkedHashMap4 = com.alibaba.arch.lifecycle.d.a;
                    Object obj3 = linkedHashMap4.get(GalaxySKUInfo.class);
                    if (obj3 == null) {
                        obj3 = g0.a;
                        linkedHashMap4.put(GalaxySKUInfo.class, obj3);
                    }
                    androidx.lifecycle.f0 f0Var3 = (androidx.lifecycle.f0) obj3;
                    objD4 = bc0.c.a(liveDataV3, f0Var3, f0Var3);
                }
                GalaxySKUInfo galaxySKUInfo3 = (GalaxySKUInfo) objD4;
                if (galaxySKUInfo3 != null && (strB = t.b(galaxySKUInfo3)) != null) {
                    str2 = strB;
                }
                linkedHashMap3.put("skuId", str2);
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV24 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV24 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                androidx.lifecycle.d0<Integer> d0VarT1 = aISkuGalaxyBottomBarVMV24.t1();
                if (!(d0VarT1 != null) || d0VarT1.e()) {
                    objD5 = d0VarT1.d();
                } else {
                    LinkedHashMap linkedHashMap5 = com.alibaba.arch.lifecycle.d.a;
                    Object obj4 = linkedHashMap5.get(Integer.class);
                    if (obj4 == null) {
                        obj4 = h0.a;
                        linkedHashMap5.put(Integer.class, obj4);
                    }
                    androidx.lifecycle.f0 f0Var4 = (androidx.lifecycle.f0) obj4;
                    objD5 = aq0.a0.a(d0VarT1, f0Var4, f0Var4);
                }
                Integer num = (Integer) objD5;
                linkedHashMap3.put("quantity", String.valueOf(num != null ? num.intValue() : 1));
                EventCenter.b().d(EventBean.build(EventType.build("nn_product_add_to_cart".concat(str3), 2193), linkedHashMap3));
            }
            if (activity2 != null) {
                activity2.finish();
                kotlin.l lVar5 = kotlin.l.a;
                return;
            }
            return;
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV25 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV25 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aISkuGalaxyBottomBarVMV25.A1()) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV26 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV26 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            AISkuPanelViewModel aISkuPanelViewModelN0 = aISkuGalaxyBottomBarVMV26.N0();
            if (aISkuPanelViewModelN0 == null || (e0VarO2 = aISkuPanelViewModelN0.o2()) == null) {
                string = null;
            } else {
                if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                    objD3 = e0VarO2.d();
                } else {
                    LinkedHashMap linkedHashMap6 = com.alibaba.arch.lifecycle.d.a;
                    Object obj5 = linkedHashMap6.get(JSONObject.class);
                    if (obj5 == null) {
                        obj5 = i0.a;
                        linkedHashMap6.put(JSONObject.class, obj5);
                    }
                    androidx.lifecycle.f0 f0Var5 = (androidx.lifecycle.f0) obj5;
                    objD3 = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var5, f0Var5);
                }
                JSONObject jSONObject = (JSONObject) objD3;
                if (jSONObject != null) {
                    string = jSONObject.getString("subScene");
                } else {
                    string = null;
                }
            }
            if (kotlin.jvm.internal.i.a(string, "searchScene")) {
                aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV2 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (!aISkuGalaxyBottomBarVMV2.G1()) {
                    aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
                    if (aISkuGalaxyBottomBarVMV3 != null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    if (aISkuGalaxyBottomBarVMV3.N0().x1(false)) {
                        aISkuGalaxyBottomBarVMV4 = aISkuNPANCBottomBarVHV2.c;
                        if (aISkuGalaxyBottomBarVMV4 != null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        Context context4 = ((RecyclerView.ViewHolder) aISkuNPANCBottomBarVHV2).itemView.getContext();
                        aISkuGalaxyBottomBarVMV4.d1(context4 instanceof Activity ? (Activity) context4 : null);
                        return;
                    }
                    return;
                }
            }
        } else {
            aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV2 != null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!aISkuGalaxyBottomBarVMV2.G1()) {
                aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV3 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (aISkuGalaxyBottomBarVMV3.N0().x1(false)) {
                    return;
                }
                aISkuGalaxyBottomBarVMV4 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV4 != null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                Context context5 = ((RecyclerView.ViewHolder) aISkuNPANCBottomBarVHV2).itemView.getContext();
                aISkuGalaxyBottomBarVMV4.d1(context5 instanceof Activity ? (Activity) context5 : null);
                return;
            }
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV27 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV27 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (!aISkuGalaxyBottomBarVMV27.N0().x1(false) || aISkuNPANCBottomBarVHV2.t0()) {
            return;
        }
        Context context6 = view.getContext();
        Activity activity3 = context6 instanceof Activity ? (Activity) context6 : null;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV28 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV28 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aISkuGalaxyBottomBarVMV28.b1();
        b.b.b("finish_activity", SecExceptionCode.SEC_ERROR_LBSRISK, EventCenter.b());
        if (activity3 != null) {
            activity3.finish();
            kotlin.l lVar6 = kotlin.l.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    public static void l0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, Integer num) {
        String string;
        Object objD;
        Object objD2;
        JSONObject jSONObject;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982071765")) {
            iSurgeon.surgeon$dispatch("982071765", new Object[]{aISkuNPANCBottomBarVHV2, num});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        androidx.lifecycle.e0<JSONObject> e0VarO2 = aISkuGalaxyBottomBarVMV2.N0().o2();
        if (e0VarO2 == null) {
            string = null;
        } else {
            if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                objD2 = e0VarO2.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(JSONObject.class);
                if (obj == null) {
                    obj = j0.a;
                    linkedHashMap.put(JSONObject.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD2 = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
            }
            JSONObject jSONObject2 = (JSONObject) objD2;
            if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("i18n")) == null) {
                string = null;
            } else {
                string = jSONObject.getString("sku_out_of_stock");
            }
        }
        boolean z2 = num == null || num.intValue() < 1;
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (zVar.s1((JSONObject) aISkuGalaxyBottomBarVMV3.N0().o2().d())) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            GalaxySKUInfo galaxySKUInfoS2 = aISkuGalaxyBottomBarVMV4.N0().s2();
            if (galaxySKUInfoS2 == null || galaxySKUInfoS2.getSalable()) {
                z = false;
            }
        } else {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV5 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            LiveData<GalaxySKUInfo> liveDataV1 = aISkuGalaxyBottomBarVMV5.v1();
            if (!(liveDataV1 instanceof androidx.lifecycle.d0) || liveDataV1.e()) {
                objD = liveDataV1.d();
            } else {
                LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                Object obj2 = linkedHashMap2.get(GalaxySKUInfo.class);
                if (obj2 == null) {
                    obj2 = k0.a;
                    linkedHashMap2.put(GalaxySKUInfo.class, obj2);
                }
                androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                objD = bc0.c.a(liveDataV1, f0Var2, f0Var2);
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
            if (galaxySKUInfo == null || galaxySKUInfo.getSalable()) {
                z = false;
            }
        }
        if ((z2 || z) && string != null && string.length() > 0) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV6 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV6 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!zVar.c0((JSONObject) aISkuGalaxyBottomBarVMV6.N0().o2().d())) {
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV7 = aISkuNPANCBottomBarVHV2.c;
                if (aISkuGalaxyBottomBarVMV7 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (!zVar.a0((JSONObject) aISkuGalaxyBottomBarVMV7.N0().o2().d())) {
                    AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
                    if (aISkuSKUBottomBarView == null) {
                        kotlin.jvm.internal.i.o("bottomBarView");
                        throw null;
                    }
                    aISkuSKUBottomBarView.getMTvStockInfo().setText(string);
                    AISkuSKUBottomBarView aISkuSKUBottomBarView2 = aISkuNPANCBottomBarVHV2.b;
                    if (aISkuSKUBottomBarView2 != null) {
                        aISkuSKUBottomBarView2.getMTvStockInfo().setVisibility(0);
                        return;
                    } else {
                        kotlin.jvm.internal.i.o("bottomBarView");
                        throw null;
                    }
                }
            }
        }
        AISkuSKUBottomBarView aISkuSKUBottomBarView3 = aISkuNPANCBottomBarVHV2.b;
        if (aISkuSKUBottomBarView3 != null) {
            aISkuSKUBottomBarView3.getMTvStockInfo().setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("bottomBarView");
            throw null;
        }
    }

    public static void m0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, i70.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1954401887")) {
            iSurgeon.surgeon$dispatch("1954401887", new Object[]{aISkuNPANCBottomBarVHV2, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 != null) {
            aISkuNPANCBottomBarVHV2.w0((JSONObject) aISkuGalaxyBottomBarVMV2.N0().d2().d());
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static void n0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1639968272")) {
            iSurgeon.surgeon$dispatch("1639968272", new Object[]{aISkuNPANCBottomBarVHV2});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        AISkuPanelViewModel aISkuPanelViewModelN0 = aISkuGalaxyBottomBarVMV2.N0();
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV3 != null) {
            aISkuPanelViewModelN0.s1(aISkuGalaxyBottomBarVMV3.r1());
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static void o0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-969799457")) {
            iSurgeon.surgeon$dispatch("-969799457", new Object[]{aISkuNPANCBottomBarVHV2, bool});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
        kotlin.jvm.internal.i.e(bool, "it");
        if (bool.booleanValue()) {
            AISkuSKUBottomBarView aISkuSKUBottomBarView = aISkuNPANCBottomBarVHV2.b;
            if (aISkuSKUBottomBarView != null) {
                aISkuSKUBottomBarView.refreshFusionView();
            } else {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
        }
    }

    public static void p0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1470174759")) {
            iSurgeon.surgeon$dispatch("1470174759", new Object[]{aISkuNPANCBottomBarVHV2, jSONObject});
        } else {
            kotlin.jvm.internal.i.f(aISkuNPANCBottomBarVHV2, "this$0");
            aISkuNPANCBottomBarVHV2.w0(jSONObject);
        }
    }

    public static final void r0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2) {
        aISkuNPANCBottomBarVHV2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1166004380")) {
            iSurgeon.surgeon$dispatch("-1166004380", new Object[]{aISkuNPANCBottomBarVHV2});
            return;
        }
        if (!j61.a.b().k()) {
            bg0.a.b(aISkuNPANCBottomBarVHV2.e, new x(aISkuNPANCBottomBarVHV2));
            return;
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 != null) {
            aISkuGalaxyBottomBarVMV2.L1();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    public static final void s0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2) {
        String imgPath;
        GalaxySKUPropertyValue galaxySKUPropertyValue;
        kotlin.l lVar;
        int i = 0;
        aISkuNPANCBottomBarVHV2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-264621480")) {
            iSurgeon.surgeon$dispatch("-264621480", new Object[]{aISkuNPANCBottomBarVHV2});
            return;
        }
        try {
            com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCBottomBarVHV2.S();
            if (wVarS != null) {
                com.aliexpress.android.moduleaisku.util.w.c(wVarS, "Page_SKUSelecting_BDG_findsimilar_Btn_Click", "bottombar", "findsimilar", null, 120);
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        JSONObject jSONObject = (JSONObject) aISkuGalaxyBottomBarVMV2.N0().o2().d();
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        GalaxySKUPropertyValue[] galaxySKUPropertyValueArr = (GalaxySKUPropertyValue[]) aISkuGalaxyBottomBarVMV3.N0().g2().d();
        if (galaxySKUPropertyValueArr != null) {
            int length = galaxySKUPropertyValueArr.length;
            while (true) {
                if (i < length) {
                    galaxySKUPropertyValue = galaxySKUPropertyValueArr[i];
                    if (galaxySKUPropertyValue != null && galaxySKUPropertyValue.hasImage()) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    galaxySKUPropertyValue = null;
                    break;
                }
            }
            if (galaxySKUPropertyValue != null) {
                imgPath = galaxySKUPropertyValue.getImgPath();
            } else {
                imgPath = null;
            }
        } else {
            imgPath = null;
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        i70.c.a aVarS1 = aISkuGalaxyBottomBarVMV4.s1();
        String strR = aVarS1 != null ? aVarS1.R() : null;
        t70.c cVar = t70.c.a;
        FindSimilarRouteParams findSimilarRouteParamsB = cVar.b(jSONObject, strR, imgPath);
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV5 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV5 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) aISkuGalaxyBottomBarVMV5.N0().Q2().d();
        String strB = galaxySKUInfo != null ? t.b(galaxySKUInfo) : null;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV6 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV6 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        Integer num = (Integer) aISkuGalaxyBottomBarVMV6.N0().T2().d();
        String skuId = findSimilarRouteParamsB.getSkuId();
        String str = skuId == null ? strB : skuId;
        Integer skuStock = findSimilarRouteParamsB.getSkuStock();
        FindSimilarRouteParams findSimilarRouteParamsCopy$default = FindSimilarRouteParams.copy$default(findSimilarRouteParamsB, str, skuStock == null ? num : skuStock, null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, null);
        Nav.d(((RecyclerView.ViewHolder) aISkuNPANCBottomBarVHV2).itemView.getContext()).C(cVar.a(findSimilarRouteParamsCopy$default)).z(cVar.c(findSimilarRouteParamsCopy$default));
    }

    public static void u0(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, i70.c.a aVar, String str, int i) {
        Object objD;
        Object objD2;
        GalaxyAmount displayPrice;
        boolean z = (i & 2) == 0;
        String str2 = (i & 4) != 0 ? null : str;
        aISkuNPANCBottomBarVHV2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626172212")) {
            iSurgeon.surgeon$dispatch("-626172212", new Object[]{aISkuNPANCBottomBarVHV2, aVar, Boolean.valueOf(z), str2});
            return;
        }
        com.aliexpress.android.moduleaisku.util.o oVar = com.aliexpress.android.moduleaisku.util.o.a;
        oVar.g("EDG_SKUBuynow");
        String strX = aVar.x();
        if (strX == null) {
            strX = "from_detail";
        }
        String str3 = strX;
        String strG = aVar.G();
        if (strG == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        String str4 = strG;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        LiveData<GalaxySKUInfo> liveDataV1 = aISkuGalaxyBottomBarVMV2.v1();
        if (!(liveDataV1 instanceof androidx.lifecycle.d0) || liveDataV1.e()) {
            objD = liveDataV1.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(GalaxySKUInfo.class);
            if (obj == null) {
                obj = u.a;
                linkedHashMap.put(GalaxySKUInfo.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = bc0.c.a(liveDataV1, f0Var, f0Var);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
        long skuId = galaxySKUInfo != null ? galaxySKUInfo.getSkuId() : 0L;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        LiveData<GalaxySKUInfo> liveDataV2 = aISkuGalaxyBottomBarVMV3.v1();
        if (!(liveDataV2 instanceof androidx.lifecycle.d0) || liveDataV2.e()) {
            objD2 = liveDataV2.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap2.get(GalaxySKUInfo.class);
            if (obj2 == null) {
                obj2 = v.a;
                linkedHashMap2.put(GalaxySKUInfo.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = bc0.c.a(liveDataV2, f0Var2, f0Var2);
        }
        GalaxySKUInfo galaxySKUInfo2 = (GalaxySKUInfo) objD2;
        String str5 = (galaxySKUInfo2 == null || (displayPrice = galaxySKUInfo2.getDisplayPrice()) == null) ? null : displayPrice.amountCent;
        oVar.d(skuId, str3, str4, str5 != null ? str5.toString() : null);
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aISkuGalaxyBottomBarVMV4.N0().x1(false)) {
            if (!j61.a.b().k()) {
                bg0.a.c(aISkuNPANCBottomBarVHV2.e, android.taobao.windvane.jsbridge.c.a(PhotoPickerActivity.BIZ_CODE, "order", "source", "Detail"), new w(aISkuNPANCBottomBarVHV2, z, str2));
                return;
            }
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV5 = aISkuNPANCBottomBarVHV2.c;
            if (aISkuGalaxyBottomBarVMV5 != null) {
                aISkuGalaxyBottomBarVMV5.e1(str2, z);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public final boolean t0() {
        Object objD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424457448")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1424457448", new Object[]{this})).booleanValue();
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = this.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        LiveData<GalaxySKUInfo> liveDataV1 = aISkuGalaxyBottomBarVMV2.v1();
        if (!(liveDataV1 instanceof androidx.lifecycle.d0) || liveDataV1.e()) {
            objD = liveDataV1.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(GalaxySKUInfo.class);
            if (obj == null) {
                obj = a.a;
                linkedHashMap.put(GalaxySKUInfo.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = bc0.c.a(liveDataV1, f0Var, f0Var);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD;
        return !(galaxySKUInfo != null ? galaxySKUInfo.getSalable() : false);
    }

    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2) {
        Object objD;
        com.aliexpress.android.moduleaisku.util.w wVarS;
        AISkuBottomBarRight right;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-518825325")) {
            iSurgeon.surgeon$dispatch("-518825325", new Object[]{this, aISkuGalaxyBottomBarVMV2});
            return;
        }
        if (aISkuGalaxyBottomBarVMV2 == null) {
            return;
        }
        this.c = aISkuGalaxyBottomBarVMV2;
        androidx.lifecycle.x owner = getOwner();
        if (owner == null) {
            return;
        }
        this.d = owner;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1420835561")) {
            iSurgeon2.surgeon$dispatch("1420835561", new Object[]{this});
        } else {
            Object objFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(2131362363);
            kotlin.jvm.internal.i.e(objFindViewById, "itemView.findViewById(R.id.bottom_bar)");
            this.b = (AISkuSKUBottomBarView) objFindViewById;
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3 = this.c;
            if (aISkuGalaxyBottomBarVMV3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            final i70.c.a aVarD2 = aISkuGalaxyBottomBarVMV3.N0().D2();
            AISkuSKUBottomBarView aISkuSKUBottomBarView = this.b;
            if (aISkuSKUBottomBarView == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView.setTracker(S());
            AISkuSKUBottomBarView aISkuSKUBottomBarView2 = this.b;
            if (aISkuSKUBottomBarView2 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView2.setRemindMeClick(new com.aliexpress.android.moduleaidetail.ui.bottombar.n0(this, 1));
            AISkuSKUBottomBarView aISkuSKUBottomBarView3 = this.b;
            if (aISkuSKUBottomBarView3 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView3.setAddToCartClick(new l(this, aVarD2, 0));
            AISkuSKUBottomBarView aISkuSKUBottomBarView4 = this.b;
            if (aISkuSKUBottomBarView4 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView4.setBuyNowClick(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            AISkuNPANCBottomBarVHV2.Z(view, (AISkuNPANCBottomBarVHV2) this, (i70.c.a) aVarD2);
                            break;
                        default:
                            vl0.b.w((IslandAtmos) this, (vl0.b) aVarD2, view);
                            break;
                    }
                }
            });
            AISkuSKUBottomBarView aISkuSKUBottomBarView5 = this.b;
            if (aISkuSKUBottomBarView5 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView5.setFindSimilarBtnClickFunc(new AISkuNPANCBottomBarVHV2$setupBottomBar$4(this));
            AISkuSKUBottomBarView aISkuSKUBottomBarView6 = this.b;
            if (aISkuSKUBottomBarView6 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView6.setGroupBuyNormalClick(new n(this, aVarD2, 0));
            AISkuSKUBottomBarView aISkuSKUBottomBarView7 = this.b;
            if (aISkuSKUBottomBarView7 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView7.setGroupBuyClick(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            AISkuNPANCBottomBarVHV2.b0(view, (AISkuNPANCBottomBarVHV2) this, (i70.c.a) aVarD2);
                            break;
                        default:
                            ANCSearchVH.VH.U((Context) this, (ANCSearchVH) aVarD2, view);
                            break;
                    }
                }
            });
            AISkuSKUBottomBarView aISkuSKUBottomBarView8 = this.b;
            if (aISkuSKUBottomBarView8 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView8.setGroupBuyShareClick(new be1.q(this, 2));
            AISkuSKUBottomBarView aISkuSKUBottomBarView9 = this.b;
            if (aISkuSKUBottomBarView9 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView9.setRibbonClick(new ad1.b(aVarD2, this, 1));
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4 = this.c;
            if (aISkuGalaxyBottomBarVMV4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            Integer num = (Integer) aISkuGalaxyBottomBarVMV4.t1().d();
            if (num == null) {
                num = 1;
            }
            int iIntValue = num.intValue();
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = iIntValue;
            AISkuSKUBottomBarView aISkuSKUBottomBarView10 = this.b;
            if (aISkuSKUBottomBarView10 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView10.setPlusQuantityClick(new com.alibaba.global.payment.ui.viewholder2.b0(this, intRef, 1));
            AISkuSKUBottomBarView aISkuSKUBottomBarView11 = this.b;
            if (aISkuSKUBottomBarView11 == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            aISkuSKUBottomBarView11.setMinusQuantityClick(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AISkuNPANCBottomBarVHV2.Y(this.a, intRef, view);
                }
            });
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV5 = this.c;
            if (aISkuGalaxyBottomBarVMV5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            androidx.lifecycle.d0<com.aliexpress.android.moduleaisku.ui.component.bottombar.e> d0VarZ1 = aISkuGalaxyBottomBarVMV5.z1();
            ConstraintLayout constraintLayout = this.b;
            if (constraintLayout == null) {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
            constraintLayout.setVisibility(0);
            if (d0VarZ1 == null || d0VarZ1.e()) {
                objD = d0VarZ1.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(com.aliexpress.android.moduleaisku.ui.component.bottombar.e.class);
                if (obj == null) {
                    obj = b0.a;
                    linkedHashMap.put(com.aliexpress.android.moduleaisku.ui.component.bottombar.e.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = aq0.a0.a(d0VarZ1, f0Var, f0Var);
            }
            com.aliexpress.android.moduleaisku.ui.component.bottombar.e eVar = (com.aliexpress.android.moduleaisku.ui.component.bottombar.e) objD;
            if (eVar != null) {
                AISkuSKUBottomBarView aISkuSKUBottomBarView12 = this.b;
                if (aISkuSKUBottomBarView12 == null) {
                    kotlin.jvm.internal.i.o("bottomBarView");
                    throw null;
                }
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV6 = this.c;
                if (aISkuGalaxyBottomBarVMV6 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                AISkuBottomBarData aISkuBottomBarDataO1 = aISkuGalaxyBottomBarVMV6.o1();
                aISkuSKUBottomBarView12.setStateV2(eVar, (aISkuBottomBarDataO1 == null || (right = aISkuBottomBarDataO1.getRight()) == null) ? null : right.getButtonArrangement(), false);
                kotlin.l lVar = kotlin.l.a;
            }
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV7 = this.c;
            if (aISkuGalaxyBottomBarVMV7 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            JSONObject fields = aISkuGalaxyBottomBarVMV7.getComponent().getFields();
            final JSONObject jSONObject = fields != null ? fields.getJSONObject("floatingStrip") : null;
            final String string = jSONObject != null ? jSONObject.getString("bgColor") : null;
            final JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("floatingStrips") : null;
            com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV8 = this.c;
            if (aISkuGalaxyBottomBarVMV8 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!tVar.g((JSONObject) aISkuGalaxyBottomBarVMV8.N0().o2().d())) {
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV9 = this.c;
                if (aISkuGalaxyBottomBarVMV9 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (!tVar.e((JSONObject) aISkuGalaxyBottomBarVMV9.N0().o2().d())) {
                    if (jSONArray == null || !(!jSONArray.isEmpty())) {
                        AISkuSKUBottomBarView aISkuSKUBottomBarView13 = this.b;
                        if (aISkuSKUBottomBarView13 == null) {
                            kotlin.jvm.internal.i.o("bottomBarView");
                            throw null;
                        }
                        aISkuSKUBottomBarView13.setupBottomTipsFlipper(null, string);
                    } else {
                        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(jSONArray));
                        for (Object obj2 : jSONArray) {
                            JSONObject jSONObject2 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                            arrayList.add(jSONObject2 != null ? jSONObject2.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null);
                        }
                        AISkuSKUBottomBarView aISkuSKUBottomBarView14 = this.b;
                        if (aISkuSKUBottomBarView14 == null) {
                            kotlin.jvm.internal.i.o("bottomBarView");
                            throw null;
                        }
                        aISkuSKUBottomBarView14.setupBottomTipsFlipper(arrayList, string);
                    }
                    x0();
                }
            }
            androidx.lifecycle.x owner2 = getOwner();
            if (owner2 != null) {
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV10 = this.c;
                if (aISkuGalaxyBottomBarVMV10 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuGalaxyBottomBarVMV10.z1().f(owner2, new com.alibaba.global.payment.ui.viewholder2.d0(this, 2));
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV11 = this.c;
                if (aISkuGalaxyBottomBarVMV11 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuGalaxyBottomBarVMV11.p1().f(owner2, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.q
                    public final void onChanged(Object obj3) {
                        JSONArray jSONArray2 = jSONArray;
                        AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2 = this;
                        AISkuNPANCBottomBarVHV2.h0(jSONObject, jSONArray2, aISkuNPANCBottomBarVHV2, string, (List) obj3);
                    }
                });
                kotlin.l lVar2 = kotlin.l.a;
            }
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV12 = this.c;
            if (aISkuGalaxyBottomBarVMV12 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            androidx.lifecycle.d0<i70.a> d0VarC2 = aISkuGalaxyBottomBarVMV12.N0().c2();
            androidx.lifecycle.x xVar = this.d;
            if (xVar == null) {
                kotlin.jvm.internal.i.o("viewLifecycleOwner");
                throw null;
            }
            d0VarC2.f(xVar, new com.alibaba.global.verifysdk.card.f(this, 3));
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV13 = this.c;
            if (aISkuGalaxyBottomBarVMV13 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            LiveData<GalaxySKUInfo> liveDataQ2 = aISkuGalaxyBottomBarVMV13.N0().Q2();
            androidx.lifecycle.x xVar2 = this.d;
            if (xVar2 == null) {
                kotlin.jvm.internal.i.o("viewLifecycleOwner");
                throw null;
            }
            liveDataQ2.f(xVar2, new com.alibaba.global.verifysdk.card.g(this, 1));
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV14 = this.c;
            if (aISkuGalaxyBottomBarVMV14 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            androidx.lifecycle.d0<Integer> d0VarH2 = aISkuGalaxyBottomBarVMV14.N0().H2();
            androidx.lifecycle.x xVar3 = this.d;
            if (xVar3 == null) {
                kotlin.jvm.internal.i.o("viewLifecycleOwner");
                throw null;
            }
            d0VarH2.f(xVar3, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.r
                public final void onChanged(Object obj3) {
                    AISkuNPANCBottomBarVHV2.V(this.a, (Integer) obj3);
                }
            });
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV15 = this.c;
            if (aISkuGalaxyBottomBarVMV15 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            androidx.lifecycle.d0<GalaxySKUPropertyValue[]> d0VarG2 = aISkuGalaxyBottomBarVMV15.N0().g2();
            androidx.lifecycle.x xVar4 = this.d;
            if (xVar4 == null) {
                kotlin.jvm.internal.i.o("viewLifecycleOwner");
                throw null;
            }
            d0VarG2.f(xVar4, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.s
                public final void onChanged(Object obj3) {
                    switch (i) {
                        case 0:
                            AISkuNPANCBottomBarVHV2.X((AISkuNPANCBottomBarVHV2) this, (GalaxySKUPropertyValue[]) obj3);
                            break;
                        default:
                            WalletSettingFragment.I2((WalletSettingFragment) this, (com.alibaba.arch.i) obj3);
                            break;
                    }
                }
            });
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV16 = this.c;
            if (aISkuGalaxyBottomBarVMV16 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            androidx.lifecycle.e0<JSONObject> e0VarD2 = aISkuGalaxyBottomBarVMV16.N0().d2();
            androidx.lifecycle.x xVar5 = this.d;
            if (xVar5 == null) {
                kotlin.jvm.internal.i.o("viewLifecycleOwner");
                throw null;
            }
            e0VarD2.f(xVar5, new com.aliexpress.android.aesearch.category.page.c(this, 1));
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV17 = this.c;
            if (aISkuGalaxyBottomBarVMV17 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            androidx.lifecycle.d0<com.alibaba.arch.i<AISkuAddToShopcartResultPdpExtend>> d0VarJ1 = aISkuGalaxyBottomBarVMV17.j1();
            androidx.lifecycle.x xVar6 = this.d;
            if (xVar6 == null) {
                kotlin.jvm.internal.i.o("viewLifecycleOwner");
                throw null;
            }
            d0VarJ1.f(xVar6, new com.alibaba.global.payment.ui.viewholder2.r(this, 1));
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV18 = this.c;
            if (aISkuGalaxyBottomBarVMV18 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            com.aliexpress.android.moduleaisku.viewmodel.n2<String> n2VarY1 = aISkuGalaxyBottomBarVMV18.y1();
            androidx.lifecycle.x xVar7 = this.d;
            if (xVar7 == null) {
                kotlin.jvm.internal.i.o("viewLifecycleOwner");
                throw null;
            }
            n2VarY1.f(xVar7, new com.alibaba.global.payment.ui.viewholder2.s(this, 1));
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV19 = this.c;
            if (aISkuGalaxyBottomBarVMV19 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (aISkuGalaxyBottomBarVMV19.D1() && (wVarS = S()) != null) {
                com.aliexpress.android.moduleaisku.util.w.a(wVarS, "Page_SKUSelecting_BDG_AddToMyPicks_Exposure", "bottombar", "addtomypicks", null, false, 56);
                kotlin.l lVar3 = kotlin.l.a;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1567517293")) {
            iSurgeon3.surgeon$dispatch("1567517293", new Object[]{this});
        } else {
            androidx.lifecycle.x owner3 = getOwner();
            if (owner3 != null) {
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV20 = this.c;
                if (aISkuGalaxyBottomBarVMV20 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuGalaxyBottomBarVMV20.x1().f(owner3, new com.aliexpress.anc.core.container.i(this, 1));
            }
        }
        androidx.lifecycle.d0<Boolean> d0VarU1 = aISkuGalaxyBottomBarVMV2.u1();
        androidx.lifecycle.x xVar8 = this.d;
        if (xVar8 == null) {
            kotlin.jvm.internal.i.o("viewLifecycleOwner");
            throw null;
        }
        d0VarU1.f(xVar8, new com.aliexpress.anc.core.container.h(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:120:0x01db  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    /* JADX WARN: Code duplicated, block: B:70:0x010d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0179  */
    public final void w0(JSONObject jSONObject) {
        boolean zA;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2;
        com.aliexpress.android.moduleaisku.util.t tVar;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3;
        AISkuBottomBarData aISkuBottomBarDataO1;
        String str;
        String string;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD;
        JSONObject jSONObject2;
        String string2;
        Integer numH;
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948650442")) {
            iSurgeon.surgeon$dispatch("1948650442", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            x0();
            return;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("item");
        if (jSONObject3 != null) {
            String string3 = jSONObject3.getString("skuId");
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4 = this.c;
            if (aISkuGalaxyBottomBarVMV4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) aISkuGalaxyBottomBarVMV4.v1().d();
            if (kotlin.jvm.internal.i.a(galaxySKUInfo != null ? t.b(galaxySKUInfo) : null, string3)) {
                String string4 = jSONObject3.getString("quantity");
                if (string4 != null && (numH = kotlin.text.s.h(string4)) != null) {
                    iIntValue = numH.intValue();
                }
                JSONObject jSONObject4 = jSONObject3.getJSONObject("cart2PdpParams");
                String string5 = jSONObject4 != null ? jSONObject4.getString("pdpBusinessMode") : null;
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV5 = this.c;
                if (aISkuGalaxyBottomBarVMV5 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                JSONObject jSONObject5 = (JSONObject) aISkuGalaxyBottomBarVMV5.N0().o2().d();
                if (jSONObject5 == null || (string2 = jSONObject5.getString("currentBusinessMode")) == null || string2.length() <= 0 || string5 == null || string5.length() <= 0) {
                    zA = true;
                } else {
                    AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV6 = this.c;
                    if (aISkuGalaxyBottomBarVMV6 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    JSONObject jSONObject6 = (JSONObject) aISkuGalaxyBottomBarVMV6.N0().o2().d();
                    zA = kotlin.jvm.internal.i.a(jSONObject6 != null ? jSONObject6.getString("currentBusinessMode") : null, string5);
                }
                AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV7 = this.c;
                if (aISkuGalaxyBottomBarVMV7 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (aISkuGalaxyBottomBarVMV7.N0().z2()) {
                    AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV8 = this.c;
                    if (aISkuGalaxyBottomBarVMV8 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    i70.a aVar = (i70.a) aISkuGalaxyBottomBarVMV8.N0().c2().d();
                    if (aVar != null && aVar.d()) {
                        x0();
                    } else if (iIntValue <= 0) {
                        x0();
                    } else {
                        aISkuGalaxyBottomBarVMV2 = this.c;
                        if (aISkuGalaxyBottomBarVMV2 != null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        if (aISkuGalaxyBottomBarVMV2.N0().x1(true)) {
                            tVar = com.aliexpress.android.moduleaisku.util.t.a;
                            aISkuGalaxyBottomBarVMV3 = this.c;
                            if (aISkuGalaxyBottomBarVMV3 != null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            aISkuBottomBarDataO1 = aISkuGalaxyBottomBarVMV3.o1();
                            if (aISkuBottomBarDataO1 != null) {
                                str = aISkuBottomBarDataO1.bottomBarType;
                            } else {
                                str = null;
                            }
                            if (tVar.j(str)) {
                                x0();
                            } else {
                                x0();
                            }
                        } else {
                            x0();
                        }
                    }
                } else if (iIntValue <= 0) {
                    x0();
                } else {
                    aISkuGalaxyBottomBarVMV2 = this.c;
                    if (aISkuGalaxyBottomBarVMV2 != null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    if (aISkuGalaxyBottomBarVMV2.N0().x1(true)) {
                        tVar = com.aliexpress.android.moduleaisku.util.t.a;
                        aISkuGalaxyBottomBarVMV3 = this.c;
                        if (aISkuGalaxyBottomBarVMV3 != null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        aISkuBottomBarDataO1 = aISkuGalaxyBottomBarVMV3.o1();
                        if (aISkuBottomBarDataO1 != null) {
                            str = aISkuBottomBarDataO1.bottomBarType;
                        } else {
                            str = null;
                        }
                        if (tVar.j(str) || !zA) {
                            x0();
                        } else {
                            AISkuSKUBottomBarView aISkuSKUBottomBarView = this.b;
                            if (aISkuSKUBottomBarView == null) {
                                kotlin.jvm.internal.i.o("bottomBarView");
                                throw null;
                            }
                            aISkuSKUBottomBarView.setPlusAndMinusBtnVisibility(true);
                            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV9 = this.c;
                            if (aISkuGalaxyBottomBarVMV9 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            aISkuGalaxyBottomBarVMV9.N0().G2().m(Boolean.TRUE);
                            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV10 = this.c;
                            if (aISkuGalaxyBottomBarVMV10 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            AISkuPanelViewModel aISkuPanelViewModelN0 = aISkuGalaxyBottomBarVMV10.N0();
                            if (aISkuPanelViewModelN0 == null || (e0VarO2 = aISkuPanelViewModelN0.o2()) == null) {
                                string = null;
                            } else {
                                if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                                    objD = e0VarO2.d();
                                } else {
                                    LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                                    Object obj = linkedHashMap.get(JSONObject.class);
                                    if (obj == null) {
                                        obj = b.a;
                                        linkedHashMap.put(JSONObject.class, obj);
                                    }
                                    androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                                    objD = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
                                }
                                JSONObject jSONObject7 = (JSONObject) objD;
                                if (jSONObject7 == null || (jSONObject2 = jSONObject7.getJSONObject("i18n")) == null) {
                                    string = null;
                                } else {
                                    string = jSONObject2.getString("Added@Add_to_cart");
                                }
                            }
                            if (string == null) {
                                string = "Added";
                            }
                            String str2 = string + '(' + iIntValue + ')';
                            jSONObject3.getString("skuInfo");
                            AISkuSKUBottomBarView aISkuSKUBottomBarView2 = this.b;
                            if (aISkuSKUBottomBarView2 == null) {
                                kotlin.jvm.internal.i.o("bottomBarView");
                                throw null;
                            }
                            AISkuSKUBottomBarView.setAddCartBtnText$default(aISkuSKUBottomBarView2, str2, null, null, null, null, 28, null);
                            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV11 = this.c;
                            if (aISkuGalaxyBottomBarVMV11 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            aISkuGalaxyBottomBarVMV11.N0().H2().m(Integer.valueOf(iIntValue));
                        }
                    } else {
                        x0();
                    }
                }
            }
        }
        if (jSONObject3 == null) {
            x0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x018d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0191  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195  */
    /* JADX WARN: Code duplicated, block: B:112:0x019d  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:69:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x0105  */
    /* JADX WARN: Code duplicated, block: B:72:0x0108  */
    /* JADX WARN: Code duplicated, block: B:73:0x010c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0111  */
    /* JADX WARN: Code duplicated, block: B:78:0x011b  */
    /* JADX WARN: Code duplicated, block: B:80:0x011f  */
    /* JADX WARN: Code duplicated, block: B:82:0x012f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0139  */
    /* JADX WARN: Code duplicated, block: B:88:0x013d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x0165  */
    /* JADX WARN: Code duplicated, block: B:99:0x016d  */
    public final void x0() {
        Object objD;
        String str;
        AISkuBottomBarRight right;
        List<AISkuBottomBarButtons> buttons;
        Object next;
        String string;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2;
        AISkuBottomBarData aISkuBottomBarDataO1;
        AISkuBottomBarButtons aISkuBottomBarButtons;
        String str2;
        String str3;
        String str4;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV3;
        AISkuSKUBottomBarView aISkuSKUBottomBarView;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV4;
        i70.a aVar;
        AISkuSKUBottomBarView aISkuSKUBottomBarView2;
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV5;
        androidx.lifecycle.e0<JSONObject> e0VarO2;
        Object objD2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        AISkuBottomBarRight right2;
        List<AISkuBottomBarButtons> buttons2;
        Object next2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2005028540")) {
            iSurgeon.surgeon$dispatch("-2005028540", new Object[]{this});
            return;
        }
        AISkuSKUBottomBarView aISkuSKUBottomBarView3 = this.b;
        String string2 = null;
        if (aISkuSKUBottomBarView3 == null) {
            kotlin.jvm.internal.i.o("bottomBarView");
            throw null;
        }
        aISkuSKUBottomBarView3.setPlusAndMinusBtnVisibility(false);
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV6 = this.c;
        if (aISkuGalaxyBottomBarVMV6 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aISkuGalaxyBottomBarVMV6.N0().G2().m(Boolean.FALSE);
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV7 = this.c;
        if (aISkuGalaxyBottomBarVMV7 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        androidx.lifecycle.e0<String> e0VarN2 = aISkuGalaxyBottomBarVMV7.N0().n2();
        if (!(e0VarN2 instanceof androidx.lifecycle.d0) || e0VarN2.e()) {
            objD = e0VarN2.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(String.class);
            if (obj == null) {
                obj = c.a;
                linkedHashMap.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = android.taobao.windvane.extra.uc.v.a(e0VarN2, f0Var, f0Var);
        }
        if (!kotlin.jvm.internal.i.a(objD, "from_add_to_shopcart")) {
            AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV8 = this.c;
            if (aISkuGalaxyBottomBarVMV8 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            AISkuBottomBarData aISkuBottomBarDataO2 = aISkuGalaxyBottomBarVMV8.o1();
            if (aISkuBottomBarDataO2 != null && (right = aISkuBottomBarDataO2.getRight()) != null && (buttons = right.getButtons()) != null) {
                Iterator<T> it = buttons.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!kotlin.jvm.internal.i.a(((AISkuBottomBarButtons) next).type, "addToCart"));
                AISkuBottomBarButtons aISkuBottomBarButtons2 = (AISkuBottomBarButtons) next;
                if (aISkuBottomBarButtons2 != null) {
                    string = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons2).text;
                }
                aISkuGalaxyBottomBarVMV2 = this.c;
                if (aISkuGalaxyBottomBarVMV2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aISkuBottomBarDataO1 = aISkuGalaxyBottomBarVMV2.o1();
                if (aISkuBottomBarDataO1 != null || (right2 = aISkuBottomBarDataO1.getRight()) == null || (buttons2 = right2.getButtons()) == null) {
                    aISkuBottomBarButtons = null;
                } else {
                    Iterator<T> it2 = buttons2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!kotlin.jvm.internal.i.a(((AISkuBottomBarButtons) next2).type, "addToCart"));
                    aISkuBottomBarButtons = (AISkuBottomBarButtons) next2;
                }
                if (aISkuBottomBarButtons != null) {
                    str2 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).subtitleText;
                } else {
                    str2 = null;
                }
                if (aISkuBottomBarButtons != null) {
                    str3 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).subtitleTextColor;
                } else {
                    str3 = null;
                }
                if (aISkuBottomBarButtons != null) {
                    str4 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).icon;
                } else {
                    str4 = null;
                }
                aISkuGalaxyBottomBarVMV3 = this.c;
                if (aISkuGalaxyBottomBarVMV3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (aISkuGalaxyBottomBarVMV3.N0().z2()) {
                    aISkuGalaxyBottomBarVMV4 = this.c;
                    if (aISkuGalaxyBottomBarVMV4 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    aVar = (i70.a) aISkuGalaxyBottomBarVMV4.N0().c2().d();
                    if (aVar != null && aVar.d()) {
                        aISkuSKUBottomBarView2 = this.b;
                        if (aISkuSKUBottomBarView2 == null) {
                            kotlin.jvm.internal.i.o("bottomBarView");
                            throw null;
                        }
                        aISkuGalaxyBottomBarVMV5 = this.c;
                        if (aISkuGalaxyBottomBarVMV5 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        e0VarO2 = aISkuGalaxyBottomBarVMV5.N0().o2();
                        if ((e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                            objD2 = e0VarO2.d();
                        } else {
                            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                            Object obj2 = linkedHashMap2.get(JSONObject.class);
                            if (obj2 == null) {
                                obj2 = d.a;
                                linkedHashMap2.put(JSONObject.class, obj2);
                            }
                            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
                            objD2 = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var2, f0Var2);
                        }
                        jSONObject = (JSONObject) objD2;
                        if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("i18n")) != null) {
                            string2 = jSONObject2.getString("add_together_text");
                        }
                        AISkuSKUBottomBarView.setAddCartBtnText$default(aISkuSKUBottomBarView2, string2, null, null, null, null, 28, null);
                        return;
                    }
                }
                aISkuSKUBottomBarView = this.b;
                if (aISkuSKUBottomBarView != null) {
                    aISkuSKUBottomBarView.setAddCartBtnText(str, null, str2, str3, str4);
                } else {
                    kotlin.jvm.internal.i.o("bottomBarView");
                    throw null;
                }
            }
            str = null;
            aISkuGalaxyBottomBarVMV2 = this.c;
            if (aISkuGalaxyBottomBarVMV2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aISkuBottomBarDataO1 = aISkuGalaxyBottomBarVMV2.o1();
            if (aISkuBottomBarDataO1 != null) {
                aISkuBottomBarButtons = null;
            } else {
                aISkuBottomBarButtons = null;
            }
            if (aISkuBottomBarButtons != null) {
                str2 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).subtitleText;
            } else {
                str2 = null;
            }
            if (aISkuBottomBarButtons != null) {
                str3 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).subtitleTextColor;
            } else {
                str3 = null;
            }
            if (aISkuBottomBarButtons != null) {
                str4 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).icon;
            } else {
                str4 = null;
            }
            aISkuGalaxyBottomBarVMV3 = this.c;
            if (aISkuGalaxyBottomBarVMV3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (aISkuGalaxyBottomBarVMV3.N0().z2()) {
                aISkuGalaxyBottomBarVMV4 = this.c;
                if (aISkuGalaxyBottomBarVMV4 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aVar = (i70.a) aISkuGalaxyBottomBarVMV4.N0().c2().d();
                if (aVar != null) {
                    aISkuSKUBottomBarView2 = this.b;
                    if (aISkuSKUBottomBarView2 == null) {
                        kotlin.jvm.internal.i.o("bottomBarView");
                        throw null;
                    }
                    aISkuGalaxyBottomBarVMV5 = this.c;
                    if (aISkuGalaxyBottomBarVMV5 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    e0VarO2 = aISkuGalaxyBottomBarVMV5.N0().o2();
                    if (e0VarO2 instanceof androidx.lifecycle.d0) {
                        objD2 = e0VarO2.d();
                    } else {
                        objD2 = e0VarO2.d();
                    }
                    jSONObject = (JSONObject) objD2;
                    if (jSONObject != null) {
                        string2 = jSONObject2.getString("add_together_text");
                    }
                    AISkuSKUBottomBarView.setAddCartBtnText$default(aISkuSKUBottomBarView2, string2, null, null, null, null, 28, null);
                    return;
                }
            }
            aISkuSKUBottomBarView = this.b;
            if (aISkuSKUBottomBarView != null) {
                aISkuSKUBottomBarView.setAddCartBtnText(str, null, str2, str3, str4);
            } else {
                kotlin.jvm.internal.i.o("bottomBarView");
                throw null;
            }
        }
        ConstraintLayout constraintLayout = this.b;
        if (constraintLayout == null) {
            kotlin.jvm.internal.i.o("bottomBarView");
            throw null;
        }
        string = constraintLayout.getContext().getString(2131890899);
        str = string;
        aISkuGalaxyBottomBarVMV2 = this.c;
        if (aISkuGalaxyBottomBarVMV2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aISkuBottomBarDataO1 = aISkuGalaxyBottomBarVMV2.o1();
        if (aISkuBottomBarDataO1 != null) {
            aISkuBottomBarButtons = null;
        } else {
            aISkuBottomBarButtons = null;
        }
        if (aISkuBottomBarButtons != null) {
            str2 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).subtitleText;
        } else {
            str2 = null;
        }
        if (aISkuBottomBarButtons != null) {
            str3 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).subtitleTextColor;
        } else {
            str3 = null;
        }
        if (aISkuBottomBarButtons != null) {
            str4 = ((BottomBarBtnInfo.BottomBarBtnConfig) aISkuBottomBarButtons).icon;
        } else {
            str4 = null;
        }
        aISkuGalaxyBottomBarVMV3 = this.c;
        if (aISkuGalaxyBottomBarVMV3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aISkuGalaxyBottomBarVMV3.N0().z2()) {
            aISkuGalaxyBottomBarVMV4 = this.c;
            if (aISkuGalaxyBottomBarVMV4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aVar = (i70.a) aISkuGalaxyBottomBarVMV4.N0().c2().d();
            if (aVar != null) {
                aISkuSKUBottomBarView2 = this.b;
                if (aISkuSKUBottomBarView2 == null) {
                    kotlin.jvm.internal.i.o("bottomBarView");
                    throw null;
                }
                aISkuGalaxyBottomBarVMV5 = this.c;
                if (aISkuGalaxyBottomBarVMV5 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                e0VarO2 = aISkuGalaxyBottomBarVMV5.N0().o2();
                if (e0VarO2 instanceof androidx.lifecycle.d0) {
                    objD2 = e0VarO2.d();
                } else {
                    objD2 = e0VarO2.d();
                }
                jSONObject = (JSONObject) objD2;
                if (jSONObject != null) {
                    string2 = jSONObject2.getString("add_together_text");
                }
                AISkuSKUBottomBarView.setAddCartBtnText$default(aISkuSKUBottomBarView2, string2, null, null, null, null, 28, null);
                return;
            }
        }
        aISkuSKUBottomBarView = this.b;
        if (aISkuSKUBottomBarView != null) {
            aISkuSKUBottomBarView.setAddCartBtnText(str, null, str2, str3, str4);
        } else {
            kotlin.jvm.internal.i.o("bottomBarView");
            throw null;
        }
    }
}
