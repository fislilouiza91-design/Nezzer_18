package com.alibaba.global.payment.ui.widgets;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BonusChannel implements Serializable {

    @Nullable
    public StringMoneyVO amount;

    @Nullable
    public String amountRangeIllegalMaxAmountMsg;

    @Nullable
    public String amountRangeIllegalMinAmountMsg;
    public String editButton;
    public String helpIconImage;
    public String helpIconUrl;

    @Nullable
    public MoneyVO maxAmount;

    @Nullable
    public MoneyVO minAmount;

    @Nullable
    public List<RegexItemData> moneyFormatValidate;
    public String toastErrorMsg;
    public String useBonusDialogButton;
    public String useBonusDialogTip;
    public String id = null;

    @JSONField(name = "isSelected")
    public boolean isSelected = false;
    public boolean locationBtm = false;
    public boolean foldRelatedHide = false;
    public String title = null;
    public String subTitle = null;
    public String description = null;
    public boolean disable = false;

    public static class MoneyVO implements Serializable {

        @Nullable
        public Double amount;

        @Nullable
        public String currency;

        @Nullable
        public String currencySymbol;
    }

    public static class StringMoneyVO implements Serializable {

        @Nullable
        public String amount;

        @Nullable
        public String currency;

        @Nullable
        public String currencySymbol;
    }
}
