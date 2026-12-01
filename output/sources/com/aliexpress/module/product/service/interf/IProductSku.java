package com.aliexpress.module.product.service.interf;

import androidx.annotation.Nullable;
import com.aliexpress.module.product.service.pojo.SelectedSkuInfoBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IProductSku {
    @Nullable
    SelectedSkuInfoBean getSelectedSkuInfoBean();

    void setSelectedSkuInfoBean(SelectedSkuInfoBean selectedSkuInfoBean);
}
