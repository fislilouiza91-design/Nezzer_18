package sc0;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.component.marketing.MarketingPopupFragment;
import com.aliexpress.component.marketing.pojo.MarketingPreferentialInfo;
import com.aliexpress.component.marketing.pojo.MobileExchangeShoppingCoupon;
import com.aliexpress.component.marketing.pojo.MobileFixedDiscount;
import com.aliexpress.component.marketing.pojo.MobilePlatformCouponWrapInfo;
import com.aliexpress.component.marketing.pojo.MobileSellerCoupon;
import com.aliexpress.component.marketing.pojo.MobileSellerCouponWrapInfo;
import com.aliexpress.component.marketing.pojo.MobileSellerDiscountWrapInfo;
import com.aliexpress.component.marketing.pojo.MobileShoppingCouponWrapInfo;
import com.aliexpress.component.marketing.pojo.PlatformCoupon;
import com.aliexpress.component.marketing.pojo.PromoCode;
import com.aliexpress.component.marketing.pojo.PromoCodeWrapInfo;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends c<a> {

    public interface a extends c.a {
        void B0(List<pc0.a> list);
    }

    public static MobileFixedDiscount b(List list) {
        Boolean bool = Boolean.TRUE;
        MobileFixedDiscount mobileFixedDiscount = (MobileFixedDiscount) list.get(0);
        mobileFixedDiscount.collectLink = ((MobileFixedDiscount) list.get(0)).collectLink;
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MobileFixedDiscount mobileFixedDiscount2 = (MobileFixedDiscount) it.next();
            if (!bool.booleanValue()) {
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(mobileFixedDiscount2.discountCopy)) {
                sb.append(mobileFixedDiscount2.discountCopy);
            }
            bool = Boolean.FALSE;
        }
        mobileFixedDiscount.discountCopy = sb.toString();
        return mobileFixedDiscount;
    }

    public final void a(BusinessResult businessResult) {
        List<MobileSellerCoupon> list;
        List<PromoCode> list2;
        List<MobileFixedDiscount> list3;
        List<MobileFixedDiscount> list4;
        List<PlatformCoupon> list5;
        List<MobileExchangeShoppingCoupon> list6;
        MarketingPopupFragment marketingPopupFragment = this.a;
        marketingPopupFragment.a0();
        int i = businessResult.mResultCode;
        if (i != 0) {
            if (i == 1) {
                marketingPopupFragment.j1(2131887848);
                GdmBaseException gdmBaseException = (AkException) businessResult.getData();
                if (gdmBaseException != null) {
                    yg0.b.a("MARKETING_MODULE", "MarketingPopupFragment", gdmBaseException);
                }
                i.s((LinkedHashMap) null, businessResult);
                return;
            }
            return;
        }
        MarketingPreferentialInfo marketingPreferentialInfo = (MarketingPreferentialInfo) businessResult.getData();
        ArrayList arrayList = new ArrayList();
        MobileShoppingCouponWrapInfo mobileShoppingCouponWrapInfo = marketingPreferentialInfo.mobileShoppingCouponWrapInfo;
        if (mobileShoppingCouponWrapInfo != null && (list6 = mobileShoppingCouponWrapInfo.shoppingCouponList) != null && list6.size() > 0) {
            arrayList.add(new pc0.a(new pc0.a.b(mobileShoppingCouponWrapInfo.selectCouponTitle), 0));
            for (MobileExchangeShoppingCoupon mobileExchangeShoppingCoupon : mobileShoppingCouponWrapInfo.shoppingCouponList) {
                mobileExchangeShoppingCoupon.buyerShoppingCouponBanlanceCopy = mobileShoppingCouponWrapInfo.buyerShoppingCouponBanlanceCopy;
                mobileExchangeShoppingCoupon.sellerShoppingCouponActivityDetailCopy = mobileShoppingCouponWrapInfo.sellerShoppingCouponActivityDetailCopy;
                mobileExchangeShoppingCoupon.sellerShoppingCouponActivityDetailExtraCopy = mobileShoppingCouponWrapInfo.sellerShoppingCouponActivityDetailExtraCopy;
                arrayList.add(new pc0.a(mobileExchangeShoppingCoupon, 1));
            }
        }
        MobilePlatformCouponWrapInfo mobilePlatformCouponWrapInfo = marketingPreferentialInfo.mobilePlateCouponWrapInfo;
        if (mobilePlatformCouponWrapInfo != null && (list5 = mobilePlatformCouponWrapInfo.plateCouponList) != null && list5.size() > 0) {
            String string = com.aidc.immortal.a.a.getString(2131889836);
            if (mobilePlatformCouponWrapInfo.plateCouponList.size() > 0) {
                PlatformCoupon platformCoupon = mobilePlatformCouponWrapInfo.plateCouponList.get(0);
                if (!TextUtils.isEmpty(platformCoupon.title)) {
                    string = platformCoupon.title;
                }
            }
            arrayList.add(new pc0.a(new pc0.a.b(string), 0));
            Iterator<PlatformCoupon> it = mobilePlatformCouponWrapInfo.plateCouponList.iterator();
            while (it.hasNext()) {
                arrayList.add(new pc0.a(it.next(), 5));
            }
        }
        MobileSellerDiscountWrapInfo mobileSellerDiscountWrapInfo = marketingPreferentialInfo.mobileSellerDiscountWrapInfo;
        if (mobileSellerDiscountWrapInfo != null && (((list3 = mobileSellerDiscountWrapInfo.fixedDiscountList) != null && list3.size() > 0) || ((list4 = mobileSellerDiscountWrapInfo.fullPieceDiscountList) != null && list4.size() > 0))) {
            arrayList.add(new pc0.a(new pc0.a.b(mobileSellerDiscountWrapInfo.mcmsTitleDesc), 0));
            List<MobileFixedDiscount> list7 = mobileSellerDiscountWrapInfo.fullPieceDiscountList;
            if (list7 != null && list7.size() > 0) {
                arrayList.add(new pc0.a(b(mobileSellerDiscountWrapInfo.fullPieceDiscountList), 3));
            }
            List<MobileFixedDiscount> list8 = mobileSellerDiscountWrapInfo.fixedDiscountList;
            if (list8 != null && list8.size() > 0) {
                arrayList.add(new pc0.a(b(mobileSellerDiscountWrapInfo.fixedDiscountList), 3));
            }
            String str = mobileSellerDiscountWrapInfo.fixDiscountExplainCopy;
            if (str != null) {
                pc0.a.C0182a c0182a = new pc0.a.C0182a();
                c0182a.a = str;
                arrayList.add(new pc0.a(c0182a, 4));
            }
        }
        PromoCodeWrapInfo promoCodeWrapInfo = marketingPreferentialInfo.promoCodeWrapInfo;
        if (promoCodeWrapInfo != null && (list2 = promoCodeWrapInfo.codes) != null && !list2.isEmpty() && !TextUtils.isEmpty(promoCodeWrapInfo.codes.get(0).promoCode)) {
            arrayList.add(new pc0.a(new pc0.a.b(promoCodeWrapInfo.promoCodeTitle), 0));
            for (PromoCode promoCode : promoCodeWrapInfo.codes) {
                if (!TextUtils.isEmpty(promoCode.promoCode)) {
                    arrayList.add(new pc0.a(promoCode, 7));
                }
            }
        }
        MobileSellerCouponWrapInfo mobileSellerCouponWrapInfo = marketingPreferentialInfo.mobileSellerCouponWrapInfo;
        if (mobileSellerCouponWrapInfo != null && (list = mobileSellerCouponWrapInfo.sellerCouponList) != null && list.size() > 0) {
            arrayList.add(new pc0.a(new pc0.a.b(mobileSellerCouponWrapInfo.sellerCouponTitle), 0));
            for (MobileSellerCoupon mobileSellerCoupon : mobileSellerCouponWrapInfo.sellerCouponList) {
                mobileSellerCoupon.showTargetURL = mobileSellerCouponWrapInfo.showTargetURL;
                arrayList.add(new pc0.a(mobileSellerCoupon, 2));
            }
        }
        if (arrayList.size() <= 0) {
            marketingPopupFragment.b1();
        } else {
            marketingPopupFragment.B0(arrayList);
            marketingPopupFragment.x2();
        }
    }

    public final void onBusinessResultImpl(BusinessResult businessResult) {
        if (businessResult.id != 6201) {
            return;
        }
        try {
            a(businessResult);
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }
}
