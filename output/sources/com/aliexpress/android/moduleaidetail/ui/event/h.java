package com.aliexpress.android.moduleaidetail.ui.event;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaidetail.ui.e1;
import com.aliexpress.module.mall.ahe.widget.AHEChoiceAddToCartEventHandler;
import com.aliexpress.module.placeorder.service.internal.PlaceOrderPageFlash;
import com.aliexpress.module.shopcart.service.constants.CartConst;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.Arrays;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e1 f21388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public String f21390c = "";

    public h(@NotNull e1 e1Var) {
        this.f21388a = e1Var;
    }

    public final void a(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "709962919")) {
            iSurgeon.surgeon$dispatch("709962919", new Object[]{this, eventBean});
            return;
        }
        Object obj = eventBean.object;
        String str = this.f21390c;
        String eventName = eventBean.getEventName();
        boolean zA = kotlin.jvm.internal.i.a(eventName, "updateSKUNewFormat".concat(str));
        e1 e1Var = this.f21388a;
        if (zA) {
            e1Var.F(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "update_sku_for_back_pdp".concat(str))) {
            e1Var.q(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "updateSKUPropValueIds".concat(str))) {
            e1Var.E(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "quantityChange".concat(str))) {
            e1Var.w(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "component_visible_event")) {
            e1Var.i(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "update_country_info_for_pdp")) {
            e1Var.j(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "nn_product_add_to_cart".concat(str))) {
            e1Var.t(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "aemart_product_add_to_cart".concat(str))) {
            e1Var.b(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "update_service_info_for_pdp".concat(str))) {
            e1Var.A(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "DX_UpdateShippingEvent")) {
            e1Var.C(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "shipToEvent")) {
            e1Var.B(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "simpleDialogPdp")) {
            e1Var.D(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "go_to_sku_from_evaluate")) {
            e1Var.m(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "normal_go_to_sku")) {
            e1Var.u(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "support_semi_po")) {
            e1Var.I(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "finish_activity")) {
            e1Var.o();
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "ChangeShoppingCartCount")) {
            e1Var.d(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "finishProductDetailActivity".concat(str))) {
            e1Var.n();
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "littleBusinessSwitchProduct")) {
            e1Var.s(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "superLinkEvent")) {
            e1Var.H(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "coupon_dialog_close".concat(str))) {
            e1Var.k(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "updateSKUFromCollectCard")) {
            e1Var.G(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "couponPriceChange".concat(str))) {
            e1Var.l(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "updateSKUFromCollectCard".concat(str))) {
            e1Var.e(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "toH5Panel")) {
            e1Var.p(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "ladderPrice")) {
            e1Var.r(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "recommend_module_show")) {
            e1Var.x(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "remind_me_set")) {
            e1Var.y(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "detailAddCart")) {
            e1Var.a(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, CartConst.CHOICE_BAR_ADD_TO_CART)) {
            e1Var.g(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, AHEChoiceAddToCartEventHandler.CHOICE_EVENT_NAME)) {
            e1Var.f(obj);
            return;
        }
        if (kotlin.jvm.internal.i.a(eventName, "ShopCartEvent")) {
            if (eventBean.getEventId() != 233) {
                e1Var.h();
            }
        } else if (kotlin.jvm.internal.i.a(eventName, "back_from_black_light")) {
            e1Var.c(obj);
        } else if (kotlin.jvm.internal.i.a(eventName, "AEPopLayerRemoveDxViewNotification")) {
            e1Var.z(obj);
        } else if (kotlin.jvm.internal.i.a(eventName, "PopPrivacyRefreshEvent")) {
            e1Var.v();
        }
    }

    public final void b(@Nullable String str) {
        EventType[] eventTypeArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001383672")) {
            iSurgeon.surgeon$dispatch("1001383672", new Object[]{this, str});
            return;
        }
        if (this.f21389b) {
            return;
        }
        this.f21390c = str == null ? "" : str;
        EventCenter eventCenterB = EventCenter.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1671667659")) {
            eventTypeArr = (EventType[]) iSurgeon2.surgeon$dispatch("-1671667659", new Object[]{this});
        } else {
            String str2 = this.f21390c;
            EventType eventTypeBuild = EventType.build("updateSKUNewFormat".concat(str2), 103);
            kotlin.jvm.internal.i.e(eventTypeBuild, "build(\"${Constants.EVENT…_SKU_UPDATE_SKU_EVENT_ID)");
            EventType eventTypeBuild2 = EventType.build("update_sku_for_back_pdp".concat(str2), 2356);
            kotlin.jvm.internal.i.e(eventTypeBuild2, "build(\n            \"${Co…BACK_FOR_PDP_ID\n        )");
            EventType eventTypeBuild3 = EventType.build("updateSKUPropValueIds".concat(str2), 104);
            kotlin.jvm.internal.i.e(eventTypeBuild3, "build(\n            \"${Co…TION_CHANGED_ID\n        )");
            EventType eventTypeBuild4 = EventType.build("quantityChange".concat(str2), 105);
            kotlin.jvm.internal.i.e(eventTypeBuild4, "build(\"${Constants.NEW_S…_SKU_QUANTITY_CHANGED_ID)");
            EventType eventTypeBuild5 = EventType.build("component_visible_event", PlaceOrderPageFlash.GET_COUPON_EVENT_ID);
            kotlin.jvm.internal.i.e(eventTypeBuild5, "build(Constants.COMPONEN…MPONENT_VISIBLE_EVENT_ID)");
            EventType eventTypeBuild6 = EventType.build("update_country_info_for_pdp", 39221);
            kotlin.jvm.internal.i.e(eventTypeBuild6, "build(Constants.UPDATE_C…COUNTRY_FOR_PDP_EVENT_ID)");
            EventType eventTypeBuild7 = EventType.build("nn_product_add_to_cart".concat(str2), 2193);
            kotlin.jvm.internal.i.e(eventTypeBuild7, "build(\"${Constants.NN_PR…UCT_ADD_TO_CART_EVENT_ID)");
            EventType eventTypeBuild8 = EventType.build("aemart_product_add_to_cart".concat(str2), 2198);
            kotlin.jvm.internal.i.e(eventTypeBuild8, "build(\"${Constants.AE_MA…UCT_ADD_TO_CART_EVENT_ID)");
            EventType eventTypeBuild9 = EventType.build("update_service_info_for_pdp".concat(str2), 2355);
            kotlin.jvm.internal.i.e(eventTypeBuild9, "build(\"${Constants.UPDAT…SERVICE_FOR_PDP_EVENT_ID)");
            EventType eventTypeBuild10 = EventType.build("DX_UpdateShippingEvent", 1000);
            kotlin.jvm.internal.i.e(eventTypeBuild10, "build(ShippingEvent.DX_U…UPDATE_SHIPPING_EVENT_ID)");
            EventType eventTypeBuild11 = EventType.build("shipToEvent", 100);
            kotlin.jvm.internal.i.e(eventTypeBuild11, "build(\n            Event…SHIP_TO_CHANGED\n        )");
            EventType eventTypeBuild12 = EventType.build("simpleDialogPdp", 1796);
            kotlin.jvm.internal.i.e(eventTypeBuild12, "build(Constants.KEY_SIMP…KEY_SIMPLE_DIALOG_PDP_ID)");
            EventType eventTypeBuild13 = EventType.build("go_to_sku_from_evaluate", 1801);
            kotlin.jvm.internal.i.e(eventTypeBuild13, "build(Constants.EVALUATE…EVALUATE_GO_SKU_EVENT_ID)");
            EventType eventTypeBuild14 = EventType.build("normal_go_to_sku", 1808);
            kotlin.jvm.internal.i.e(eventTypeBuild14, "build(Constants.NORMAL_G…s.NORMAL_GO_SKU_EVENT_ID)");
            EventType eventTypeBuild15 = EventType.build("support_semi_po", 819);
            kotlin.jvm.internal.i.e(eventTypeBuild15, "build(Constants.EVENT_SU…EVENT_SUPPORT_SEMI_PO_ID)");
            EventType eventTypeBuild16 = EventType.build("finish_activity", SecExceptionCode.SEC_ERROR_LBSRISK);
            kotlin.jvm.internal.i.e(eventTypeBuild16, "build(Constants.FINISH_I…s.FINISH_ITSELF_EVENT_ID)");
            EventType eventTypeBuild17 = EventType.build("ChangeShoppingCartCount", 100);
            kotlin.jvm.internal.i.e(eventTypeBuild17, "build(Constants.EVENT_CH…E_SHOPPING_CART_COUNT_ID)");
            EventType eventTypeBuild18 = EventType.build("finishProductDetailActivity".concat(str2), 107);
            kotlin.jvm.internal.i.e(eventTypeBuild18, "build(\n            \"${Co…AIL_ACTIVITY_ID\n        )");
            EventType eventTypeBuild19 = EventType.build("littleBusinessSwitchProduct", 109);
            kotlin.jvm.internal.i.e(eventTypeBuild19, "build(\n            Const…ITCH_PRODUCT_ID\n        )");
            EventType eventTypeBuild20 = EventType.build("superLinkEvent", 1800);
            kotlin.jvm.internal.i.e(eventTypeBuild20, "build(Constants.SUPER_LI…ants.SUPER_LINK_EVENT_ID)");
            EventType eventTypeBuild21 = EventType.build("coupon_dialog_close".concat(str2), 2192);
            kotlin.jvm.internal.i.e(eventTypeBuild21, "build(\"${Constants.COUPO…ON_DIALOG_CLOSE_EVENT_ID)");
            EventType eventTypeBuild22 = EventType.build("updateSKUFromCollectCard", 2198);
            kotlin.jvm.internal.i.e(eventTypeBuild22, "build(Constants.EVENT_UP…OM_COLLECT_CARD_EVENT_ID)");
            EventType eventTypeBuild23 = EventType.build("couponPriceChange".concat(str2), 106);
            kotlin.jvm.internal.i.e(eventTypeBuild23, "build(\"${Constants.NEW_S…_COUPON_PRICE_CHANGED_ID)");
            EventType eventTypeBuild24 = EventType.build("updateSKUFromCollectCard".concat(str2), 2199);
            kotlin.jvm.internal.i.e(eventTypeBuild24, "build(\"${Constants.EVENT…OICE_2_CART_ANIMATION_ID)");
            EventType eventTypeBuild25 = EventType.build("toH5Panel", 820);
            kotlin.jvm.internal.i.e(eventTypeBuild25, "build(\n            AISku…_TO_H5_PANEL_ID\n        )");
            EventType eventTypeBuild26 = EventType.build("ladderPrice", 1797);
            kotlin.jvm.internal.i.e(eventTypeBuild26, "build(Constants.KEY_LADD…ants.KEY_LADDER_PRICE_ID)");
            EventType eventTypeBuild27 = EventType.build("recommend_module_show", 2196);
            kotlin.jvm.internal.i.e(eventTypeBuild27, "build(Constants.RECOMMEN…END_MODULE_SHOW_EVENT_ID)");
            EventType eventTypeBuild28 = EventType.build("remind_me_set", 102);
            kotlin.jvm.internal.i.e(eventTypeBuild28, "build(Constants.EVENT_RE…s.EVENT_REMIND_ME_SET_ID)");
            EventType eventTypeBuild29 = EventType.build("detailAddCart", 300);
            kotlin.jvm.internal.i.e(eventTypeBuild29, "build(Constants.EVENT_AD…stants.EVENT_ADD_CART_ID)");
            EventType eventTypeBuild30 = EventType.build(CartConst.CHOICE_BAR_ADD_TO_CART, 1003);
            kotlin.jvm.internal.i.e(eventTypeBuild30, "build(Constants.CHOICE_B…HOICE_BAR_ADD_TO_CART_ID)");
            EventType eventTypeBuild31 = EventType.build(AHEChoiceAddToCartEventHandler.CHOICE_EVENT_NAME, 100);
            kotlin.jvm.internal.i.e(eventTypeBuild31, "build(Constants.CHOICE_A…E_ANIM_POSITION_EVENT_ID)");
            EventType eventTypeBuild32 = EventType.build("ShopCartEvent", 101);
            kotlin.jvm.internal.i.e(eventTypeBuild32, "build(Constants.SHOP_CAR…_AFTER_ADD_CART_EVENT_ID)");
            EventType eventTypeBuild33 = EventType.build("ShopCartEvent", 233);
            kotlin.jvm.internal.i.e(eventTypeBuild33, "build(Constants.SHOP_CAR…OAT_LAYER_CLOSE_EVENT_ID)");
            EventType eventTypeBuild34 = EventType.build("back_from_black_light", 1799);
            kotlin.jvm.internal.i.e(eventTypeBuild34, "build(\n            com.a…_BLACK_LIGHT_ID\n        )");
            EventType eventTypeBuild35 = EventType.build("AEPopLayerRemoveDxViewNotification", 19000);
            kotlin.jvm.internal.i.e(eventTypeBuild35, "build(Constants.RESOURCE…URCE_VIEW_CLOSE_EVENT_ID)");
            EventType eventTypeBuild36 = EventType.build("PopPrivacyRefreshEvent", 100);
            kotlin.jvm.internal.i.e(eventTypeBuild36, "build(Constants.POP_PRIV…PRIVACY_REFRESH_EVENT_ID)");
            eventTypeArr = new EventType[]{eventTypeBuild, eventTypeBuild2, eventTypeBuild3, eventTypeBuild4, eventTypeBuild5, eventTypeBuild6, eventTypeBuild7, eventTypeBuild8, eventTypeBuild9, eventTypeBuild10, eventTypeBuild11, eventTypeBuild12, eventTypeBuild13, eventTypeBuild14, eventTypeBuild15, eventTypeBuild16, eventTypeBuild17, eventTypeBuild18, eventTypeBuild19, eventTypeBuild20, eventTypeBuild21, eventTypeBuild22, eventTypeBuild23, eventTypeBuild24, eventTypeBuild25, eventTypeBuild26, eventTypeBuild27, eventTypeBuild28, eventTypeBuild29, eventTypeBuild30, eventTypeBuild31, eventTypeBuild32, eventTypeBuild33, eventTypeBuild34, eventTypeBuild35, eventTypeBuild36};
        }
        eventCenterB.e(this, (EventType[]) Arrays.copyOf(eventTypeArr, eventTypeArr.length));
        this.f21389b = true;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874356875")) {
            iSurgeon.surgeon$dispatch("-1874356875", new Object[]{this});
        } else if (this.f21389b) {
            EventCenter.b().f(this);
            this.f21389b = false;
            this.f21390c = "";
        }
    }

    @Override // com.aliexpress.service.eventcenter.a
    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152152816")) {
            iSurgeon.surgeon$dispatch("1152152816", new Object[]{this, eventBean});
            return;
        }
        if (eventBean == null) {
            return;
        }
        try {
            a(eventBean);
            Result.m197constructorimpl(kotlin.l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
