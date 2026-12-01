package ut0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f71002a;

    static {
        HashMap map = new HashMap();
        f71002a = map;
        map.put("native/goto/groupbuy", "com.aliexpress.module.navigation.dispatchers.AEGotoGroupBuy");
        map.put("webapp/system/game325", "com.aliexpress.module.navigation.dispatchers.AECmdGameApi");
        map.put("webapp/redirect/url", "com.aliexpress.module.navigation.dispatchers.AECmdGo");
        map.put("webapp/system/islogin", "com.aliexpress.module.navigation.dispatchers.AECmdIsLogin");
        map.put("store/home", "com.aliexpress.module.navigation.dispatchers.AECmdStoreHome");
        map.put("webapp/system/send", "com.aliexpress.module.navigation.dispatchers.AECmdSend");
        map.put("webapp/system/upload/photo", "com.aliexpress.module.navigation.dispatchers.AECmdUploadPhoto");
        map.put("webapp/window/shake", "com.aliexpress.module.navigation.dispatchers.AECmdShake");
        map.put("webapp/system/copy", "com.aliexpress.module.navigation.dispatchers.AECmdCopy");
        map.put("webapp/window/toast", "com.aliexpress.module.navigation.dispatchers.AECmdToast");
        map.put("webapp/system/contactseller", "com.aliexpress.module.navigation.dispatchers.AEContactSeller");
        map.put("opendispute", "com.aliexpress.module.navigation.dispatchers.AECmdDisputeOpen");
        map.put("webapp/goto/url", "com.aliexpress.module.navigation.dispatchers.AECmdGo");
        map.put("account/settingTheme", "com.aliexpress.module.navigation.dispatchers.AEDispatcherAccountSettingTheme");
        map.put("webapp/interactive/playservice", "com.aliexpress.module.navigation.dispatchers.AECmdPlayService");
        map.put("webapp/gdpr/save", "com.aliexpress.module.navigation.dispatchers.AECmdGDPRSave");
        map.put("docointask", "com.aliexpress.module.navigation.dispatchers.AECmdCoinTask");
        map.put("webapp/window/closeShakeMode", "com.aliexpress.module.navigation.dispatchers.AECmdShakeClose");
        map.put("search/event", "com.aliexpress.module.navigation.dispatchers.AEViewSearchEvent");
        map.put("app/login/googlecredentials", "com.aliexpress.module.navigation.dispatchers.AECmdGoogleCredentialsLogin");
        map.put("QandADetail", "com.aliexpress.module.navigation.dispatchers.QandADetailExecutor");
        map.put("native/data/service", "com.aliexpress.module.navigation.dispatchers.AECmdDataService");
        map.put("function/opennotificationreminder", "com.aliexpress.module.navigation.dispatchers.AEDispatcherNotificationCloseGuide");
        map.put("component/top_notification_bar", "com.aliexpress.module.navigation.dispatchers.AEDispatcherOpenNotification");
        map.put("native/goto/url", "com.aliexpress.module.navigation.dispatchers.AECmdGo");
        map.put("app/nav", "com.aliexpress.module.navigation.dispatchers.AppNavDispatcher");
        map.put("webapp/window/openShakeMode", "com.aliexpress.module.navigation.dispatchers.AECmdShakeOpen");
        map.put("feedbacklist2photoreview", "com.aliexpress.module.navigation.dispatchers.AECmdCanShareOrderList");
        map.put("app/poplist/runtimepull", "com.aliexpress.module.navigation.dispatchers.AECmdPopRuntimePullRequest");
        map.put("app/poplist/updaterequest", "com.aliexpress.module.navigation.dispatchers.AECmdPopxListUpdateRequest");
        map.put("webapp/datatrack/page", "com.aliexpress.module.navigation.dispatchers.AECmdTrackPage");
        map.put("search/albume", "com.aliexpress.module.navigation.dispatchers.AlbumDetailExecutor");
        map.put("webapp/system/saveimg", "com.aliexpress.module.navigation.dispatchers.AECmdSaveImg");
        map.put("webapp/window/size", "com.aliexpress.module.navigation.dispatchers.AECmdWinSize");
        map.put("webapp/system/battery", "com.aliexpress.module.navigation.dispatchers.AECmdBattery");
        map.put("Logistics", "com.aliexpress.module.navigation.dispatchers.AECmdMyTrackInfo");
        map.put("component/bottom_sheet", "com.aliexpress.module.navigation.dispatchers.AEDispatcherOpenBottonSheet");
        map.put("webapp/datatrack/event", "com.aliexpress.module.navigation.dispatchers.AECmdTrackEvent");
        map.put("webapp/system/showimg", "com.aliexpress.module.navigation.dispatchers.AECmdShowImg");
        map.put("webapp/window/landscape", "com.aliexpress.module.navigation.dispatchers.AECmdLandScape");
        map.put("getCoupon", "com.aliexpress.module.navigation.dispatchers.AECmdGetCoupon");
        map.put("canShareOrderList", "com.aliexpress.module.navigation.dispatchers.AECmdCanShareOrderList");
        map.put("webapp/system/sendwithlogin", "com.aliexpress.module.navigation.dispatchers.AECmdSendWithLogin");
        map.put("webapp/system/login", "com.aliexpress.module.navigation.dispatchers.AECmdLogin");
        map.put("webapp/share", "com.aliexpress.module.navigation.dispatchers.AECmdShare");
        map.put("app/notification", "com.aliexpress.module.navigation.dispatchers.AECmdNotification");
        map.put("search", "com.aliexpress.module.navigation.dispatchers.AEViewSearch");
        map.put("webapp/gdpr/get", "com.aliexpress.module.navigation.dispatchers.AECmdGDPRGet");
        map.put("coins/refreshUserCoinsInfo", "com.aliexpress.module.navigation.dispatchers.AECmdCoinsRefreshUserCoinsInfo");
        map.put("search/images", "com.aliexpress.module.navigation.dispatchers.AEViewSearchImage");
        map.put("webapp/system/network", "com.aliexpress.module.navigation.dispatchers.AECmdNetWork");
        map.put("disputedetail", "com.aliexpress.module.navigation.dispatchers.AECmdDisputeDetail");
        map.put("address", "com.aliexpress.module.navigation.dispatchers.AECmdAddress");
        map.put("address/address/clearance", "com.aliexpress.module.navigation.dispatchers.AEAddressClearanceDialog");
        map.put("order/qrPayment", "com.aliexpress.module.navigation.dispatchers.AEDispatcherOrderConfirm");
        map.put("app/poplayer", "com.aliexpress.module.navigation.dispatchers.AECmdPoplayer");
        map.put("webapp/window/dismiss", "com.aliexpress.module.navigation.dispatchers.AECmdWinDismiss");
        map.put("webapp/system/storeProducts", "com.aliexpress.module.navigation.dispatchers.AEViewStoreProducts");
        map.put("webapp/system/appinfo", "com.aliexpress.module.navigation.dispatchers.AECmdAppInfo");
        map.put("webapp/window/portrait", "com.aliexpress.module.navigation.dispatchers.AECmdPortrait");
        map.put("app/poplayer/triggershake", "com.aliexpress.module.navigation.dispatchers.AECmdPoplayerTriggerShake");
        map.put("search/mainSearch", "com.aliexpress.module.navigation.dispatchers.AEViewSearch");
    }

    public static Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1963115221") ? (Map) iSurgeon.surgeon$dispatch("1963115221", new Object[0]) : f71002a;
    }
}
