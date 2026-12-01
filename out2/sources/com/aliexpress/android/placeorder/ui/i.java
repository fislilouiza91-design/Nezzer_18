package com.aliexpress.android.placeorder.ui;

import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.placeorder.types.half.SemiAddressFloorData;
import com.aliexpress.android.placeorder.types.half.SemiTotalFloorData;
import com.aliexpress.android.placeorder.ui.ahe.AHEAePlaceOrderAsyncEventHandler;
import com.aliexpress.android.placeorder.ui.ahe.AHEDataParserPoReadPageSharedData;
import com.aliexpress.android.placeorder.ui.ahe.AHEDataParserPoWritePageSharedData;
import com.aliexpress.android.placeorder.ui.ahe.AHEPOUpdateUltronEventHandler;
import com.aliexpress.android.placeorder.ui.ahe.AHEPoPageRefreshEventHandler;
import com.aliexpress.android.placeorder.ui.ahe.AHERedirectToStepPoEventHandler;
import com.aliexpress.android.placeorder.ui.ahe.PlaceOrderAHEAdapterDelegate;
import com.aliexpress.android.placeorder.ui.floors.address.AHEPoClickAddressEventHandler;
import com.aliexpress.android.placeorder.ui.floors.clearance.AHEPoClickClearanceEventHandler;
import com.aliexpress.android.placeorder.ui.floors.productitem.AHEPoClickGroupInfoEventHandler;
import com.aliexpress.android.placeorder.ui.floors.promocode.AHEPoClickPromoCodeEventHandler;
import com.aliexpress.android.placeorder.ui.floors.shipping.AHEPoChangeAddressTypeEventHandler;
import com.aliexpress.android.placeorder.ui.floors.shipping.AHEPoClickShippingEventHandler;
import com.aliexpress.android.placeorder.ui.floors.shoptitle.AHEPoClickShopTitleEventHandler;
import com.aliexpress.android.placeorder.ui.floors.summary.AHEPoClickSummaryEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.event.AHEBindSpmEventHandler;
import com.aliexpress.component.ahe.event.AHEExposureEventHandler;
import com.aliexpress.component.ahe.view.AHEAEImageViewWidgetNodeV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final i a = new i();

    @NotNull
    public final x0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "451865858")) {
            return (x0) iSurgeon.surgeon$dispatch("451865858", new Object[]{this});
        }
        x0 x0Var = new x0(new AHEEngineConfig.a("placeorder").k(true).g("placeorder").d().a());
        AHEngine aHEngineH = x0Var.h();
        aHEngineH.W(6256647637976761615L, new AHEAEImageViewWidgetNodeV2.Builder());
        aHEngineH.T(AHEExposureEventHandler.DX_EVENT_EXPOSURE, new AHEExposureEventHandler());
        aHEngineH.T(AHEBindSpmEventHandler.DX_EVENT_BINDSPM, new AHEBindSpmEventHandler());
        aHEngineH.T(AHEPoClickAddressEventHandler.AHE_EVENT_ADDRESS, new AHEPoClickAddressEventHandler());
        aHEngineH.T(AHEPoClickClearanceEventHandler.AHE_EVENT_CLICK_CLEARANCE, new AHEPoClickClearanceEventHandler());
        aHEngineH.T(AHEPoClickSummaryEventHandler.AHE_EVENT_CLICK_SUMMARY, new AHEPoClickSummaryEventHandler());
        aHEngineH.T(AHEPoClickGroupInfoEventHandler.AHE_EVENT_KEY, new AHEPoClickGroupInfoEventHandler());
        aHEngineH.T(AHEPOUpdateUltronEventHandler.AHE_EVENT_KEY, new AHEPOUpdateUltronEventHandler());
        aHEngineH.T(AHEAePlaceOrderAsyncEventHandler.AHE_EVENT_KEY, new AHEAePlaceOrderAsyncEventHandler());
        aHEngineH.T(AHEPoClickShopTitleEventHandler.AHE_EVENT_KEY, new AHEPoClickShopTitleEventHandler());
        aHEngineH.T(AHEPoClickPromoCodeEventHandler.AHE_EVENT_CLICK_PROMO_CODE, new AHEPoClickPromoCodeEventHandler());
        aHEngineH.T(AHEPoChangeAddressTypeEventHandler.AHE_EVENT_KEY, new AHEPoChangeAddressTypeEventHandler());
        aHEngineH.T(AHEPoClickShippingEventHandler.AHE_EVENT_KEY, new AHEPoClickShippingEventHandler());
        aHEngineH.T(596685058997605181L, new AHEPoPageRefreshEventHandler());
        aHEngineH.T(AHERedirectToStepPoEventHandler.AHE_EVENT_REDIRECT_TO_STEP_PO, new AHERedirectToStepPoEventHandler());
        x0Var.m(AHEDataParserPoReadPageSharedData.AHE_EVENT_KEY, new AHEDataParserPoReadPageSharedData());
        x0Var.m(AHEDataParserPoWritePageSharedData.AHE_EVENT_KEY, new AHEDataParserPoWritePageSharedData());
        return x0Var;
    }

    @NotNull
    public final PlaceOrderAHEAdapterDelegate b(@NotNull ANCAdapterHelper aNCAdapterHelper, @NotNull x0 x0Var, @NotNull kv1.a<? extends com.aliexpress.android.placeorder.viewmodel.g> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1301958091")) {
            return (PlaceOrderAHEAdapterDelegate) iSurgeon.surgeon$dispatch("-1301958091", new Object[]{this, aNCAdapterHelper, x0Var, aVar});
        }
        kotlin.jvm.internal.i.f(x0Var, "router");
        IAncItemModel.Companion companion = IAncItemModel.INSTANCE;
        aNCAdapterHelper.n(new k80.d(aVar), companion.viewTypeId("native", "aeg_divider_section", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new k80.c(), companion.viewTypeId("native", "aeg_divider_rainbow_line", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new k80.a(), companion.viewTypeId("native", "aeg_divider_line", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new o80.f(), companion.viewTypeId("native", "aeg_order_total_std", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new com.aliexpress.android.placeorder.ui.floors.payment.a(), companion.viewTypeId("native", "aeg_payment_checkout_std", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new l80.a(), companion.viewTypeId("native", "aeg_empty_checkout_std", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new m80.a(), companion.viewTypeId("native", "aeg_error_products_area_std", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new t80.a(), companion.viewTypeId("native", "aeg_step_guide_std", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new p80.a(), companion.viewTypeId("native", "aeg_pick_up_point_std", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new q80.a(), companion.viewTypeId("native", "aeg_pickup_time_std", InitSecurityBridge.BLANK_STRING));
        aNCAdapterHelper.n(new com.aliexpress.android.placeorder.ui.floors.collectorder.b(), companion.viewTypeId("native", "aeg_addon_fusion_order_std", InitSecurityBridge.BLANK_STRING));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-745885726")) {
            iSurgeon2.surgeon$dispatch("-745885726", new Object[]{this, aNCAdapterHelper});
        } else {
            aNCAdapterHelper.n(new com.aliexpress.android.placeorder.ui.floors.semiaddress.a(), companion.viewTypeId("native", SemiAddressFloorData.COMP_NAME, InitSecurityBridge.BLANK_STRING));
            aNCAdapterHelper.n(new s80.a(), companion.viewTypeId("native", "aeg_semi_clearance_content_std", InitSecurityBridge.BLANK_STRING));
            aNCAdapterHelper.n(new com.aliexpress.android.placeorder.ui.floors.semitotal.d(), companion.viewTypeId("native", SemiTotalFloorData.COMP_NAME, InitSecurityBridge.BLANK_STRING));
            aNCAdapterHelper.n(new com.aliexpress.android.placeorder.ui.floors.semipaynow.b(), companion.viewTypeId("native", "aeg_pay_now_button_std", InitSecurityBridge.BLANK_STRING));
        }
        PlaceOrderAHEAdapterDelegate placeOrderAHEAdapterDelegate = new PlaceOrderAHEAdapterDelegate(x0Var);
        placeOrderAHEAdapterDelegate.setLifecycleOwner(aNCAdapterHelper.h());
        aNCAdapterHelper.g().E().k(IAncItemModel.class, placeOrderAHEAdapterDelegate);
        return placeOrderAHEAdapterDelegate;
    }
}
