package com.aliexpress.android.placeorder.types.popup;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AePlatformCouponInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String NO_USE_COUPON = "nouse";
    public static final String USE_COUPON = "coupon";
    public List<MobileOrderCouponDTO> aeCouponList;
    public String couponType;
    public boolean isCouponCodeSelected = false;
    public MobileOrderCouponDTO selectedAeCouponInfo;
    public String sellerCountryCode;

    public boolean isCouponCodeSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "314470901") ? ((Boolean) iSurgeon.surgeon$dispatch("314470901", new Object[]{this})).booleanValue() : this.isCouponCodeSelected;
    }

    public boolean isUseCoupon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1837900898") ? ((Boolean) iSurgeon.surgeon$dispatch("1837900898", new Object[]{this})).booleanValue() : USE_COUPON.equals(this.couponType);
    }

    public void setNoUseCoupon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4648799")) {
            iSurgeon.surgeon$dispatch("4648799", new Object[]{this});
        } else {
            this.couponType = NO_USE_COUPON;
        }
    }

    public void setUseCoupon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487619710")) {
            iSurgeon.surgeon$dispatch("487619710", new Object[]{this});
        } else {
            this.couponType = USE_COUPON;
        }
    }
}
