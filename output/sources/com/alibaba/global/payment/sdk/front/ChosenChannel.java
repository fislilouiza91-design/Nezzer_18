package com.alibaba.global.payment.sdk.front;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.sdk.pojo.HelpMessage;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.pojo.RightTip;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ChosenChannel implements Serializable {
    private static final long serialVersionUID = -6766153604811683399L;
    public boolean bindPaymentMethod;
    public String bindPaymentMethodDesc;
    public List<String> btmIconList;
    public boolean checkoutThenPay;
    public String description;

    @Nullable
    public RadioItem.EditActionInfo editActionInfo;
    public ExtAttributes extAttributes;
    public String headTitle;
    public String helpIconImage;
    public RightTip helpIconTip;
    public String helpIconUrl;
    public HelpMessage helpMessage;
    public String icon;
    public List<Information> informations;
    public boolean isInvisible;
    public String payButtonCustomizedImg;
    public boolean payUI2023;
    public String position;
    public String selectedMethod;
    public String selectedSubItemId;
    public List<RadioItem> subRadioItemList;
    public String title;

    /* JADX INFO: renamed from: ut, reason: collision with root package name */
    public JSONObject f13206ut;

    public static class DetailData implements Serializable {
        private static final long serialVersionUID = 6195871471030419837L;
        public RightTip installmentSummary;
    }

    public static class ExtAttributes implements Serializable {
        private static final long serialVersionUID = -3028451803737116767L;
    }

    public static class Information implements Serializable {
        public static final String LOAN_DETAILS_URL = "https://m.aliexpress.com/app/loan-details";
        public static final String POSITION_ABOVE_SUB_OPTION = "aboveSubOption";
        public static final String POSITION_BELOW_SUB_OPTION = "belowSubOption";
        private static final long serialVersionUID = 279902211259346483L;
        public String buttonText;
        public String buttonUrl;
        public DetailData detailData;
        public RightTip helpIconTip;
        public String icon;
        public String message;
        public String position;
        public String textColor;
        public String type;
    }
}
