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
import com.aliexpress.module.placeorder.service.internal.PlaceOrderPageFlash;
import com.aliexpress.module.shopcart.service.constants.CartConst;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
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

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public PageViewModel.a f17170b;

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
    public final void c(boolean z12) {
        Object objM197constructorimpl;
        SummaryItemInfo summaryItemInfoA;
        Object objM197constructorimpl2;
        List<PriceBlockItem> priceBlockList;
        final String strN;
        SummaryItemInfo summaryItemInfoA2;
        Object objM197constructorimpl3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789807076")) {
            iSurgeon.surgeon$dispatch("789807076", new Object[]{this, Boolean.valueOf(z12)});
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
            objM197constructorimpl = Result.m197constructorimpl(Boolean.valueOf(j61.a.b().k()));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = bool;
        }
        if (!((Boolean) objM197constructorimpl).booleanValue()) {
            PageViewModel.a aVar = this.f17170b;
            if (aVar != 0) {
                aVar.c(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @Override // kv1.a
                    public /* bridge */ /* synthetic */ kotlin.l invoke() {
                        invoke2();
                        return kotlin.l.f58020a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1438705459")) {
                            iSurgeon2.surgeon$dispatch("1438705459", new Object[]{this});
                            return;
                        }
                        lu.b bVarA2 = this.this$0.a();
                        if (bVarA2 != null) {
                            bVarA2.A(CartScene.Default.INSTANCE);
                            bVarA2.r(null);
                            bVarA2.c().a(ProtocolConst.KEY_RELOAD, h0.b(new Pair("trigger", "silentRefresh")));
                        }
                    }
                });
                return;
            }
            return;
        }
        JSONObject fields = iGalaxyComponentM.getFields();
        if (z12) {
            if (fields != null) {
                try {
                    JSONObject jSONObject = fields.getJSONObject("splitOrderTabVO");
                    if (jSONObject != null) {
                        summaryItemInfoA2 = SummaryItemInfo.INSTANCE.a(jSONObject);
                    } else {
                        summaryItemInfoA2 = null;
                    }
                    objM197constructorimpl3 = Result.m197constructorimpl(summaryItemInfoA2);
                } catch (Throwable th3) {
                    objM197constructorimpl3 = Result.m197constructorimpl(kotlin.g.a(th3));
                }
            } else {
                summaryItemInfoA2 = null;
                objM197constructorimpl3 = Result.m197constructorimpl(summaryItemInfoA2);
            }
            Object obj = Result.m203isFailureimpl(objM197constructorimpl3) ? null : objM197constructorimpl3;
            Bundle bundle = new Bundle();
            bundle.putSerializable("splitOrderDataKey", (SummaryItemInfo) obj);
            PageViewModel.a aVar2 = this.f17170b;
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
                objM197constructorimpl2 = Result.m197constructorimpl(summaryItemInfoA);
            } catch (Throwable th4) {
                objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th4));
            }
        } else {
            summaryItemInfoA = null;
            objM197constructorimpl2 = Result.m197constructorimpl(summaryItemInfoA);
        }
        if (Result.m203isFailureimpl(objM197constructorimpl2)) {
            objM197constructorimpl2 = null;
        }
        SummaryItemInfo summaryItemInfo = (SummaryItemInfo) objM197constructorimpl2;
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
        if (splitOrderItemsIds == null || (strN = kotlin.collections.y.N(splitOrderItemsIds, ",", null, null, null, 62)) == null) {
            strN = "";
        }
        String couponInfo = priceBlockItem.getCouponInfo();
        if (couponInfo == null || couponInfo.length() == 0) {
            d(strN);
            return;
        }
        PageViewModel.a aVar3 = this.f17170b;
        if (aVar3 != 0) {
            aVar3.a(couponInfo, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.usecase.CheckoutUseCase$handleCheckout$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ kotlin.l invoke() {
                    invoke2();
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1567788178")) {
                        iSurgeon2.surgeon$dispatch("1567788178", new Object[]{this});
                        return;
                    }
                    try {
                        EventCenter.b().d(EventBean.build(EventType.build(PlaceOrderPageFlash.GET_COUPON_EVENT_NAME, PlaceOrderPageFlash.GET_COUPON_EVENT_ID)));
                        Result.m197constructorimpl(kotlin.l.f58020a);
                    } catch (Throwable th5) {
                        Result.m197constructorimpl(kotlin.g.a(th5));
                    }
                    this.this$0.d(strN);
                }
            });
        }
    }

    public final void d(@NotNull String selectedCartIds) {
        Bundle bundle;
        Map<String, Object> mapI;
        String jSONString;
        PageConfig pageConfigG;
        PageConfig.PriceLogInfo priceLogInfo;
        JSONObject cartPriceInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-396554436")) {
            iSurgeon.surgeon$dispatch("-396554436", new Object[]{this, selectedCartIds, Boolean.FALSE});
            return;
        }
        kotlin.jvm.internal.i.f(selectedCartIds, "selectedCartIds");
        if (kotlin.text.w.E(selectedCartIds)) {
            com.aliexpress.service.utils.l.c("CheckoutUseCase", "selectedCartIds is blank, skip jump", new Object[0]);
            return;
        }
        try {
            wu.d dVar = wu.d.f72496a;
            lu.b bVarA = a();
            wu.d.f(dVar, bVarA != null ? bVarA.h() : null, "CART_JUMP_PO_TRACK", new LinkedHashMap());
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1921667989")) {
            bundle = (Bundle) iSurgeon2.surgeon$dispatch("-1921667989", new Object[]{this, selectedCartIds, Boolean.FALSE});
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putString("shopcartIds", selectedCartIds);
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
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th3) {
                Result.m197constructorimpl(kotlin.g.a(th3));
            }
            lu.b bVarA3 = a();
            Object obj = (bVarA3 == null || (mapI = bVarA3.i()) == null) ? null : mapI.get("siteType");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                str = "cart";
            }
            bundle2.putString(CartConst.PAGE_FROM, str);
            bundle2.putString("enablePreloadFromCart", "false");
            lu.b bVarA4 = a();
            CartScene cartSceneL = bVarA4 != null ? bVarA4.l() : null;
            if (cartSceneL != null && !cartSceneL.equals(CartScene.Default.INSTANCE) && !cartSceneL.equals(CartScene.Null.INSTANCE)) {
                bundle2.putString("cartUniqueId", cartSceneL.getRawValue());
            }
            bundle = bundle2;
        }
        PageViewModel.a aVar = this.f17170b;
        if (aVar != null) {
            aVar.b(bundle);
        }
    }

    public final void e(@Nullable PageViewModel.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-730592336")) {
            iSurgeon.surgeon$dispatch("-730592336", new Object[]{this, aVar});
        } else {
            this.f17170b = aVar;
        }
    }
}
