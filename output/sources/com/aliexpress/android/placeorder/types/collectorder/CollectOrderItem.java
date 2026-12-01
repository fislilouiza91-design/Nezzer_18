package com.aliexpress.android.placeorder.types.collectorder;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.a;
import com.taobao.ju.track.param.BaseParamBuilder;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CollectOrderItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String available;

    @Nullable
    public List<PriceView> priceViews;

    @Nullable
    public ProductBaseView productBaseView;
    public boolean selected;

    public static class PriceView implements Serializable {

        @Nullable
        public String currency;

        @Nullable
        public String discountText;

        @Nullable
        public String formattedAmount;

        @Nullable
        public String value;
    }

    public static class ProductBaseView implements Serializable {

        @Nullable
        public String itemId;

        @Nullable
        public String skuId;
    }

    @Nullable
    public String getUniqueKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542903239")) {
            return (String) iSurgeon.surgeon$dispatch("1542903239", new Object[]{this});
        }
        ProductBaseView productBaseView = this.productBaseView;
        if (productBaseView == null) {
            return null;
        }
        String str = productBaseView.itemId;
        if (str == null) {
            str = "";
        }
        String str2 = productBaseView.skuId;
        return a.a(str, BaseParamBuilder.DIVIDER, str2 != null ? str2 : "");
    }

    public boolean isAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1001334078") ? ((Boolean) iSurgeon.surgeon$dispatch("1001334078", new Object[]{this})).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(this.available);
    }
}
