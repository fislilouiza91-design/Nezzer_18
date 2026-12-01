package com.aliexpress.android.aeaicart.usecase;

import android.os.Bundle;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.types.summary.PriceBlockItem;
import com.aliexpress.android.aeaicart.types.summary.SummaryItemInfo;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel;
import com.aliexpress.android.aeaicart.viewmodel.parser.PageConfig;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CheckoutUseCase extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public PageViewModel.a b;

    public final String b() {
        Map<String, Object> mapI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1659254668")) {
            return (String) iSurgeon.surgeon$dispatch("1659254668", new Object[]{this});
        }
        lu.b bVarA = a();
        Object obj = (bVarA == null || (mapI = bVarA.i()) == null) ? null : mapI.get("siteType");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "cart";
        }
        return android.taobao.windvane.extra.uc.i.b("{\"fromPage\":\"", str, "\"}");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$2] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c(boolean z) {
        Object obj;
        SummaryItemInfo summaryItemInfoA;
        Object obj2;
        List<PriceBlockItem> priceBlockList;
        final String strN;
        SummaryItemInfo summaryItemInfoA2;
        Object obj3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789807076")) {
            iSurgeon.surgeon$dispatch("789807076", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        lu.b bVarA = a();
        if (bVarA == null) {
            return;
        }
        IGalaxyComponent iGalaxyComponentM = bVarA.m();
        if (iGalaxyComponentM == null) {
            com.aliexpress.service.utils.l.c("CheckoutUseCase", "summaryComponent is null, cannot proceed checkout", new Object[0]);
            return;
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(j61.a.b().k()));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        if (!((Boolean) obj).booleanValue()) {
            PageViewModel.a aVar = this.b;
            if (aVar != 0) {
                aVar.c(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m135invoke();
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m135invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1438705459")) {
                            iSurgeon2.surgeon$dispatch("1438705459", new Object[]{this});
                            return;
                        }
                        lu.b bVarA2 = this.this$0.a();
                        if (bVarA2 != null) {
                            bVarA2.A(CartScene.Default.INSTANCE);
                            bVarA2.r(null);
                            bVarA2.c().a("reload", h0.b(new Pair("trigger", "silentRefresh")));
                        }
                    }
                });
                return;
            }
            return;
        }
        JSONObject fields = iGalaxyComponentM.getFields();
        if (z) {
            if (fields != null) {
                try {
                    JSONObject jSONObject = fields.getJSONObject("splitOrderTabVO");
                    if (jSONObject != null) {
                        summaryItemInfoA2 = SummaryItemInfo.INSTANCE.a(jSONObject);
                    } else {
                        summaryItemInfoA2 = null;
                    }
                    obj3 = Result.constructor-impl(summaryItemInfoA2);
                } catch (Throwable th2) {
                    obj3 = Result.constructor-impl(kotlin.g.a(th2));
                }
            } else {
                summaryItemInfoA2 = null;
                obj3 = Result.constructor-impl(summaryItemInfoA2);
            }
            Object obj4 = Result.isFailure-impl(obj3) ? null : obj3;
            Bundle bundle = new Bundle();
            bundle.putSerializable("splitOrderDataKey", (SummaryItemInfo) obj4);
            PageViewModel.a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.d(bundle);
                return;
            }
            return;
        }
        if (fields != null) {
            try {
                JSONObject jSONObject2 = fields.getJSONObject("summaryTabVO");
                if (jSONObject2 != null) {
                    summaryItemInfoA = SummaryItemInfo.INSTANCE.a(jSONObject2);
                } else {
                    summaryItemInfoA = null;
                }
                obj2 = Result.constructor-impl(summaryItemInfoA);
            } catch (Throwable th3) {
                obj2 = Result.constructor-impl(kotlin.g.a(th3));
            }
        } else {
            summaryItemInfoA = null;
            obj2 = Result.constructor-impl(summaryItemInfoA);
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        SummaryItemInfo summaryItemInfo = (SummaryItemInfo) obj2;
        if (summaryItemInfo == null || (priceBlockList = summaryItemInfo.getPriceBlockList()) == null || priceBlockList.isEmpty()) {
            com.aliexpress.service.utils.l.c("CheckoutUseCase", "summaryTabVO.priceBlockList is empty", new Object[0]);
            return;
        }
        List<PriceBlockItem> priceBlockList2 = summaryItemInfo.getPriceBlockList();
        PriceBlockItem priceBlockItem = priceBlockList2 != null ? priceBlockList2.get(0) : null;
        if (priceBlockItem == null) {
            com.aliexpress.service.utils.l.c("CheckoutUseCase", "priceBlockList[0] is null", new Object[0]);
            return;
        }
        List<String> splitOrderItemsIds = priceBlockItem.getSplitOrderItemsIds();
        if (splitOrderItemsIds == null || (strN = kotlin.collections.y.N(splitOrderItemsIds, ",", (String) null, (String) null, (kv1.l) null, 62)) == null) {
            strN = InitSecurityBridge.BLANK_STRING;
        }
        String couponInfo = priceBlockItem.getCouponInfo();
        if (couponInfo == null || couponInfo.length() == 0) {
            d(strN);
            return;
        }
        PageViewModel.a aVar3 = this.b;
        if (aVar3 != 0) {
            aVar3.a(couponInfo, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m136invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m136invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1567788178")) {
                        iSurgeon2.surgeon$dispatch("1567788178", new Object[]{this});
                        return;
                    }
                    try {
                        EventCenter.b().d(EventBean.build(EventType.build("AECouponDidAcquire", 2184)));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th4) {
                        Result.constructor-impl(kotlin.g.a(th4));
                    }
                    this.this$0.d(strN);
                }
            });
        }
    }

    public final void d(@NotNull String str) {
        Bundle bundle;
        Map<String, Object> mapI;
        String jSONString;
        PageConfig pageConfigG;
        PageConfig.PriceLogInfo priceLogInfo;
        JSONObject cartPriceInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-396554436")) {
            iSurgeon.surgeon$dispatch("-396554436", new Object[]{this, str, Boolean.FALSE});
            return;
        }
        kotlin.jvm.internal.i.f(str, "selectedCartIds");
        if (kotlin.text.w.E(str)) {
            com.aliexpress.service.utils.l.c("CheckoutUseCase", "selectedCartIds is blank, skip jump", new Object[0]);
            return;
        }
        try {
            wu.d dVar = wu.d.a;
            lu.b bVarA = a();
            wu.d.f(dVar, bVarA != null ? bVarA.h() : null, "CART_JUMP_PO_TRACK", new LinkedHashMap());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1921667989")) {
            bundle = (Bundle) iSurgeon2.surgeon$dispatch("-1921667989", new Object[]{this, str, Boolean.FALSE});
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putString("shopcartIds", str);
            bundle2.putBoolean("hasSplitOrder", false);
            try {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1403402464")) {
                    jSONString = (String) iSurgeon3.surgeon$dispatch("1403402464", new Object[]{this});
                } else {
                    lu.b bVarA2 = a();
                    jSONString = (bVarA2 == null || (pageConfigG = bVarA2.g()) == null || (priceLogInfo = pageConfigG.getPriceLogInfo()) == null || (cartPriceInfo = priceLogInfo.getCartPriceInfo()) == null) ? null : cartPriceInfo.toJSONString();
                }
                bundle2.putString("lastPagePriceInfo", jSONString);
                bundle2.putString("lastPageLogisticsInfo", b());
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            lu.b bVarA3 = a();
            Object obj = (bVarA3 == null || (mapI = bVarA3.i()) == null) ? null : mapI.get("siteType");
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 == null) {
                str2 = "cart";
            }
            bundle2.putString("pageFrom", str2);
            bundle2.putString("enablePreloadFromCart", "false");
            lu.b bVarA4 = a();
            CartScene cartSceneL = bVarA4 != null ? bVarA4.l() : null;
            if (cartSceneL != null && !cartSceneL.equals(CartScene.Default.INSTANCE) && !cartSceneL.equals(CartScene.Null.INSTANCE)) {
                bundle2.putString("cartUniqueId", cartSceneL.getRawValue());
            }
            bundle = bundle2;
        }
        PageViewModel.a aVar = this.b;
        if (aVar != null) {
            aVar.b(bundle);
        }
    }

    public final void e(@Nullable PageViewModel.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730592336")) {
            iSurgeon.surgeon$dispatch("-730592336", new Object[]{this, aVar});
        } else {
            this.b = aVar;
        }
    }
}
