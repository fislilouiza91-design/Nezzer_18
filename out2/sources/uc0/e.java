package uc0;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.IGetCouponBuffett;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.android.placeorder.types.popup.AePlatformCouponInfo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkException;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.marketing.MarketingPopupFragment;
import com.aliexpress.component.marketing.pojo.MobilePlatformCouponCopy;
import com.aliexpress.component.marketing.pojo.PlatformCoupon;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import com.aliexpress.service.task.task.BusinessResult;
import java.text.MessageFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends b {
    public final sc0.a q;
    public PlatformCoupon r;
    public String s;
    public String t;

    public e(View view, MarketingPopupFragment marketingPopupFragment) {
        super(view, marketingPopupFragment);
        this.r = null;
        this.s = InitSecurityBridge.BLANK_STRING;
        this.t = InitSecurityBridge.BLANK_STRING;
        this.q = new sc0.a(this);
    }

    public static HashMap Y(@NonNull PlatformCoupon platformCoupon) {
        HashMap map = new HashMap();
        map.put("coupon_promotion_id", String.valueOf(platformCoupon.promotionId));
        map.put("coupon_type", "PLATFORM");
        map.put("spm-cnt", "a1z65.10821050.0.0");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uc0.b, uc0.a
    public final void S(pc0.a aVar) {
        super.S(aVar);
        PlatformCoupon platformCoupon = (PlatformCoupon) aVar.a;
        this.r = platformCoupon;
        TextView textView = this.h;
        textView.setVisibility(0);
        ViewGroup viewGroup = this.e;
        viewGroup.setTag(platformCoupon);
        this.f.setTag(platformCoupon);
        T(textView);
        if (platformCoupon == null) {
            MarketingPopupFragment marketingPopupFragment = this.a;
            marketingPopupFragment.K2("NewUserCouponExposure", null);
            marketingPopupFragment.K2("coupon_exposure", Y(platformCoupon));
            V(false);
            return;
        }
        V(true);
        viewGroup.setEnabled(true);
        textView.setText(this.b.getContext().getString(2131887104));
        textView.setEnabled(true);
        this.g.setVisibility(8);
        String str = platformCoupon.denominationString;
        TextView textView2 = this.i;
        if (str != null) {
            textView2.setText(str);
            textView2.setVisibility(0);
            textView2.setGravity(17);
        } else {
            textView2.setVisibility(8);
        }
        this.m.setVisibility(8);
        MobilePlatformCouponCopy mobilePlatformCouponCopy = platformCoupon.mobilePlateCouponCopy;
        TextView textView3 = this.j;
        if (mobilePlatformCouponCopy == null || TextUtils.isEmpty(mobilePlatformCouponCopy.plateCouponSubtitleCopy)) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(platformCoupon.mobilePlateCouponCopy.plateCouponSubtitleCopy);
            textView3.setVisibility(0);
        }
        RemoteImageView remoteImageView = this.o;
        if (remoteImageView != null && !TextUtils.isEmpty(platformCoupon.background)) {
            remoteImageView.load(platformCoupon.background);
        }
        String str2 = platformCoupon.startTimestamp;
        TextView textView4 = this.k;
        if (str2 == null || platformCoupon.endTimestamp == null) {
            Date date = platformCoupon.startDate;
            if (date == null || platformCoupon.endDate == null) {
                textView4.setVisibility(8);
            } else {
                textView4.setText(MessageFormat.format("{0} - {1}", com.aliexpress.service.utils.e.a(date), com.aliexpress.service.utils.e.a(platformCoupon.endDate)));
            }
        } else {
            textView4.setText(MessageFormat.format("{0} - {1}", pm0.b.a(((RecyclerView.ViewHolder) this).itemView.getContext().getApplicationContext(), Long.parseLong(platformCoupon.startTimestamp)), pm0.b.a(((RecyclerView.ViewHolder) this).itemView.getContext().getApplicationContext(), Long.parseLong(platformCoupon.endTimestamp))));
            textView4.setVisibility(0);
        }
        if (!TextUtils.isEmpty(platformCoupon.houyiTrack)) {
            this.s = platformCoupon.houyiTrack;
        }
        if (!TextUtils.isEmpty(platformCoupon.couponSource)) {
            this.t = platformCoupon.couponSource;
        }
        if (IGetCouponBuffett.AcquireCouponSource.SOURCE_BUFFET.equals(platformCoupon.couponSource)) {
            ke.i.f("Page_ALLCOUPONVIEW", "Event_Coupon_Exposure", X());
        }
    }

    public final HashMap X() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.s)) {
            map.put(TrackConst.HOUYI_TRACK, this.s);
        }
        map.put("pageName", "Page_ALLCOUPONVIEW");
        map.put("spm-cnt", "a1z65.allcouponview.coupon.0");
        return map;
    }

    @Override // uc0.b, com.aliexpress.component.marketing.presenter.MarketingReceiveCouponPresenter.a
    public final void handleResult(BusinessResult businessResult) {
        String str;
        String str2;
        if (businessResult == null || businessResult.mResultCode != 0) {
            str = null;
            if (businessResult != null && businessResult.mResultCode == 1) {
                GdmBaseException gdmBaseException = (AkException) businessResult.getData();
                if (gdmBaseException == null) {
                    str2 = null;
                } else if (gdmBaseException instanceof AeResultException) {
                    AeResultException aeResultException = (AeResultException) gdmBaseException;
                    String str3 = aeResultException.code;
                    if (str3 != null && str3.trim().equalsIgnoreCase("500")) {
                        m(aeResultException.getMessage());
                    }
                    str2 = aeResultException.code;
                } else {
                    ToastUtil.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 0, ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131887848));
                    str2 = null;
                }
                yg0.b.a("MARKETING_MODULE", "MarketingPopupFragment", gdmBaseException);
                ke.i.s((LinkedHashMap) null, businessResult);
                str = str2;
            }
        } else {
            PromotionBaseResult promotionBaseResult = (PromotionBaseResult) businessResult.getData();
            if (promotionBaseResult != null && promotionBaseResult.resultFlag) {
                this.e.setEnabled(false);
                V(false);
                this.h.setText(this.b.getContext().getString(2131887577));
                m(promotionBaseResult.resultMSG);
            } else if (promotionBaseResult != null && !promotionBaseResult.resultFlag && !TextUtils.isEmpty(promotionBaseResult.resultMSG)) {
                ToastUtil.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 1, promotionBaseResult.resultMSG);
            }
            str = "success";
        }
        PlatformCoupon platformCoupon = this.r;
        if (platformCoupon != null) {
            HashMap mapY = Y(platformCoupon);
            if (str == null) {
                mapY.put("error_code", "unknown_error");
            } else {
                mapY.put("error_code", str);
            }
            this.a.J2("coupon_get_result", mapY);
            if (IGetCouponBuffett.AcquireCouponSource.SOURCE_BUFFET.equals(this.t)) {
                if ("success".equals(str)) {
                    ke.i.u(TrackConst.EVENT_COUPON_GET_FAILED, X());
                } else {
                    ke.i.u(TrackConst.EVENT_COUPON_GET_SUCCESS, X());
                }
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @Override // uc0.b, android.view.View.OnClickListener
    public void onClick(View view) throws TypeCastException {
        if (view.getTag() instanceof PlatformCoupon) {
            PlatformCoupon platformCoupon = (PlatformCoupon) view.getTag();
            HashMap map = new HashMap();
            map.put(AePlatformCouponInfo.USE_COUPON, platformCoupon);
            if (platformCoupon == null || TextUtils.isEmpty(platformCoupon.couponSource) || !platformCoupon.couponSource.equals(IGetCouponBuffett.AcquireCouponSource.SOURCE_BUFFET)) {
                this.q.c(platformCoupon.promotionCode, platformCoupon.safeCode, map);
            } else {
                this.q.a(platformCoupon.buffettParam, map);
                ke.i.F("Page_ALLCOUPONVIEW", "Event_Coupon_Click", X());
            }
            MarketingPopupFragment marketingPopupFragment = this.a;
            marketingPopupFragment.J2("requireNewUserCoupon", null);
            marketingPopupFragment.J2("coupon_click", Y(platformCoupon));
        }
    }
}
