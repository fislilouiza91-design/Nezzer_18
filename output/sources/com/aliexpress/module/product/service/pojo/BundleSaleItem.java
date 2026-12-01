package com.aliexpress.module.product.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.product.service.interf.IBundleProductSkuSelect;
import com.aliexpress.module.product.service.interf.IBundleSkuSelect;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class BundleSaleItem implements Serializable, IBundleSkuSelect {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String adminMemberId;
    public String bundleId;
    public List<BundleProductItem> bundleItemList;
    public boolean enablePayment;
    public boolean success;
    public String totalBundlePrice;
    public String totalOrigPrice;
    public String totalPreviewPrice;
    public String totalSavePrice;

    public static class BundleExtendInfo implements Serializable, IBundleProductSkuSelect {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public BundleProductSelectedSkuInfo mExtendUserSelectedSkuInfo;

        @Override // com.aliexpress.module.product.service.interf.IBundleProductSkuSelect
        public BundleProductSelectedSkuInfo getSelectedSkuInfo() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "520577608") ? (BundleProductSelectedSkuInfo) iSurgeon.surgeon$dispatch("520577608", new Object[]{this}) : this.mExtendUserSelectedSkuInfo;
        }

        @Override // com.aliexpress.module.product.service.interf.IBundleProductSkuSelect
        public boolean isSkuSelected() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1347829679")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1347829679", new Object[]{this})).booleanValue();
            }
            return this.mExtendUserSelectedSkuInfo != null;
        }

        @Override // com.aliexpress.module.product.service.interf.IBundleProductSkuSelect
        public void setSelectedSkuInfo(BundleProductSelectedSkuInfo bundleProductSelectedSkuInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-337612674")) {
                iSurgeon.surgeon$dispatch("-337612674", new Object[]{this, bundleProductSelectedSkuInfo});
            } else {
                this.mExtendUserSelectedSkuInfo = bundleProductSelectedSkuInfo;
            }
        }
    }

    public static class BundleProductItem extends BundleExtendInfo implements Serializable {
        public String discountPrice;
        public String imageUrl;
        public String origPrice;
        public String productId;
        public String title;
    }

    @Override // com.aliexpress.module.product.service.interf.IBundleSkuSelect
    public boolean isBundleSkuSelected() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "958162521")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("958162521", new Object[]{this})).booleanValue();
        }
        List<BundleProductItem> list = this.bundleItemList;
        if (list == null || list.size() <= 0) {
            return false;
        }
        boolean zIsSkuSelected = list.get(0).isSkuSelected();
        for (int i12 = 1; i12 < list.size(); i12++) {
            zIsSkuSelected = zIsSkuSelected && list.get(i12).isSkuSelected();
            if (!zIsSkuSelected) {
                return zIsSkuSelected;
            }
        }
        return zIsSkuSelected;
    }
}
