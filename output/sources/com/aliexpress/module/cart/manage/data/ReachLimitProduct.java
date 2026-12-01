package com.aliexpress.module.cart.manage.data;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ReachLimitProduct implements Serializable {

    @Nullable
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

    @JSONField(alternateNames = {"skuImgUrl", "skuImageUrl"})
    @Nullable
    public String skuImgUrl;
    public int status;
}
