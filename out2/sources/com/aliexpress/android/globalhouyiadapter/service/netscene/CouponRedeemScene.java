package com.aliexpress.android.globalhouyiadapter.service.netscene;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.AsacHolder;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.globalhouyiadapter.service.pojo.CouponRedeemResult;
import com.aliexpress.common.io.net.akita.net.NetType;
import ec.g;
import va0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CouponRedeemScene extends a<CouponRedeemResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static String API_NAME = "mtop.aliexpress.ug.couponcode.redeem";
    private static String API_TAG = "CouponRedeemScene";
    private static String API_VERSION = "1.0";
    private String asac;

    public CouponRedeemScene() {
        super(API_TAG, API_NAME, API_VERSION, NetType.POST);
    }

    public boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1089923433")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1089923433", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023325176")) {
            return (g) iSurgeon.surgeon$dispatch("-1023325176", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.asac)) {
            return super/*com.alibaba.aliexpress.gundam.ocean.netscene.e*/.getExtraHeaders();
        }
        g.a aVar = new g.a();
        aVar.a(AsacHolder.ASAC, this.asac);
        return aVar.c();
    }

    public boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314585541")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1314585541", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676288073")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1676288073", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void setAsac(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549511542")) {
            iSurgeon.surgeon$dispatch("-1549511542", new Object[]{this, str});
        } else {
            this.asac = str;
            putRequest(AsacHolder.ASAC, str);
        }
    }

    public void setCouponCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595584331")) {
            iSurgeon.surgeon$dispatch("1595584331", new Object[]{this, str});
        } else {
            putRequest(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE, str);
        }
    }
}
