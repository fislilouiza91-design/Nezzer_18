package com.aliexpress.android.placeorder.types.collectorder;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.a;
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
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        String str3 = productBaseView.skuId;
        if (str3 != null) {
            str2 = str3;
        }
        return a.a(str, "_", str2);
    }

    public boolean isAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1001334078") ? ((Boolean) iSurgeon.surgeon$dispatch("1001334078", new Object[]{this})).booleanValue() : "true".equals(this.available);
    }
}
