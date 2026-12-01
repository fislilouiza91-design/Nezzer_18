package com.aliexpress.android.moduleaisku.util;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final o a = new o();

    public static final class a<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1892905077")) {
                iSurgeon.surgeon$dispatch("1892905077", new Object[]{this, t});
            }
        }
    }

    public static final class b<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final b a = new b();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-290771850")) {
                iSurgeon.surgeon$dispatch("-290771850", new Object[]{this, t});
            }
        }
    }

    public final void a(long j, @NotNull String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "521763930")) {
            iSurgeon.surgeon$dispatch("521763930", new Object[]{this, str, str2, Long.valueOf(j), str3});
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("productId", str2);
            linkedHashMap.put("ae_button_type", "add_to_cart");
            linkedHashMap.put("fromButton", str);
            a.b(j, str3, linkedHashMap);
            ke.i.F("SKUSelecting", "AddCart", linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void b(long j, @Nullable String str, @NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "730928141")) {
            iSurgeon.surgeon$dispatch("730928141", new Object[]{this, str, Long.valueOf(j), linkedHashMap});
            return;
        }
        if (str != null) {
            try {
                linkedHashMap.put("currentSelectedSkuDisplayPrice", str);
                linkedHashMap.put("skuId", String.valueOf(j));
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        Result.constructor-impl(kotlin.l.a);
    }

    @NotNull
    public final Map<String, String> c(@Nullable i70.c.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340319601")) {
            return (Map) iSurgeon.surgeon$dispatch("1340319601", new Object[]{this, aVar, Boolean.valueOf(z)});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (aVar != null) {
            if (!TextUtils.isEmpty(aVar.h())) {
                String strH = aVar.h();
                kotlin.jvm.internal.i.c(strH);
                linkedHashMap.put("bizChannel", strH);
            }
            if (!TextUtils.isEmpty(aVar.i())) {
                String strI = aVar.i();
                kotlin.jvm.internal.i.c(strI);
                linkedHashMap.put("combineBizType", strI);
            }
        }
        if (z) {
            linkedHashMap.put("addtype", "dapeigou");
        }
        return linkedHashMap;
    }

    public final void d(long j, @NotNull String str, @NotNull String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285089972")) {
            iSurgeon.surgeon$dispatch("285089972", new Object[]{this, str, str2, Long.valueOf(j), str3});
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("productId", str2);
            linkedHashMap.put("ae_button_type", "buy_now");
            linkedHashMap.put("fromButton", str);
            a.b(j, str3, linkedHashMap);
            ke.i.F("SKUSelecting", "BuyNow", linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final Map<String, String> e(@NotNull AISkuPanelViewModel aISkuPanelViewModel, boolean z) {
        Object objD;
        Object objD2;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1184372985")) {
            return (Map) iSurgeon.surgeon$dispatch("-1184372985", new Object[]{this, aISkuPanelViewModel, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "model");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        androidx.lifecycle.d0<String> d0VarF2 = aISkuPanelViewModel.F2();
        if (d0VarF2 == null || d0VarF2.e()) {
            objD = d0VarF2.d();
        } else {
            LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap2.get(String.class);
            if (obj == null) {
                obj = a.a;
                linkedHashMap2.put(String.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0VarF2, f0Var, f0Var);
        }
        linkedHashMap.put("productid", objD);
        LiveData<GalaxySKUInfo> liveDataQ2 = aISkuPanelViewModel.Q2();
        if (!(liveDataQ2 instanceof androidx.lifecycle.d0) || liveDataQ2.e()) {
            objD2 = liveDataQ2.d();
        } else {
            LinkedHashMap linkedHashMap3 = com.alibaba.arch.lifecycle.d.a;
            Object obj2 = linkedHashMap3.get(GalaxySKUInfo.class);
            if (obj2 == null) {
                obj2 = b.a;
                linkedHashMap3.put(GalaxySKUInfo.class, obj2);
            }
            androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj2;
            objD2 = bc0.c.a(liveDataQ2, f0Var2, f0Var2);
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) objD2;
        String string = null;
        linkedHashMap.put("skuid", galaxySKUInfo != null ? com.aliexpress.android.moduleaisku.ui.t.b(galaxySKUInfo) : null);
        linkedHashMap.put("sourceType", aISkuPanelViewModel.D2().R());
        linkedHashMap.put("sourceChannel", aISkuPanelViewModel.o3() ? "fromPDP" : aISkuPanelViewModel.D2().h());
        JSONObject jSONObject2 = (JSONObject) aISkuPanelViewModel.o2().d();
        linkedHashMap.put("buriedData", jSONObject2 != null ? jSONObject2.getString("buriedData") : null);
        if (!z) {
            linkedHashMap.put("spm-pre", aISkuPanelViewModel.i3());
            linkedHashMap.put("spm-url", aISkuPanelViewModel.j3());
        }
        if (aISkuPanelViewModel.D2().q()) {
            linkedHashMap.put("simpleSKU", "true");
        }
        JSONObject jSONObject3 = (JSONObject) aISkuPanelViewModel.o2().d();
        if (jSONObject3 != null && (jSONObject = jSONObject3.getJSONObject("itemInfo")) != null) {
            string = jSONObject.getString("topCategoryId");
        }
        linkedHashMap.put("topCategoryId", string);
        String strU = aISkuPanelViewModel.D2().U();
        if (strU != null) {
            linkedHashMap.put("trackParams", strU);
        }
        return linkedHashMap;
    }

    public final void g(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601975677")) {
            iSurgeon.surgeon$dispatch("601975677", new Object[]{this, str});
            return;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("actionName", str);
            linkedHashMap.put("harness_detail", "true");
            ke.i.u("GOPDetailCompClk", linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void h(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461879599")) {
            iSurgeon.surgeon$dispatch("-461879599", new Object[]{this, str});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            linkedHashMap.put("actionName", "addToCartContinueFail");
            linkedHashMap.put("errCode", str);
            linkedHashMap.put("harness_detail", "true");
            ke.i.u("GOPDetailCompClk", linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void i(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681222317")) {
            iSurgeon.surgeon$dispatch("-1681222317", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str2, "pageFrom");
        String str3 = str2.equals("from_buy_now") ? "sku_buynow_continue_errinfo" : "sku_buynow_errinfo";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            linkedHashMap.put(INoCaptchaComponent.errorCode, str);
            ke.i.F("SKUSelecting", str3, linkedHashMap);
            linkedHashMap.put("actionName", "buyNowContinueFail");
            linkedHashMap.put("errCode", str);
            linkedHashMap.put("harness_detail", "true");
            ke.i.u("GOPDetailCompClk", linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
