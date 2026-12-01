package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CartSummaryUseCase extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent b;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/aeaicart/usecase/CartSummaryUseCase$CheckoutResult;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "SUCCESS", "ASYNC_WAITING", "TIP_SHOWN", "NO_ITEM_SELECTED", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum CheckoutResult {
        SUCCESS,
        ASYNC_WAITING,
        TIP_SHOWN,
        NO_ITEM_SELECTED
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartSummaryUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(bVar);
        kotlin.jvm.internal.i.f(bVar, "sharedData");
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        this.b = iGalaxyComponent;
    }

    @NotNull
    public final CheckoutResult b(@Nullable ke.f fVar, int i, @Nullable String str, @Nullable String str2, boolean z, boolean z2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        Object obj;
        CheckoutResult checkoutResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "736083891")) {
            return (CheckoutResult) iSurgeon.surgeon$dispatch("736083891", new Object[]{this, fVar, Integer.valueOf(i), str, str2, Boolean.valueOf(z), Boolean.valueOf(z2), str3, str4, str5});
        }
        Pair pair = new Pair("sku_count_num", String.valueOf(i));
        String str6 = InitSecurityBridge.BLANK_STRING;
        Pair pair2 = new Pair("total_price", str4 == null ? InitSecurityBridge.BLANK_STRING : str4);
        try {
            obj = Result.constructor-impl(String.valueOf(dh0.v.a.a()));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = InitSecurityBridge.BLANK_STRING;
        }
        Pair pair3 = new Pair("deviceLevel", obj);
        if (str5 != null) {
            str6 = str5;
        }
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{pair, pair2, pair3, new Pair("information_type", str6)});
        if (z2 && str3 != null && str3.length() != 0) {
            linkedHashMapK.put("error_type", "globalAsync");
            wu.d.j(wu.d.a, fVar, "Click_checkout", linkedHashMapK, null, 24);
            return CheckoutResult.ASYNC_WAITING;
        }
        if (str2 != null && str2.length() != 0) {
            linkedHashMapK.put("error_type", str2);
        } else if (i <= 0) {
            linkedHashMapK.put("error_type", "unselect");
        }
        if (str == null || str.length() == 0) {
            checkoutResult = i <= 0 ? CheckoutResult.NO_ITEM_SELECTED : null;
        } else {
            checkoutResult = CheckoutResult.TIP_SHOWN;
        }
        CheckoutResult checkoutResult2 = checkoutResult;
        if (i <= 0) {
            wu.d.f(wu.d.a, fVar, "CART_BUY_ALL_ERROR", i0.k(new Pair[]{new Pair("err", "unselect")}));
        } else if (!z2 && !j61.a.b().k()) {
            wu.d.f(wu.d.a, fVar, "CART_BUY_ALL_ERROR", i0.k(new Pair[]{new Pair("err", "notLogin")}));
        }
        if (i > 0) {
            wu.d.j(wu.d.a, fVar, "Click_checkout", linkedHashMapK, null, 24);
            return CheckoutResult.SUCCESS;
        }
        wu.d.j(wu.d.a, fVar, "Click_checkout", linkedHashMapK, null, 24);
        return checkoutResult2 == null ? CheckoutResult.NO_ITEM_SELECTED : checkoutResult2;
    }

    public final void c(boolean z) {
        lu.a aVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "373102156")) {
            iSurgeon.surgeon$dispatch("373102156", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        lu.b bVarA = a();
        if (bVarA == null || (aVarC = bVarA.c()) == null) {
            return;
        }
        aVarC.a("checkout", h0.b(new Pair("splitOrder", Boolean.valueOf(z))));
    }

    public final void d(@Nullable ke.f fVar) {
        lu.a aVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737514834")) {
            iSurgeon.surgeon$dispatch("-737514834", new Object[]{this, fVar});
            return;
        }
        IGalaxyComponent iGalaxyComponent = this.b;
        JSONObject fields = iGalaxyComponent.getFields();
        JSONObject jSONObject = fields != null ? fields.getJSONObject("selectAll") : null;
        JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("checkbox") : null;
        boolean z = !(jSONObject2 != null ? jSONObject2.getBooleanValue("selected") : false);
        if (jSONObject2 != null) {
            jSONObject2.put("selected", Boolean.valueOf(z));
        }
        iGalaxyComponent.writeFields("operationType", "CHECKBOX");
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("selectAll", i0.i(new Pair[]{new Pair("operationType", "CHECKBOX"), new Pair("checkbox", h0.b(new Pair("selected", Boolean.valueOf(z))))}))});
        lu.b bVarA = a();
        if (bVarA != null && (aVarC = bVarA.c()) != null) {
            aVarC.a("async", i0.i(new Pair[]{new Pair("action", "selectAll"), new Pair("operationType", "CHECKBOX"), new Pair("asyncObject", iGalaxyComponent), new Pair("asyncParam", linkedHashMapK)}));
        }
        wu.d.j(wu.d.a, fVar, "Click_all", i0.k(new Pair[]{new Pair("select_type", String.valueOf(z))}), null, 24);
    }

    public final void e(@Nullable ke.f fVar, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308517033")) {
            iSurgeon.surgeon$dispatch("1308517033", new Object[]{this, fVar, Integer.valueOf(i), Boolean.valueOf(z)});
        } else {
            wu.d.j(wu.d.a, fVar, "Click_cal_detail", i0.k(new Pair[]{new Pair("sku_num", String.valueOf(i)), new Pair("operation_type", z ? "open" : "close")}), null, 24);
        }
    }
}
