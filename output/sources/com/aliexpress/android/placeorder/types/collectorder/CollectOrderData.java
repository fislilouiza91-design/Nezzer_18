package com.aliexpress.android.placeorder.types.collectorder;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class CollectOrderData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String addButtonIcon;

    @Nullable
    public String addButtonText;

    @Nullable
    public String allItemDisable;

    @Nullable
    public String backgroundImage;

    @Nullable
    public String componentTitle;

    @Nullable
    public DXTemplate dxTemplate;
    public boolean flush;

    @Nullable
    public JSONArray fusionItems;

    @Nullable
    public JSONObject itemUpdateInfo;

    @Nullable
    public JSONObject param;

    @Nullable
    @JSONField(alternateNames = {"itemFusion"}, name = "productFusion")
    public ProductFusion productFusion;

    @Nullable
    public JSONObject recommendGlobalData;

    @Nullable
    public String subTitle;

    @Nullable
    public String title;

    @Nullable
    public JSONObject trace;
    public int showMinLimit = 3;
    public int showMaxLimit = 12;

    public static class DXTemplate implements Serializable {

        @Nullable
        public String name;

        @Nullable
        public String type;

        @Nullable
        public String url;
        public long version;
    }

    public static class ItemUpdateInfo implements Serializable {

        @Nullable
        public String available;
        public boolean selected;
    }

    public static class ProductFusion implements Serializable {

        @Nullable
        public String componentTitle;

        @Nullable
        public DXTemplate dxTemplate;

        @Nullable
        public JSONArray fusionItems;

        @Nullable
        public JSONObject itemUpdateInfo;

        @Nullable
        public JSONObject recommendGlobalData;

        @Nullable
        public JSONObject trace;
    }

    public static class Trace implements Serializable {

        @Nullable
        public JSONObject utParams;
    }

    public int getDisplayItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890022061")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1890022061", new Object[]{this})).intValue();
        }
        JSONArray fusionItemsArray = getFusionItemsArray();
        if (fusionItemsArray == null) {
            return 0;
        }
        return Math.min(fusionItemsArray.size(), this.showMaxLimit);
    }

    @Nullable
    public String getDisplayTitle() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767460772")) {
            return (String) iSurgeon.surgeon$dispatch("-767460772", new Object[]{this});
        }
        ProductFusion productFusion = getProductFusion();
        if (productFusion != null && (str = productFusion.componentTitle) != null && !str.isEmpty()) {
            return productFusion.componentTitle;
        }
        String str2 = this.componentTitle;
        return (str2 == null || str2.isEmpty()) ? this.title : this.componentTitle;
    }

    @Nullable
    public JSONArray getFusionItemsArray() {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568453793")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("568453793", new Object[]{this});
        }
        ProductFusion productFusion = getProductFusion();
        return (productFusion == null || (jSONArray = productFusion.fusionItems) == null) ? this.fusionItems : jSONArray;
    }

    @Nullable
    public ProductFusion getProductFusion() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805648971")) {
            return (ProductFusion) iSurgeon.surgeon$dispatch("-805648971", new Object[]{this});
        }
        ProductFusion productFusion = this.productFusion;
        if (productFusion != null) {
            return productFusion;
        }
        ProductFusion productFusion2 = new ProductFusion();
        this.productFusion = productFusion2;
        productFusion2.dxTemplate = this.dxTemplate;
        productFusion2.recommendGlobalData = this.recommendGlobalData;
        productFusion2.componentTitle = this.componentTitle;
        productFusion2.trace = this.trace;
        productFusion2.fusionItems = this.fusionItems;
        productFusion2.itemUpdateInfo = this.itemUpdateInfo;
        return productFusion2;
    }

    public boolean isAllItemDisabled() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1938461042") ? ((Boolean) iSurgeon.surgeon$dispatch("-1938461042", new Object[]{this})).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(this.allItemDisable);
    }

    public boolean shouldShow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015609166")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2015609166", new Object[]{this})).booleanValue();
        }
        JSONArray fusionItemsArray = getFusionItemsArray();
        return fusionItemsArray != null && fusionItemsArray.size() >= this.showMinLimit;
    }
}
