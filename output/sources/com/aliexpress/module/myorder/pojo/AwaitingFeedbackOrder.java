package com.aliexpress.module.myorder.pojo;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AwaitingFeedbackOrder implements Serializable {
    public String btnText;
    public String buyerAccountId;
    public String childOrderId;
    public List<AwaitingFeedbackOSubOrder> childOrdersInParentOrder;
    public BenefitLine evaluationBenefitItem;
    public String parentOrderId;
    public String productName;
    public String productSmallPhotoUrl;
    public String sellerAccountId;

    public static class BenefitLine implements Serializable {
        public String actionType;
        public Map<String, BenefitLine> benefitLineMap;
        public String benifitBizType;
        public String displayTxt;
        public boolean hasEarned;

        @Nullable
        public String iconUrl;
        public int value;
    }
}
