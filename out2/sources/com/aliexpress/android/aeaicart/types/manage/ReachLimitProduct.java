package com.aliexpress.android.aeaicart.types.manage;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ReachLimitProduct implements Serializable {

    @Nullable
    @JSONField(alternateNames = {"cartLineId", "cartId"})
    public String cartLineId;

    @JSONField(alternateNames = {"gmtCreate", "createTimeStamp"})
    public long gmtCreate;

    @JSONField(alternateNames = {"gmtModified", "modifiedTimeStamp"})
    public long gmtModified;

    @Nullable
    public String groupType;
    public boolean isSelected;

    @Nullable
    public String itemId;

    @Nullable
    public String skuId;

    @Nullable
    @JSONField(alternateNames = {"skuImgUrl", "skuImageUrl"})
    public String skuImgUrl;
    public int status;
}
