package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum CardTypeEnum {
    INVALID("INVALID", CodeInputView.EMPTY_TEXT, 0, 19, 4, 3, false),
    VISA("VISA", "(?!(40117[8-9]|431274|438935|451416|457393|45763[1-2]))^4[0-9]{6}.*$", 13, 19, 4, 3, true),
    MASTERCARD("MASTERCARD", "^(5[1-5]|222[1-9][0-9]{2}|22[3-8][0-9]{3}|229[0-1][0-9]{2}|2292[0-2][0-9]|22923[0-6]|2292[4-9][0-9]|229[3-9][0-9]{2}|2[3-6][0-9]{4}|27[0-1][0-9]{3}|2720[0-9]{2}).*$", 16, 16, 3, 3, true),
    MAESTRO("MAESTRO", "^(50[0-9]{5}|5[6-9][0-9]{5}|6[0-9][0-9]{5}|218441|229237|229238|229239).*$", 12, 19, 4, 3, true),
    AMEX("AMEX", "^3[47].*$", 15, 15, 2, 4, true),
    JCB("JCB", "^(352[8-9][0-9]{2}|35[3-5][0-9]{3}|356[0-1][0-9]{2}|3562[0-8][0-9]|35629[0-8]|356[3-4][0-9]{2}|35650[0-3]|35650[5-9]|3565[1-9][0-9]|356[6-9][0-9]{2}|35[7-8][0-9]{3}).*$", 16, 19, 4, 3, true),
    DINERS("DINERS", "^(30[0-5][0-9]{3}|3095[0-9]{2}|36[0-9]{4}).*$", 14, 14, 2, 3, true),
    DISCOVER("DISCOVER", "^(60110[0-9]|6011[2-4][0-9]|601174|60117[7-9]|60118[6-9]|60119[0-9]|64[4-9][0-9]{3}|65[0-9]{4}).*$", 16, 16, 3, 3, true),
    MIR("MIR", "^(220|905|676454|676531|676884|623446|671182|676347|677227|677319|677384|356299|356504).*$", 16, 19, 4, 3, true),
    HIPERCARD("HIPERCARD", "^(384100|384140|384160|606282|637095|637568|637599|637609|637612).*$", 16, 16, 3, 3, true),
    ELO("ELO", "^(40117[8-9]|431274|438935|451416|457393|45763[1-2]|504175|506699|5067[0-6][0-9]|50677[0-8]|509[0-9]{3}|627780|636297|63636[8-9]|65003[1-3]|65003[5-9]|65004[0-9]|65005[0-1]|65040[5-9]|6504[1-3][0-9]|65048[5-9]|65049[0-9]|6505[0-2][0-9]|65053[0-8]|65054[1-9]|6505[5-8][0-9]|65059[0-8]|65070[0-9]|65071[0-8]|65090[1-9]|65091[0-9]|650920|65165[2-9]|6516[6-7][0-9]|6550[0-1][0-9]|65502[1-9]|6550[3-4][0-9]|65505[0-8]).*$", 16, 16, 3, 3, true),
    TROY("TROY", "^(97920[2-9]|9792[1-7][0-9]|979280).*$", 16, 16, 4, 3, true);

    private int maxCardNumLen;
    private int maxDivSpaceLen;
    private int minCardNumLen;
    private boolean needCheckMode10;
    private int securityCodeLen;
    private String startRegExpress;
    private String value;

    CardTypeEnum(String str, String str2, int i10, int i11, int i12, int i13, boolean z10) {
        this.value = str;
        this.startRegExpress = str2;
        this.minCardNumLen = i10;
        this.maxCardNumLen = i11;
        this.maxDivSpaceLen = i12;
        this.securityCodeLen = i13;
        this.needCheckMode10 = z10;
    }

    @NonNull
    public static CardTypeEnum parseFromCardBrand(String str) {
        if (TextUtils.isEmpty(str)) {
            return INVALID;
        }
        String upperCase = str.toUpperCase();
        CardTypeEnum cardTypeEnum = VISA;
        if (TextUtils.equals(upperCase, cardTypeEnum.value.toUpperCase())) {
            return cardTypeEnum;
        }
        CardTypeEnum cardTypeEnum2 = MASTERCARD;
        if (TextUtils.equals(upperCase, cardTypeEnum2.value.toUpperCase())) {
            return cardTypeEnum2;
        }
        CardTypeEnum cardTypeEnum3 = MAESTRO;
        if (TextUtils.equals(upperCase, cardTypeEnum3.value.toUpperCase())) {
            return cardTypeEnum3;
        }
        CardTypeEnum cardTypeEnum4 = AMEX;
        if (TextUtils.equals(upperCase, cardTypeEnum4.value.toUpperCase())) {
            return cardTypeEnum4;
        }
        CardTypeEnum cardTypeEnum5 = JCB;
        if (TextUtils.equals(upperCase, cardTypeEnum5.value.toUpperCase())) {
            return cardTypeEnum5;
        }
        CardTypeEnum cardTypeEnum6 = DINERS;
        if (TextUtils.equals(upperCase, cardTypeEnum6.value.toUpperCase())) {
            return cardTypeEnum6;
        }
        CardTypeEnum cardTypeEnum7 = DISCOVER;
        if (TextUtils.equals(upperCase, cardTypeEnum7.value.toUpperCase())) {
            return cardTypeEnum7;
        }
        CardTypeEnum cardTypeEnum8 = MIR;
        if (TextUtils.equals(upperCase, cardTypeEnum8.value.toUpperCase())) {
            return cardTypeEnum8;
        }
        CardTypeEnum cardTypeEnum9 = HIPERCARD;
        if (TextUtils.equals(upperCase, cardTypeEnum9.value.toUpperCase())) {
            return cardTypeEnum9;
        }
        CardTypeEnum cardTypeEnum10 = ELO;
        if (TextUtils.equals(upperCase, cardTypeEnum10.value.toUpperCase())) {
            return cardTypeEnum10;
        }
        CardTypeEnum cardTypeEnum11 = TROY;
        return TextUtils.equals(upperCase, cardTypeEnum11.value.toUpperCase()) ? cardTypeEnum11 : INVALID;
    }

    public int getMaxCardNumLen() {
        return this.maxCardNumLen;
    }

    public int getMaxDivSpaceLen() {
        return this.maxDivSpaceLen;
    }

    public int getMinCardNumLen() {
        return this.minCardNumLen;
    }

    public boolean getNeedCheckMode10() {
        return this.needCheckMode10;
    }

    public int getSecurityCodeLen() {
        return this.securityCodeLen;
    }

    public String getStartRegExpress() {
        return this.startRegExpress;
    }

    public String getValue() {
        return this.value;
    }
}
