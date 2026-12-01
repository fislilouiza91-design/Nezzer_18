package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class CreditCardValidationUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList<String> f13263a;

    public static class CardBrandItem implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String cardBrand;
        private ArrayList<String> currencyList;

        public CardBrandItem(String str) {
            this.cardBrand = str;
        }

        public String getCardBrand() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1072994037") ? (String) iSurgeon.surgeon$dispatch("-1072994037", new Object[]{this}) : this.cardBrand;
        }

        public ArrayList<String> getCurrencyList() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1506700983") ? (ArrayList) iSurgeon.surgeon$dispatch("-1506700983", new Object[]{this}) : this.currencyList;
        }

        public void setCardBrand(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-868281653")) {
                iSurgeon.surgeon$dispatch("-868281653", new Object[]{this, str});
            } else {
                this.cardBrand = str;
            }
        }

        public void setCurrencyList(ArrayList<String> arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1255722713")) {
                iSurgeon.surgeon$dispatch("-1255722713", new Object[]{this, arrayList});
            } else {
                this.currencyList = arrayList;
            }
        }
    }

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    static {
        Pattern.compile("^.{1,128}$");
        Pattern.compile("^.{1,128}$");
        new HashMap<CardTypeEnum, String>() { // from class: com.alibaba.global.payment.sdk.util.CreditCardValidationUtil.1
            {
                put(CardTypeEnum.VISA, "(?!(40117[8-9]|431274|438935|451416|457393|45763[1-2]))^4[0-9]{6}.*$");
                put(CardTypeEnum.MASTERCARD, "^(5[1-5]|222[1-9][0-9]{2}|22[3-8][0-9]{3}|229[0-1][0-9]{2}|2292[0-2][0-9]|22923[0-6]|2292[4-9][0-9]|229[3-9][0-9]{2}|2[3-6][0-9]{4}|27[0-1][0-9]{3}|2720[0-9]{2}).*$");
                put(CardTypeEnum.AMEX, "^3[47].*$");
                put(CardTypeEnum.MAESTRO, "^(50[0-9]{5}|5[6-9][0-9]{5}|6[0-9][0-9]{5}|218441|229237|229238|229239).*$");
                put(CardTypeEnum.JCB, "^(352[8-9][0-9]{2}|35[3-5][0-9]{3}|356[0-1][0-9]{2}|3562[0-8][0-9]|35629[0-8]|356[3-4][0-9]{2}|35650[0-3]|35650[5-9]|3565[1-9][0-9]|356[6-9][0-9]{2}|35[7-8][0-9]{3}).*$");
                put(CardTypeEnum.DINERS, "^(30[0-5][0-9]{3}|3095[0-9]{2}|36[0-9]{4}).*$");
                put(CardTypeEnum.DISCOVER, "^(60110[0-9]|6011[2-4][0-9]|601174|60117[7-9]|60118[6-9]|60119[0-9]|64[4-9][0-9]{3}|65[0-9]{4}).*$");
                put(CardTypeEnum.MIR, "^(220|905|676454|676531|676884|623446|671182|676347|677227|677319|677384|356299|356504).*$");
                put(CardTypeEnum.HIPERCARD, "^(384100|384140|384160|606282|637095|637568|637599|637609|637612).*$");
                put(CardTypeEnum.ELO, "^(40117[8-9]|431274|438935|451416|457393|45763[1-2]|504175|506699|5067[0-6][0-9]|50677[0-8]|509[0-9]{3}|627780|636297|63636[8-9]|65003[1-3]|65003[5-9]|65004[0-9]|65005[0-1]|65040[5-9]|6504[1-3][0-9]|65048[5-9]|65049[0-9]|6505[0-2][0-9]|65053[0-8]|65054[1-9]|6505[5-8][0-9]|65059[0-8]|65070[0-9]|65071[0-8]|65090[1-9]|65091[0-9]|650920|65165[2-9]|6516[6-7][0-9]|6550[0-1][0-9]|65502[1-9]|6550[3-4][0-9]|65505[0-8]).*$");
                put(CardTypeEnum.TROY, "^(97920[2-9]|9792[1-7][0-9]|979280).*$");
            }
        };
        new ArrayList<a>() { // from class: com.alibaba.global.payment.sdk.util.CreditCardValidationUtil.2
            {
                CardTypeEnum cardTypeEnum = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum2 = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum3 = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum4 = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum5 = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum6 = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum7 = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum8 = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum9 = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum10 = CardTypeEnum.INVALID;
                add(new a());
                CardTypeEnum cardTypeEnum11 = CardTypeEnum.INVALID;
                add(new a());
            }
        };
        ArrayList<String> arrayList = new ArrayList<>();
        f13263a = arrayList;
        androidx.core.app.q.e("00000000000", "11111111111", "22222222222", "33333333333", arrayList);
        androidx.core.app.q.e("44444444444", "55555555555", "66666666666", "77777777777", arrayList);
        arrayList.add("88888888888");
        arrayList.add("99999999999");
    }

    public static CardFieldValidationErrorTypeEnum a(String str) {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-363441534")) {
            return (CardFieldValidationErrorTypeEnum) iSurgeon.surgeon$dispatch("-363441534", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return CardFieldValidationErrorTypeEnum.CARD_CPF_NUMBER_IS_BLANK;
        }
        if (!TextUtils.isDigitsOnly(str)) {
            return CardFieldValidationErrorTypeEnum.CARD_CPF_NUMBER_IS_INVALID;
        }
        if (str.length() > 0 && str.length() != 11) {
            return CardFieldValidationErrorTypeEnum.CARD_CPF_NUMBER_LENGTH_IS_INVALID;
        }
        if (f13263a.contains(str)) {
            return CardFieldValidationErrorTypeEnum.CARD_CPF_NUMBER_IS_INVALID;
        }
        int[] iArr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int i13 = 0;
        for (int i14 = 0; i14 < 9; i14++) {
            i13 += Integer.parseInt(String.valueOf(str.charAt(i14))) * iArr[i14];
        }
        int i15 = (i13 % 11) % 10;
        for (int i16 = 1; i16 < 9; i16++) {
            i12 += Integer.parseInt(String.valueOf(str.charAt(i16))) * iArr[i16 - 1];
        }
        return (i15 == Integer.parseInt(String.valueOf(str.charAt(9))) && (((i15 * 9) + i12) % 11) % 10 == Integer.parseInt(String.valueOf(str.charAt(10)))) ? CardFieldValidationErrorTypeEnum.SUCCESS : CardFieldValidationErrorTypeEnum.CARD_CPF_NUMBER_IS_INVALID;
    }
}
