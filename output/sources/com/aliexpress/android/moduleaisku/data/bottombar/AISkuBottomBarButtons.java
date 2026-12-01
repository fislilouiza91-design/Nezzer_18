package com.aliexpress.android.moduleaisku.data.bottombar;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.product.service.pojo.BottomBarBtnInfo;
import com.aliexpress.module.product.service.pojo.ProductUltronDetail;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AISkuBottomBarButtons extends BottomBarBtnInfo.BottomBarBtnConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String buttonType;

    @Nullable
    public Boolean enable;

    @Nullable
    public ExtraMap extraMap;

    @Nullable
    public String type;

    public static class ExtraMap implements Serializable {

        @Nullable
        public JSONObject assignCouponInfo;

        @Nullable
        public JSONObject bubbleTip;

        @Nullable
        public String displayPrice;

        @Nullable
        public JSONObject followStoreInfo;

        @Nullable
        public String iconSelectedAddress;

        @Nullable
        public BottomBarBtnInfo.BottomBarBtnConfig inverseColorMap;
        public JSONObject jointLadderPrice;
        public boolean jointPriceAndQuantity;
        public String jointPriceTextSeparator;
        public String jointSellPrice;
        public String jointText;
        public String jointUnitText;
        public String jointUnitTextLabel;
        public String leftBottomSource;
        public boolean needLogIn;

        @Nullable
        public JSONObject pdpCartParams;

        @Nullable
        public ProductUltronDetail.AppRemindMeInfo remindMeInfo;

        @Nullable
        public String shareCode;

        @Nullable
        public String shareIcon;
        public String slideText;
        public boolean wishState;
    }

    @Nullable
    public String getAutoCollectCouponsParams() {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641656561")) {
            return (String) iSurgeon.surgeon$dispatch("641656561", new Object[]{this});
        }
        ExtraMap extraMap = this.extraMap;
        if (extraMap == null || (jSONObject = extraMap.assignCouponInfo) == null) {
            return null;
        }
        return jSONObject.getString("bizExtension");
    }

    public boolean isNeedAutoCollectCoupons() {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715039135")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1715039135", new Object[]{this})).booleanValue();
        }
        ExtraMap extraMap = this.extraMap;
        return (extraMap == null || (jSONObject = extraMap.assignCouponInfo) == null || !jSONObject.getBooleanValue("needAssignCoupon")) ? false : true;
    }
}
