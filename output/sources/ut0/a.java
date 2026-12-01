package ut0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f71001a;

    static {
        HashMap map = new HashMap();
        f71001a = map;
        map.put("native/goto/luckyForest/bonusSuccess", "com.aliexpress.module.navigation.dispatchers.UGCCmdCoinsTreeBonus");
        map.put("share/backflow", "com.aliexpress.module.navigation.dispatchers.AECmdUniformShareBack");
        map.put(kg0.a.PREFIX_WISHLIST, "com.aliexpress.module.navigation.dispatchers.AEDispatcherWishList");
        map.put(kg0.a.PREFIX_LIVE_LANDING, "com.aliexpress.module.navigation.dispatchers.AEDispatcherLiveLanding");
        map.put(kg0.a.PREFIX_BUYER_FEEDBACK, "com.aliexpress.module.navigation.dispatchers.AEDispatcherBuyerFeedback");
        map.put(kg0.a.PREFIX_LIVE_STREAM, "com.aliexpress.module.navigation.dispatchers.AEDispatcherLiveStream");
        map.put("checkoutRec", "com.aliexpress.module.navigation.dispatchers.AEDispatcherCheckoutRec");
        map.put(kg0.a.PREFIX_PRODUCT_DETAIL, "com.aliexpress.module.navigation.dispatchers.AEDispatcherDetail");
        map.put("cart", "com.aliexpress.module.navigation.dispatchers.AEDispatcherCart");
        map.put(kg0.a.PREFIX_ADDRESS_EDIT, "com.aliexpress.module.navigation.dispatchers.AEDispatcherAddressEdit");
        map.put(kg0.a.PREFIX_SUPERDEALS, "com.aliexpress.module.navigation.dispatchers.AEDispatcherHome");
        map.put(kg0.a.PREFIX_MYTASK_DETAIL, "com.aliexpress.module.navigation.dispatchers.AEDispatcherMyTaskList");
        map.put(kg0.a.PREFIX_AE_PAY_QUERY_PAY_RESULT, "com.aliexpress.module.navigation.dispatchers.AEDispatcherAePayQueryPayResult");
        map.put("goto/h5", "com.aliexpress.module.navigation.dispatchers.AEGotoH5");
        map.put("native/goto/luckyForest", "com.aliexpress.module.navigation.dispatchers.UGCCmdCoinsTree");
        map.put("native/goto/category", "com.aliexpress.module.navigation.dispatchers.AEGotoCategory");
        map.put(kg0.a.PREFIX_CURRENCY_SETTING, "com.aliexpress.module.navigation.dispatchers.AEDispatcherCurrencySetting");
        map.put(kg0.a.PREFIX_COD_CONFIRMATION_RESULT, "com.aliexpress.module.navigation.dispatchers.AEDispatcherCODConfirmationResult");
        map.put(kg0.a.PREFIX_COINS_EXCHANGE_PRODUCT_DETAIL, "com.aliexpress.module.navigation.dispatchers.AEDispatcherCoinsExchangeProductDetail");
        map.put("coupon", "com.aliexpress.module.navigation.dispatchers.AEDispatcherMyCoupon");
        map.put(kg0.a.PREFIX_ORDER_LIST, "com.aliexpress.module.navigation.dispatchers.AEDispatcherOrderList");
        map.put("list", "com.aliexpress.module.navigation.dispatchers.AEDispatcherProductList");
        map.put("router/weex", "com.aliexpress.module.navigation.dispatchers.AEGotoWeex");
        map.put("native/goto/darenShow", "com.aliexpress.module.navigation.dispatchers.UGCCmdHomeSpotlightHome");
        map.put("home", "com.aliexpress.module.navigation.dispatchers.AEDispatcherHome");
        map.put(kg0.a.PREFIX_LIVE_DETAIL, "com.aliexpress.module.navigation.dispatchers.AEDispatcherLiveDetail");
        map.put("native/channel", "com.aliexpress.module.navigation.dispatchers.AEGotoChannel");
        map.put(kg0.a.PREFIX_STORECLUB_DETAIL, "com.aliexpress.module.navigation.dispatchers.AEDispatcherStoreClubDetail");
        map.put(kg0.a.PREFIX_ORDER_DETAIL, "com.aliexpress.module.navigation.dispatchers.AEDispatcherOrderDetail");
        map.put(kg0.a.PREFIX_ORDER_CONFIRM, "com.aliexpress.module.navigation.dispatchers.AEDispatcherOrderConfirm");
        map.put(kg0.a.PREFIX_MYSELECTCOUPON, "com.aliexpress.module.navigation.dispatchers.AEDispatcherMySelectCoupon");
        map.put("search/debug", "com.aliexpress.module.navigation.dispatchers.AEDispatcherSearchAddParams");
        map.put(kg0.a.PREFIX_MYTASK_LIST, "com.aliexpress.module.navigation.dispatchers.AEDispatcherMyTaskList");
        map.put(kg0.a.PREFIX_PRODUCT_SKU, "com.aliexpress.module.navigation.dispatchers.AEDispatcherProductSku");
        map.put(kg0.a.PREFIX_PRODUCT_DESC, "com.aliexpress.module.navigation.dispatchers.AEDispatcherDesc");
        map.put("account", "com.aliexpress.module.navigation.dispatchers.AEDispatcherMyAccount");
        map.put("dynamic/broadcastChannel", "com.aliexpress.module.navigation.dispatchers.AECmdDynamicBroadcastChannel");
        map.put("video/videoviewer", "com.aliexpress.module.navigation.dispatchers.AEDispatcherVideoPlay");
    }

    public static Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1100228391") ? (Map) iSurgeon.surgeon$dispatch("-1100228391", new Object[0]) : f71001a;
    }
}
