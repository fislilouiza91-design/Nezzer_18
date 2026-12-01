package com.alibaba.global.payment.cards;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DTOBindCard implements Serializable {

    @Nullable
    public String actionCode;

    @Nullable
    public ErrorTip cardTextView;

    @Nullable
    public String cardToken;

    @Nullable
    public String counter;

    @Nullable
    public DialogDTO dialog;

    @Nullable
    public Long queryTime;

    @Nullable
    public String serverAttribute;

    @Nullable
    public Toast toast;

    @Nullable
    public String transactionId;

    public static class DialogDTO implements Serializable {

        @Nullable
        public String buttonText;

        @Nullable
        public String content;

        @Nullable
        public String title;
    }

    public static class ErrorTip implements Serializable {

        @Nullable
        public String cardNumberErrorTip;

        @Nullable
        public String cvvErrorTip;

        @Nullable
        public String expiredErrorTip;

        @Nullable
        public String nameErrorTip;
    }

    public static class Toast implements Serializable {

        @Nullable
        public String text;
    }
}
