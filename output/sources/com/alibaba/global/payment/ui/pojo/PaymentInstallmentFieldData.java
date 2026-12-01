package com.alibaba.global.payment.ui.pojo;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.message.platform.service.impl.action.messagesetting.MessageSettingAction;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PaymentInstallmentFieldData implements Serializable {

    @Nullable
    @JSONField(name = "commitKey")
    public String commitKey;
    public List<Installment> foldInstallments;

    @Nullable
    @JSONField(name = "installmentListTitle")
    public String installmentListTitle;

    @Nullable
    @JSONField(name = "installments")
    @Deprecated
    public List<Installment> installments;

    @Nullable
    @JSONField(name = "methodTitle")
    public String methodTitle;

    @Nullable
    @JSONField(name = "mode")
    public String mode;

    @Nullable
    @JSONField(name = "selectInstallment")
    public SelectInstallment selectInstallment;

    @Nullable
    @JSONField(name = "selectedId")
    public String selectedId;

    @Nullable
    public Boolean showChooseInstallmentPlanToast;

    @Nullable
    @JSONField(name = "simulationDescription")
    public String simulationDescription;
    public List<Installment> unfoldInstallments;

    public static class Installment implements Serializable {

        @Nullable
        @JSONField(name = "description")
        public String description;

        @Nullable
        @JSONField(name = "installmentAmountStr")
        public String installmentAmountStr;

        @Nullable
        public RightTip installmentSummary;

        @Nullable
        public List<RepayPlan> paymentSummaryItems;

        @Nullable
        @JSONField(name = "plan")
        public String plan;

        @Nullable
        @JSONField(name = "planExplain")
        public String planExplain;

        @Nullable
        @JSONField(name = "planId")
        public String planId;

        @Nullable
        @JSONField(name = MessageSettingAction.PROMOTION_SWITCH_TYPE)
        public Promotion promotion;

        /* JADX INFO: renamed from: ut, reason: collision with root package name */
        @Nullable
        public JSONObject f13448ut;
    }

    public static class Promotion implements Serializable {

        @Nullable
        @JSONField(name = "icon")
        public String icon;

        @Nullable
        @JSONField(name = "text")
        public String text;
    }

    public static class RepayPlan {

        @Nullable
        @JSONField(name = "amount")
        public String amount;

        @Nullable
        @JSONField(name = "date")
        public String date;

        @Nullable
        @JSONField(name = "atmosphere")
        public String interestFee;
    }

    public static class SelectInstallment {

        @Nullable
        @JSONField(name = "hint")
        public String hint;

        @Nullable
        @JSONField(name = "title")
        public String title;

        @Nullable
        @JSONField(name = "value")
        public String value;
    }
}
