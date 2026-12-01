package com.aliexpress.android.aeaicart.types.choicebar;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class PromotionCard implements Serializable {

    @Nullable
    @JSONField(name = "actionText")
    public String actionText;

    @Nullable
    @JSONField(name = "actionUrl")
    public String actionUrl;

    @Nullable
    @JSONField(name = "canInvokeMiniCart")
    public Boolean canInvokeMiniCart;

    @Nullable
    @JSONField(name = "displayNew")
    public Boolean isNewCombineOrder;

    @Nullable
    @JSONField(name = "progressInfo")
    public ProgressInfo progressInfo;

    @Nullable
    @JSONField(name = "promotionType")
    public String promotionType;

    @Nullable
    @JSONField(name = "sceneId")
    public String sceneId;

    @Nullable
    @JSONField(name = "sellerId")
    public String sellerId;

    @Nullable
    @JSONField(name = "showArrow")
    public Boolean showArrow;

    @Nullable
    @JSONField(name = "showProgressBar")
    public Boolean showProgressBar;

    @Nullable
    @JSONField(name = AEDetailRichTextBannerItem.TYPE_TEXT)
    public String text;

    @Nullable
    @JSONField(name = "toolCode")
    public String toolCode;
}
