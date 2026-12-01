package kc;

import androidx.core.app.q;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.h;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import ec.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f14410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f14411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, String> f14412c;

    static {
        ArrayList arrayList = new ArrayList();
        f14410a = arrayList;
        HashMap map = new HashMap();
        f14411b = map;
        HashMap<String, String> map2 = new HashMap<>();
        f14412c = map2;
        map2.put("task.exchangeRewardCoupon", "1E18108AHO70XO4MS7VZQK");
        map2.put("wishlist.addWishItemNew", "1E18108UJMC0XOX46XUK5V");
        map2.put("MobileMessageSeckill.seckillSubScribe", "1E18108UJMC0XOX46XUK5V");
        map2.put("coinGameService.doCoinTask", "1E185166OO27GR8LPVID6S");
        map2.put("Ugc.UgcLikeMobileApi.likeOrUnlikePost", "1E1851658R37GRS8VFI5KM");
        map2.put("Ugc.UgcGameMobileApi.receiveCoupon", "1E18108P06S0XO0Y1RR5S6");
        map2.put("marketing.obtainShoppingCoupon", "1E18516C27Y6GRFX89SBHX");
        map2.put("member.deviceRegister", "1A181087Z111XOB46S2M4Q");
        map2.put("invite.receiveNewUserCoupon", "1E18516I6437GRRL0IZ745");
        map2.put("member.accountActive", "1A181087Z111XOB46S2M4Q");
        map2.put("order.placerechargeorder", "1E185161TELBGR5SWTR05M");
        map2.put("Ugc.CouponMobileApi.getCoupon", "1E18516XB2HBGRQPQVQ8FL");
        map2.put("marketing.getShareShoppingCoupon", "1E185167AJZ6GRT1FDGALJ");
        map2.put("marketing.vote", "1E185164UEV6GR7ZT4LYSO");
        map2.put("home.getFloorDataWithMtee", "DFL7RXO4E38QF5C1XFFJ00");
        map2.put("bricks.getLegacyFloorDataWithMtee", "1E18516UYSQ6GR06PJYMU4");
        map2.put("marketing.assignPlateCouponByPromotionId", "1E18516WIODBGRW2F8OSXC");
        map2.put("order.placeOrder_coin", "1E1851699NIBGRYXAQRZ6U");
        map2.put("MarketingTrialService.doApply", "1E189135E5B2UTJW13ZBMD");
        q.e("order.placeOrder", "order.placeOrder_coin", "payment.applyForPayment", "task.exchangeRewardCoupon", arrayList);
        q.e("MobileApiService.callApiWithTokenH5", "MobileApiService.callApiWithoutTokenH5", "order.orderConfirmEdit", "coupon.sendCouponByAwardCode", arrayList);
        q.e("wishlist.addToWishList", "wishlist.addWishItemNew", "MobileMessageSeckill.seckillSubScribe", "order.orderConfirm", arrayList);
        q.e("gameAPI", "member.register", "member.login", "member.loginandbind", arrayList);
        q.e("member.snslogin", "issue.cancelIssue", "issue.createIssue", "issue.agreeSolution", arrayList);
        q.e("home.getFloorDataWithMtee", "bricks.getLegacyFloorDataWithMtee", "deviceInfo", "coinGameService.doCoinTask", arrayList);
        q.e("marketing.exchangeShoppingCouponWithCoin", "marketing.obtainShoppingCoupon", "Ugc.UgcGameMobileApi.receiveCoupon", "Ugc.UgcLikeMobileApi.likeOrUnlikePost", arrayList);
        q.e("member.deviceRegister", "invite.receiveNewUserCoupon", "member.accountActive", "order.placerechargeorder", arrayList);
        map.put("order.placeOrder", "1");
        map.put("order.placeOrder_coin", "1");
        map.put("payment.applyForPayment", "1");
        map.put("task.exchangeRewardCoupon", "1");
        map.put("MobileApiService.callApiWithTokenH5", "1");
        map.put("MobileApiService.callApiWithoutTokenH5", "1");
        map.put("order.orderConfirmEdit", "1");
        map.put("coupon.sendCouponByAwardCode", "1");
        map.put("wishlist.addToWishList", "1");
        map.put("MobileMessageSeckill.seckillSubScribe", "1");
        map.put("order.orderConfirm", "1");
        map.put("gameAPI", "1");
        map.put("member.register", "1");
        map.put("member.login", "1");
        map.put("member.loginandbind", "1");
        map.put("member.snslogin", "1");
        map.put("issue.cancelIssue", "1");
        map.put("issue.createIssue", "1");
        map.put("issue.agreeSolution", "1");
        map.put("home.getFloorDataWithMtee", "1");
        map.put("bricks.getLegacyFloorDataWithMtee", "1");
        map.put("deviceInfo", "1");
        map.put("coinGameService.doCoinTask", "1");
        map.put("marketing.exchangeShoppingCouponWithCoin", "1");
        map.put("marketing.obtainShoppingCoupon", "1");
        map.put("Ugc.UgcGameMobileApi.receiveCoupon", "1");
        map.put("Ugc.UgcLikeMobileApi.likeOrUnlikePost", "1");
        map.put("member.deviceRegister", "1");
        map.put("invite.receiveNewUserCoupon", "1");
        map.put("member.accountActive", "1");
        map.put("order.placerechargeorder", "1");
    }

    public static void a(GdmOceanNetScene gdmOceanNetScene, g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "85155385")) {
            iSurgeon.surgeon$dispatch("85155385", new Object[]{gdmOceanNetScene, aVar});
            return;
        }
        aVar.a("umidToken", h.f(com.aidc.immortal.a.f6247a));
        aVar.a("umidTokenType", "SECURITY_TOKEN");
        aVar.a("t", String.valueOf(h.e()));
        aVar.a("appKey", y51.c.b().c().c());
        aVar.a("wua", gdmOceanNetScene != null ? gdmOceanNetScene.getWua() : CodeInputView.EMPTY_TEXT);
    }

    public static void b(GdmOceanNetScene gdmOceanNetScene) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833089923")) {
            iSurgeon.surgeon$dispatch("833089923", new Object[]{gdmOceanNetScene});
            return;
        }
        if (gdmOceanNetScene.rr.f7836a != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-721296998")) {
                str = (String) iSurgeon2.surgeon$dispatch("-721296998", new Object[]{gdmOceanNetScene});
            } else {
                String strA = gdmOceanNetScene.rr.f7836a.a("asac");
                if (x.c(strA)) {
                    String apiName = gdmOceanNetScene.getApiName();
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    str = InstrumentAPI.support(iSurgeon3, "-932754366") ? (String) iSurgeon3.surgeon$dispatch("-932754366", new Object[]{apiName}) : f14412c.get(apiName);
                } else {
                    str = strA;
                }
            }
            if (!gdmOceanNetScene.isNeedAddMteeHeader() && str == null && f14411b.get(gdmOceanNetScene.getApiName()) == null) {
                return;
            }
            if (str != null) {
                gdmOceanNetScene.putRequest("asac", str);
            }
            gdmOceanNetScene.putRequest("umidToken", h.f(com.aidc.immortal.a.f6247a));
            gdmOceanNetScene.putRequest("umidTokenType", "SECURITY_TOKEN");
            gdmOceanNetScene.putRequest("t", String.valueOf(h.e()));
            gdmOceanNetScene.putRequest("wua", gdmOceanNetScene.getWua());
            gdmOceanNetScene.putRequest("aliId", com.aidc.immortal.a.f6250d);
            gdmOceanNetScene.putRequest("appKey", GdmNetConfig.e().d());
            if (GdmNetConfig.e().l()) {
                gdmOceanNetScene.getApiName();
            }
        }
    }

    public static void c(GdmOceanNetScene gdmOceanNetScene, String str, g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835935693")) {
            iSurgeon.surgeon$dispatch("1835935693", new Object[]{gdmOceanNetScene, str, aVar});
            return;
        }
        Iterator it = f14410a.iterator();
        while (it.hasNext()) {
            if (str.contains((String) it.next())) {
                a(gdmOceanNetScene, aVar);
                return;
            }
        }
    }

    public static String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "656927506") ? (String) iSurgeon.surgeon$dispatch("656927506", new Object[0]) : h.g(com.aidc.immortal.a.f6247a);
    }

    public static void e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331885428")) {
            iSurgeon.surgeon$dispatch("331885428", new Object[]{str, str2});
        } else if (x.f(str2) && x.f(str)) {
            f14412c.put(str, str2);
        }
    }
}
