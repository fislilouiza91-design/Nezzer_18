package ut0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f71003a;

    static {
        HashMap map = new HashMap();
        f71003a = map;
        map.put(kg0.a.PREFIX_START_APP, "com.aliexpress.module.navigation.dispatchers.AEDispatcherHome");
        map.put("update/country", "com.aliexpress.module.navigation.dispatchers.AEUpdateCountryCode");
        map.put(kg0.a.PREFIX_SELLER_FEEDBACK, "com.aliexpress.module.navigation.dispatchers.AEDispatcherSellerFeedback");
        map.put(kg0.a.PREFIX_MOBILE_RECHARGE, "com.aliexpress.module.navigation.dispatchers.AEDispatcherMobileRecharge");
        map.put(kg0.a.PREFIX_WISHLIST_REDUCED, "com.aliexpress.module.navigation.dispatchers.AEDispatcherWishListReduced");
        map.put(kg0.a.PREFIX_GOTO_URL, "com.aliexpress.module.navigation.dispatchers.AEDispatcherGotoUrl");
        map.put(kg0.a.PREFIX_FEEDBACK_TO_SNS, "com.aliexpress.module.navigation.dispatchers.AEDispatcherFeedBackToSNS");
        map.put("account/auto_login", "com.aliexpress.module.navigation.dispatchers.AEAccountAutoLogin");
        map.put("goto/page", "com.aliexpress.module.navigation.dispatchers.AEDispatcherGotoUrl");
        map.put(kg0.a.PREFIX_RECOMMEND, "com.aliexpress.module.navigation.dispatchers.AEDispatcherDetail");
        map.put("usergrowth", "com.aliexpress.module.navigation.dispatchers.AEDispatcherUserGrowth");
        map.put(kg0.a.PREFIX_PRODUCT_SHIPPING, "com.aliexpress.module.navigation.dispatchers.AEDispatcherShipping");
    }

    public static Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-404154694") ? (Map) iSurgeon.surgeon$dispatch("-404154694", new Object[0]) : f71003a;
    }
}
