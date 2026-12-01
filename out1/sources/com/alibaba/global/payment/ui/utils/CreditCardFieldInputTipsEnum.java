package com.alibaba.global.payment.ui.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum CreditCardFieldInputTipsEnum {
    CARD_NUMBER_INPUT_TIPS(2131890262),
    CARD_HOLDER_NAME_INPUT_TIPS(2131890261),
    CARD_EXPIRE_DATE_INPUT_TIPS(2131890260),
    CARD_CVV_INPUT_TIPS(2131890259);

    private int tipsStrResId;

    CreditCardFieldInputTipsEnum(int i10) {
        this.tipsStrResId = i10;
    }

    public int getTipsStrResId() {
        return this.tipsStrResId;
    }
}
