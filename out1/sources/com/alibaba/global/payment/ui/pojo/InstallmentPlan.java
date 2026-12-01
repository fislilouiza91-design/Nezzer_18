package com.alibaba.global.payment.ui.pojo;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class InstallmentPlan implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String currency;
    public String customerInterestRate;
    public String description;
    public List<Detail> details;
    public String effectiveAnnualRate;
    public String icon;
    public String maxAmt;
    public String minAmt;
    public String planId;
    public List<Tag> tags;
    public int tenor;
    public String tenorAmt;
    public String tenorAmtWithCurrency;

    public static class Detail implements Serializable {

        @Nullable
        @JSONField(name = "title")
        public String title;
    }

    public static class Tag implements Serializable {

        @Nullable
        @JSONField(name = "bgColor")
        public String bgColor;

        @Nullable
        @JSONField(name = "text")
        public String text;

        @Nullable
        @JSONField(name = "textColor")
        public String textColor;
    }

    public String getPlanId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1677037418") ? (String) iSurgeon.surgeon$dispatch("-1677037418", new Object[]{this}) : this.planId;
    }
}
