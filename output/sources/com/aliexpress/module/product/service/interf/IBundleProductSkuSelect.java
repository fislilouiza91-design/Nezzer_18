package com.aliexpress.module.product.service.interf;

import com.aliexpress.module.product.service.pojo.BundleProductSelectedSkuInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IBundleProductSkuSelect {
    BundleProductSelectedSkuInfo getSelectedSkuInfo();

    boolean isSkuSelected();

    void setSelectedSkuInfo(BundleProductSelectedSkuInfo bundleProductSelectedSkuInfo);
}
