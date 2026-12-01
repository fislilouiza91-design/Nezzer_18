package com.aliexpress.android.placeorder.types.productitem;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class GroupDetail implements Serializable {

    @Nullable
    @JSONField(name = "deleteCancel")
    public String deleteCancelText;

    @Nullable
    @JSONField(name = "deleteConfirm")
    public String deleteConfirmText;

    @Nullable
    @JSONField(name = "deleteText")
    public String deleteDialogContent;

    @Nullable
    @JSONField(name = "deleteTitle")
    public String deleteDialogTitle;

    @Nullable
    public String detailsTitle;

    @Nullable
    @JSONField(name = "groupingTag")
    public String groupTag;

    @Nullable
    public String guideText;

    @Nullable
    public String icon;

    @Nullable
    public LimitInfo limitInfo;

    @Nullable
    public String limitToast;

    @Nullable
    public ProgressRing progressRing;

    @Nullable
    public String subtitle;

    @Nullable
    public String title;
}
