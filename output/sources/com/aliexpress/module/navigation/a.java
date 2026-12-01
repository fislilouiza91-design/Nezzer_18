package com.aliexpress.module.navigation;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.featuremanager.FeatureLoadingActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.product.service.constants.BundleConstants;
import com.aliexpress.module.traffic.service.ITrafficService;
import com.aliexpress.module.widget.service.constant.WidgetConstant;
import com.aliexpress.service.nav.Nav;
import com.etao.feimagesearch.model.ModelConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class a extends kg0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "Route.AEDispatcher";
    private static final String UNKNOWN_MARK = "?";
    private static final String URL_PRE = "://";
    private static final Map<String, a> dispatcherMap = new HashMap();
    private static final Map<String, String> dispatcherClassMap = new HashMap();

    public static Bundle addSpmBundle(Map<String, String> map, Bundle bundle) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "855561748")) {
            return (Bundle) iSurgeon.surgeon$dispatch("855561748", new Object[]{map, bundle});
        }
        if (map != null && (str = map.get(ModelConstant.SPM)) != null) {
            bundle.putString(ModelConstant.SPM, str);
        }
        return bundle;
    }

    public static void beforeDispatch(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1008899413")) {
            iSurgeon.surgeon$dispatch("1008899413", new Object[]{activity, str});
            return;
        }
        ITrafficService iTrafficService = (ITrafficService) com.alibaba.droid.ripper.c.getServiceInstance(ITrafficService.class);
        if (iTrafficService != null) {
            iTrafficService.trackAffUrl(activity, str);
        }
    }

    @Deprecated
    public static void dispatch(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1870522092")) {
            iSurgeon.surgeon$dispatch("-1870522092", new Object[]{activity, str});
            return;
        }
        com.aliexpress.service.utils.l.a("Router.AEExecutor", str, new Object[0]);
        String prefix = getPrefix(str);
        beforeDispatch(activity, str);
        if (prefix != null && prefix.startsWith("deeplink")) {
            GoogleDeepLinkDispatcher.a(activity, str);
            return;
        }
        a aEDispatcherFromClazzMap = dispatcherMap.get(prefix);
        if (aEDispatcherFromClazzMap == null) {
            aEDispatcherFromClazzMap = getAEDispatcherFromClazzMap(prefix);
        }
        if (aEDispatcherFromClazzMap != null) {
            try {
                HashMap<String, String> mapC = com.aliexpress.common.util.j.c(str);
                if (mapC != null && mapC.containsKey("outSource")) {
                    eu0.f.d(getPrefix(str), mapC.get("outSource"), mapC.get(RemoteMessageConst.MSGID));
                }
                aEDispatcherFromClazzMap.run(null, activity, str);
                return;
            } catch (Exception e12) {
                eu0.i.a("AEDispatcher_dispatch", e12);
                com.aliexpress.service.utils.l.d("", e12, new Object[0]);
                return;
            }
        }
        if (str == null || prefix == null || !FeatureLoadingActivity.intercept(activity, prefix, str)) {
            try {
                HashMap map = new HashMap();
                if (TextUtils.isEmpty(str)) {
                    map.put("url", "emptyUrl");
                } else {
                    map.put("url", str);
                }
                aj1.j.e("DISPATCHER_URL_FAILED", map);
            } catch (Exception e13) {
                eu0.i.a("AEDispatcher_dispatch_url_error", e13);
                com.aliexpress.service.utils.l.d("", e13, new Object[0]);
            }
        }
    }

    private static a getAEDispatcherFromClazzMap(String str) {
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "523189234")) {
            return (a) iSurgeon.surgeon$dispatch("523189234", new Object[]{str});
        }
        synchronized (a.class) {
            try {
                try {
                    aVar = (a) Class.forName(dispatcherClassMap.get(str)).newInstance();
                    dispatcherMap.put(str, aVar);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    HashMap map = new HashMap();
                    map.put("prefix", str);
                    map.put("errorMsg", th2.getMessage());
                    ke.i.u("GetAEDispatcherFromClazzMap_error", map);
                    return null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return aVar;
    }

    public static HashMap<String, String> getParams(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "757081097") ? (HashMap) iSurgeon.surgeon$dispatch("757081097", new Object[]{str}) : com.aliexpress.common.util.j.c(str);
    }

    public static String getPrefix(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619798342")) {
            return (String) iSurgeon.surgeon$dispatch("1619798342", new Object[]{str});
        }
        if (str != null && str.startsWith("http://")) {
            return kg0.a.HTTP_PRODUCT_DETAIL;
        }
        if (str != null && str.indexOf(URL_PRE) >= 0) {
            try {
                return str.substring(str.indexOf(URL_PRE) + 3, str.contains("?") ? str.indexOf("?") : str.length());
            } catch (Exception e12) {
                eu0.i.a("AEDispatcher_getPrefix", e12);
                com.aliexpress.service.utils.l.d("getPrefix error : url = ".concat(str), e12, new Object[0]);
            }
        }
        return null;
    }

    public static void parseBundleFromPdp(Map<String, String> map, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1964279716")) {
            iSurgeon.surgeon$dispatch("1964279716", new Object[]{map, bundle});
            return;
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
        }
        bundle.putString("productId", map.get("productId"));
        bundle.putString("quantity", map.get("q"));
        bundle.putString("skuAttr", map.get("skuAttr"));
        bundle.putString("maxLimit", map.get("maxLimit"));
        bundle.putString(kg0.a.PARA_FROM_PRODUCT_TYPE, map.get(kg0.a.PARA_FROM_PRODUCT_TYPE));
        bundle.putString("actId", map.get("actId"));
        bundle.putString("logisticService", map.get("logisticService"));
        bundle.putString(kg0.a.PARA_FROM_SKUAID, map.get(kg0.a.PARA_FROM_SKUAID));
        if (map.get("hitPreCache") != null) {
            bundle.putString("hitPreCache", map.get("hitPreCache"));
        }
        if (map.get("enablePreCache") != null) {
            bundle.putString("enablePreCache", map.get("enablePreCache"));
        }
        if (map.get("isChoiceProduct") != null) {
            bundle.putString("isChoiceProduct", map.get("isChoiceProduct"));
        }
        if (map.get("umpPromotionId") != null) {
            bundle.putString("umpPromotionId", map.get("umpPromotionId"));
        }
        String str = map.get("isVirtualTypeProduct");
        if (!TextUtils.isEmpty(str)) {
            bundle.putBoolean("isVirtualTypeProduct", Boolean.valueOf(str).booleanValue());
        }
        String str2 = map.get("promotionMode");
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("promotionMode", str2);
            bundle.putString("groupBuyId", map.get("groupBuyId"));
        }
        bundle.putString("INTENTEXTRA_SELECT_PROMISE_INSTANCE", map.get("INTENTEXTRA_SELECT_PROMISE_INSTANCE"));
        bundle.putString("INTENTEXTRA_ITEM_CONDITION", map.get("INTENTEXTRA_ITEM_CONDITION"));
        String str3 = map.get(kg0.a.PARA_FROM_PROMOTION_ID);
        if (!TextUtils.isEmpty(str3)) {
            bundle.putString(kg0.a.PARA_FROM_PROMOTION_ID, str3);
        }
        String str4 = map.get(kg0.a.PARA_FROM_INTERACTION_STR);
        if (!TextUtils.isEmpty(str4)) {
            bundle.putString(kg0.a.PARA_FROM_INTERACTION_STR, str4);
        }
        if (!TextUtils.isEmpty(map.get("promotionType"))) {
            bundle.putString("promotionType", map.get("promotionType"));
        }
        bundle.putString("shopcartIds", map.get("shopcartIds"));
        bundle.putString("hasSplitOrder", map.get("hasSplitOrder"));
        if (!TextUtils.isEmpty(map.get(BundleConstants.BUNDLE_ID))) {
            bundle.putString(BundleConstants.BUNDLE_ID, map.get(BundleConstants.BUNDLE_ID));
        }
        if (TextUtils.isEmpty(map.get("bundleItemsJsonStr"))) {
            return;
        }
        bundle.putString("bundleItemsJsonStr", map.get("bundleItemsJsonStr"));
    }

    public static void register(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983073603")) {
            iSurgeon.surgeon$dispatch("983073603", new Object[]{str, str2});
        } else {
            dispatcherClassMap.put(str, str2);
        }
    }

    public static void unregister(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065193088")) {
            iSurgeon.surgeon$dispatch("1065193088", new Object[]{str});
        } else {
            dispatcherMap.remove(str);
        }
    }

    public void run(android.taobao.windvane.webview.h hVar, Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-835832083")) {
            iSurgeon.surgeon$dispatch("-835832083", new Object[]{this, hVar, activity, str});
        } else if (activity != null) {
            Nav.d(activity).D(603979776).z(WidgetConstant.AE_APP_MAIN_URL);
        }
    }

    public static void register(@NonNull String str, @NonNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1401993738")) {
            iSurgeon.surgeon$dispatch("-1401993738", new Object[]{str, aVar});
        } else {
            dispatcherMap.put(str, aVar);
        }
    }
}
