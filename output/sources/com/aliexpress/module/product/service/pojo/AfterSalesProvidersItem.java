package com.aliexpress.module.product.service.pojo;

import androidx.annotation.Nullable;
import com.aliexpress.framework.pojo.WarrantyInfo;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AfterSalesProvidersItem implements Serializable {
    public static final int TYPE_DONOT_NEED = 17;
    public static final int TYPE_PROVIDER = 16;
    public String itemCondition;
    public int position;
    public int providerType;

    @Nullable
    public WarrantyInfo.MobileWarrantyServiceDTO warrantyServiceDTO;
}
