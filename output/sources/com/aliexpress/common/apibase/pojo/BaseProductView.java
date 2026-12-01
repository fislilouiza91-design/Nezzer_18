package com.aliexpress.common.apibase.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class BaseProductView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String bigSalePriceStr;
    public Long bundleId;
    public Long coinNum;
    public String goodsPrepareTime;
    public boolean isWarrantyFor3C;
    public int maxLimit;
    public String multiUnitName;
    public String oddUnitName;
    public Amount originalAmount;
    public int productCount;
    public String productId;
    public String productName;
    public Amount sellingAmount;
    public long shopcartId;
    public String skuAttr;
    public List<SkuProperty> skuPropertys;
    public long skuStock;
    public String smallPicUrlPath;
    public String unitName;
    public List<ValueWarrantyInfoDTO> valueWarrantyInfoList;
    public String warrantyInfo;

    public long getMaxLimited() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1321000546")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1321000546", new Object[]{this})).longValue();
        }
        int i12 = this.maxLimit;
        return i12 <= 0 ? this.skuStock : Math.min(this.skuStock, i12);
    }
}
