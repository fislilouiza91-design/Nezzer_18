package com.aliexpress.android.moduleaisku.viewmodel;

import android.app.Activity;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuAddToShopcartResultPdpExtend;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/l;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class AISkuGalaxyBottomBarVMV2$addToCart$1 extends Lambda implements kv1.a<kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Ref.ObjectRef<Map<String, String>> $map;
    final /* synthetic */ String $productId;
    final /* synthetic */ String $shippingCarriedId;
    final /* synthetic */ GalaxySKUInfo $skuInfo;
    final /* synthetic */ AISkuGalaxyBottomBarVMV2 this$0;

    public static final class a<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2015614984")) {
                iSurgeon.surgeon$dispatch("-2015614984", new Object[]{this, t});
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuGalaxyBottomBarVMV2$addToCart$1(AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2, String str, GalaxySKUInfo galaxySKUInfo, String str2, Ref.ObjectRef<Map<String, String>> objectRef, Activity activity) {
        super(0);
        this.this$0 = aISkuGalaxyBottomBarVMV2;
        this.$productId = str;
        this.$skuInfo = galaxySKUInfo;
        this.$shippingCarriedId = str2;
        this.$map = objectRef;
        this.$activity = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX INFO: renamed from: invoke$lambda-3$lambda-2, reason: not valid java name */
    public static final void m821invoke$lambda3$lambda2(AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2, Ref.ObjectRef objectRef, androidx.lifecycle.d0 d0Var, long j, com.alibaba.arch.i iVar) throws JSONException {
        Object obj;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64919654")) {
            iSurgeon.surgeon$dispatch("64919654", new Object[]{aISkuGalaxyBottomBarVMV2, objectRef, d0Var, Long.valueOf(j), iVar});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuGalaxyBottomBarVMV2, "this$0");
        kotlin.jvm.internal.i.f(objectRef, "$map");
        kotlin.jvm.internal.i.f(d0Var, "$this_apply");
        Map map = (Map) objectRef.element;
        kotlin.jvm.internal.i.e(iVar, "it");
        AISkuGalaxyBottomBarVMV2.X0(aISkuGalaxyBottomBarVMV2, map, iVar);
        d0Var.m(iVar);
        AISkuAddToShopcartResultPdpExtend aISkuAddToShopcartResultPdpExtend = (AISkuAddToShopcartResultPdpExtend) iVar.b;
        if (aISkuAddToShopcartResultPdpExtend == null || !((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend).isSuccess) {
            if (TextUtils.isEmpty(aISkuAddToShopcartResultPdpExtend != null ? ((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend).cartId : null)) {
                Object obj2 = aISkuAddToShopcartResultPdpExtend != null ? ((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend).exception : null;
                AeResultException aeResultException = obj2 instanceof AeResultException ? (AeResultException) obj2 : null;
                String str = aeResultException != null ? aeResultException.code : null;
                if (str == null) {
                    str = "SkuAddCartError";
                }
                String str2 = str;
                String message = aeResultException != null ? aeResultException.getMessage() : null;
                try {
                    Map mapE = com.aliexpress.android.moduleaisku.util.o.a.e(aISkuGalaxyBottomBarVMV2.N0(), false);
                    obj = Result.constructor-impl(mapE != null ? new JSONObject(mapE) : null);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                i70.k.a("SKU", "AddCart", str2, message, null, (JSONObject) (Result.isFailure-impl(obj) ? null : obj), 16);
            } else {
                if (aISkuGalaxyBottomBarVMV2.N0().o3()) {
                    com.aliexpress.android.moduleaisku.util.a0.a.c();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("userTextType", "Success");
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                if (aISkuAddToShopcartResultPdpExtend != null || (string = ((AddToShopcartResult) aISkuAddToShopcartResultPdpExtend).describe) == null) {
                    string = com.aidc.immortal.a.a.getString(2131888860);
                }
                i70.k.b("SKU", "AddCart", jCurrentTimeMillis, string, null, jSONObject, 16);
            }
        } else {
            if (aISkuGalaxyBottomBarVMV2.N0().o3()) {
                com.aliexpress.android.moduleaisku.util.a0.a.c();
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("userTextType", "Success");
            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
            if (aISkuAddToShopcartResultPdpExtend != null) {
                string = com.aidc.immortal.a.a.getString(2131888860);
            } else {
                string = com.aidc.immortal.a.a.getString(2131888860);
            }
            i70.k.b("SKU", "AddCart", jCurrentTimeMillis2, string, null, jSONObject2, 16);
        }
        d0Var.o(d0Var);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m822invoke();
        return kotlin.l.a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m822invoke() {
        Object objD;
        i70.a aVar;
        i70.a aVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24957452")) {
            iSurgeon.surgeon$dispatch("-24957452", new Object[]{this});
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final androidx.lifecycle.d0<com.alibaba.arch.i<AISkuAddToShopcartResultPdpExtend>> d0VarJ1 = this.this$0.j1();
        final AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = this.this$0;
        String str = this.$productId;
        GalaxySKUInfo galaxySKUInfo = this.$skuInfo;
        String str2 = this.$shippingCarriedId;
        final Ref.ObjectRef<Map<String, String>> objectRef = this.$map;
        Activity activity = this.$activity;
        q70.a aVarN1 = aISkuGalaxyBottomBarVMV2.n1();
        androidx.lifecycle.d0<Integer> d0VarT1 = aISkuGalaxyBottomBarVMV2.t1();
        if (d0VarT1 == null || d0VarT1.e()) {
            objD = d0VarT1.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(Integer.class);
            if (obj == null) {
                obj = a.a;
                linkedHashMap.put(Integer.class, obj);
            }
            androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
            objD = aq0.a0.a(d0VarT1, f0Var, f0Var);
        }
        Integer num = (Integer) objD;
        int iIntValue = num != null ? num.intValue() : 1;
        Map map = (Map) objectRef.element;
        Map<String, i70.a.C0141a> mapC = null;
        if (aISkuGalaxyBottomBarVMV2.N0().z2() && (aVar = (i70.a) aISkuGalaxyBottomBarVMV2.N0().c2().d()) != null && aVar.d() && (aVar2 = (i70.a) aISkuGalaxyBottomBarVMV2.N0().c2().d()) != null) {
            mapC = aVar2.c();
        }
        d0VarJ1.n(aVarN1.a(str, iIntValue, galaxySKUInfo, str2, map, activity, mapC), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.viewmodel.b0
            public final void onChanged(Object obj2) throws JSONException {
                Ref.ObjectRef objectRef2 = objectRef;
                androidx.lifecycle.d0 d0Var = d0VarJ1;
                AISkuGalaxyBottomBarVMV2$addToCart$1.m821invoke$lambda3$lambda2(aISkuGalaxyBottomBarVMV2, objectRef2, d0Var, jCurrentTimeMillis, (com.alibaba.arch.i) obj2);
            }
        });
    }
}
