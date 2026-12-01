package com.alibaba.global.payment.ui.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.global.payment.sdk.util.CardTypeEnum;
import com.alibaba.global.payment.ui.pojo.CardExpiryDateValidationData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class UltronCreditCardValidationUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f11341a = Pattern.compile("^.{1,128}$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<CardTypeEnum, String> f11342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList<a> f11343c;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CardTypeEnum f11344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f11345b;

        public a(CardTypeEnum cardTypeEnum, String str) {
            this.f11344a = cardTypeEnum;
            this.f11345b = str;
        }

        public final CardTypeEnum a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1977986296") ? (CardTypeEnum) iSurgeon.surgeon$dispatch("1977986296", new Object[]{this}) : this.f11344a;
        }

        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "757270799") ? (String) iSurgeon.surgeon$dispatch("757270799", new Object[]{this}) : this.f11345b;
        }
    }

    static {
        Pattern.compile("^.{1,128}$");
        f11342b = new HashMap<CardTypeEnum, String>() { // from class: com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil.1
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
        f11343c = new ArrayList<a>() { // from class: com.alibaba.global.payment.ui.utils.UltronCreditCardValidationUtil.2
            {
                add(new a(CardTypeEnum.MASTERCARD, "^(5[1-5]|222[1-9][0-9]{2}|22[3-8][0-9]{3}|229[0-1][0-9]{2}|2292[0-2][0-9]|22923[0-6]|2292[4-9][0-9]|229[3-9][0-9]{2}|2[3-6][0-9]{4}|27[0-1][0-9]{3}|2720[0-9]{2}).*$"));
                add(new a(CardTypeEnum.AMEX, "^3[47].*$"));
                add(new a(CardTypeEnum.JCB, "^(352[8-9][0-9]{2}|35[3-5][0-9]{3}|356[0-1][0-9]{2}|3562[0-8][0-9]|35629[0-8]|356[3-4][0-9]{2}|35650[0-3]|35650[5-9]|3565[1-9][0-9]|356[6-9][0-9]{2}|35[7-8][0-9]{3}).*$"));
                add(new a(CardTypeEnum.DINERS, "^(30[0-5][0-9]{3}|3095[0-9]{2}|36[0-9]{4}).*$"));
                add(new a(CardTypeEnum.DISCOVER, "^(60110[0-9]|6011[2-4][0-9]|601174|60117[7-9]|60118[6-9]|60119[0-9]|64[4-9][0-9]{3}|65[0-9]{4}).*$"));
                add(new a(CardTypeEnum.MIR, "^(220|905|676454|676531|676884|623446|671182|676347|677227|677319|677384|356299|356504).*$"));
                add(new a(CardTypeEnum.HIPERCARD, "^(384100|384140|384160|606282|637095|637568|637599|637609|637612).*$"));
                add(new a(CardTypeEnum.ELO, "^(40117[8-9]|431274|438935|451416|457393|45763[1-2]|504175|506699|5067[0-6][0-9]|50677[0-8]|509[0-9]{3}|627780|636297|63636[8-9]|65003[1-3]|65003[5-9]|65004[0-9]|65005[0-1]|65040[5-9]|6504[1-3][0-9]|65048[5-9]|65049[0-9]|6505[0-2][0-9]|65053[0-8]|65054[1-9]|6505[5-8][0-9]|65059[0-8]|65070[0-9]|65071[0-8]|65090[1-9]|65091[0-9]|650920|65165[2-9]|6516[6-7][0-9]|6550[0-1][0-9]|65502[1-9]|6550[3-4][0-9]|65505[0-8]).*$"));
                add(new a(CardTypeEnum.TROY, "^(97920[2-9]|9792[1-7][0-9]|979280).*$"));
                add(new a(CardTypeEnum.VISA, "(?!(40117[8-9]|431274|438935|451416|457393|45763[1-2]))^4[0-9]{6}.*$"));
                add(new a(CardTypeEnum.MAESTRO, "^(50[0-9]{5}|5[6-9][0-9]{5}|6[0-9][0-9]{5}|218441|229237|229238|229239).*$"));
            }
        };
    }

    @NonNull
    public static CardTypeEnum a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308837787")) {
            return (CardTypeEnum) iSurgeon.surgeon$dispatch("1308837787", new Object[]{str});
        }
        CardTypeEnum cardTypeEnum = CardTypeEnum.INVALID;
        if (f11342b != null && str != null) {
            String strReplace = str.replace(" ", CodeInputView.EMPTY_TEXT);
            for (a aVar : f11343c) {
                if (strReplace.matches(aVar.b())) {
                    return aVar.a();
                }
            }
        }
        return cardTypeEnum;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007a A[PHI: r3 r4
      0x007a: PHI (r3v11 int) = (r3v6 int), (r3v7 int), (r3v8 int) binds: [B:17:0x0047, B:30:0x0077, B:27:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x007a: PHI (r4v7 int) = (r4v2 int), (r4v3 int), (r4v4 int) binds: [B:17:0x0047, B:30:0x0077, B:27:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    public static UltronCardFieldValidationErrorTypeEnum b(String str, String str2, CardExpiryDateValidationData cardExpiryDateValidationData) {
        int i10;
        int i11;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-842722859")) {
            return (UltronCardFieldValidationErrorTypeEnum) iSurgeon.surgeon$dispatch("-842722859", new Object[]{str, str2, cardExpiryDateValidationData});
        }
        if (!TextUtils.isDigitsOnly(str) || str.length() != 2) {
            return UltronCardFieldValidationErrorTypeEnum.CARD_EXPIRY_MONTH_SCOPE_LENGTH_IS_INVALID;
        }
        if (!TextUtils.isDigitsOnly(str2) || str2.length() != 2) {
            return UltronCardFieldValidationErrorTypeEnum.CARD_EXPIRY_YEAR_LENGTH_IS_INVALID;
        }
        Calendar calendar = Calendar.getInstance();
        int i13 = calendar.get(2) + 1;
        int i14 = calendar.get(1);
        if (cardExpiryDateValidationData != null) {
            try {
                if (!TextUtils.isEmpty(cardExpiryDateValidationData.currentMonth)) {
                    i13 = Integer.parseInt(cardExpiryDateValidationData.currentMonth);
                }
                if (!TextUtils.isEmpty(cardExpiryDateValidationData.currentYear)) {
                    i14 = Integer.parseInt(cardExpiryDateValidationData.currentYear);
                }
                if (TextUtils.isEmpty(cardExpiryDateValidationData.limitYear)) {
                    i10 = -1;
                } else {
                    i10 = Integer.parseInt(cardExpiryDateValidationData.limitYear);
                }
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
            }
        } else {
            i10 = -1;
        }
        try {
            i11 = Integer.parseInt(str);
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(TextUtils.substring(i14 + CodeInputView.EMPTY_TEXT, 0, 2));
                sb2.append(str2);
                i12 = Integer.parseInt(sb2.toString());
            } catch (NumberFormatException e11) {
                e = e11;
                e.printStackTrace();
            }
        } catch (NumberFormatException e12) {
            e = e12;
            i11 = 0;
        }
        if (i11 < 1 || i11 > 12) {
            return UltronCardFieldValidationErrorTypeEnum.CARD_EXPIRY_MONTH_SCOPE_LENGTH_IS_INVALID;
        }
        if (i14 == i12) {
            if (i11 < i13) {
                return UltronCardFieldValidationErrorTypeEnum.CARD_EXPIRY_DATE_IS_INVALID;
            }
        } else if (i14 > i12) {
            return UltronCardFieldValidationErrorTypeEnum.CARD_EXPIRY_YEAR_NO_LESS_THAN_CURRENT_YEAR;
        }
        return (i10 == -1 || i12 <= i10) ? UltronCardFieldValidationErrorTypeEnum.SUCCESS : UltronCardFieldValidationErrorTypeEnum.CARD_EXPIRY_DATE_IS_EXCEED_LIMIT;
    }

    public static UltronCardFieldValidationErrorTypeEnum c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313192314")) {
            return (UltronCardFieldValidationErrorTypeEnum) iSurgeon.surgeon$dispatch("-313192314", new Object[]{str});
        }
        return !f11341a.matcher(str).matches() ? UltronCardFieldValidationErrorTypeEnum.CARD_HOLDER_FIRST_NAME_IS_INVALID : UltronCardFieldValidationErrorTypeEnum.SUCCESS;
    }

    public static UltronCardFieldValidationErrorTypeEnum d(String str) {
        int iIntValue;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806921900")) {
            return (UltronCardFieldValidationErrorTypeEnum) iSurgeon.surgeon$dispatch("1806921900", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return UltronCardFieldValidationErrorTypeEnum.CARD_NUMBER_IS_EMPTY;
        }
        String strReplace = str.replace(" ", CodeInputView.EMPTY_TEXT).replace("\u3000", CodeInputView.EMPTY_TEXT);
        if (!TextUtils.isDigitsOnly(strReplace)) {
            return UltronCardFieldValidationErrorTypeEnum.CARD_NUMBER_IS_INVALID;
        }
        if (strReplace.length() < 12 || strReplace.length() > 19) {
            return UltronCardFieldValidationErrorTypeEnum.CARD_NUMBER_LENGTH_IS_INVALID;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1715508011")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1715508011", new Object[]{strReplace})).booleanValue();
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "350243651")) {
                iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("350243651", new Object[]{strReplace})).intValue();
            } else {
                int iF = 0;
                boolean z10 = false;
                for (int length = strReplace.length() - 1; length >= 0; length--) {
                    iF += f(Integer.parseInt(String.valueOf(strReplace.charAt(length))) * (z10 ? 2 : 1));
                    z10 = !z10;
                }
                int i10 = iF % 10;
                iIntValue = i10 > 0 ? 10 - i10 : 0;
            }
            if (iIntValue == 0) {
                zBooleanValue = true;
            }
        }
        return zBooleanValue ? UltronCardFieldValidationErrorTypeEnum.SUCCESS : UltronCardFieldValidationErrorTypeEnum.CARD_NUMBER_IS_INVALID;
    }

    public static UltronCardFieldValidationErrorTypeEnum e(CardTypeEnum cardTypeEnum, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-645617312")) {
            return (UltronCardFieldValidationErrorTypeEnum) iSurgeon.surgeon$dispatch("-645617312", new Object[]{str, cardTypeEnum});
        }
        int securityCodeLen = cardTypeEnum.getSecurityCodeLen();
        if (CardTypeEnum.MAESTRO.equals(cardTypeEnum) && (TextUtils.isEmpty(str) || TextUtils.isDigitsOnly(str))) {
            return UltronCardFieldValidationErrorTypeEnum.SUCCESS;
        }
        if (TextUtils.isEmpty(str) || !TextUtils.isDigitsOnly(str)) {
            return UltronCardFieldValidationErrorTypeEnum.CARD_SECURITY_CODE_IS_INVALID;
        }
        if (securityCodeLen != 3 || str.length() == securityCodeLen) {
            return (securityCodeLen != 4 || str.length() == securityCodeLen) ? UltronCardFieldValidationErrorTypeEnum.SUCCESS : UltronCardFieldValidationErrorTypeEnum.CARD_SECURITY_CODE_LEN_4_IS_INVALID;
        }
        return UltronCardFieldValidationErrorTypeEnum.CARD_SECURITY_CODE_LEN_3_IS_INVALID;
    }

    public static int f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "435159628")) {
            return ((Integer) iSurgeon.surgeon$dispatch("435159628", new Object[]{Integer.valueOf(i10)})).intValue();
        }
        return i10 < 10 ? i10 : (i10 % 10) + f(i10 / 10);
    }
}
