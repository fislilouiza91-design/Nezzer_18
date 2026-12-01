package com.alibaba.global.payment.ui.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum CustomComponentValidationErrorTypeEnum {
    SUCCESS(-1),
    FIRST_NAME_IS_INVALID(2131888880),
    LAST_NAME_IS_INVALID(2131888882),
    BIRTHDAY_IS_INVALID(2131888878),
    GENDER_IS_INVALID(2131888881),
    PHONE_NUMBER_IS_INVALID(2131888883),
    SOCIAL_SECURITY_NUMBER_IS_INVALID(2131888884),
    EMAIL_ADDRESS_IS_INVALID(2131888879),
    BILLING_ADDRESS_1_IS_INVALID(2131890311),
    BILLING_ADDRESS_2_IS_INVALID(2131890310),
    BILLING_PROVINCE_IS_INVALID(2131890309),
    BILLING_CITY_IS_INVALID(2131890300),
    BILLING_ZIP_CODE_IS_INVALID(2131890307);

    private int errorStrResId;

    CustomComponentValidationErrorTypeEnum(int i10) {
        this.errorStrResId = i10;
    }

    public int getErrorStrResId() {
        return this.errorStrResId;
    }
}
