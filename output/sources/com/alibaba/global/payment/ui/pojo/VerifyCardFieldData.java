package com.alibaba.global.payment.ui.pojo;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.taobao.android.abilitykit.ability.ModalAbility;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class VerifyCardFieldData implements Serializable {

    @JSONField(name = "cardBrand")
    public String cardBrand;

    @JSONField(name = "cardBrandIcon")
    public String cardBrandIcon;

    @JSONField(name = "cardNoHint")
    public String cardNoHint;

    @JSONField(name = "cardNoValidate")
    public ValidateData cardNoValidate;

    @JSONField(name = "clientId")
    public String clientId;

    @JSONField(name = ModalAbility.API_CONFIRM)
    public String confirm;

    @JSONField(name = "ConfirmButton")
    public ConfirmButton confirmButton;

    @JSONField(name = "content")
    public String content;

    @JSONField(name = "cpfHint")
    public String cpfHint;

    @JSONField(name = "cpfTxtInput")
    public TextInputFieldData cpfTxtInput;

    @JSONField(name = TextInputFieldData.CPF_VALID_METHOD)
    public ValidateData cpfValidate;

    @JSONField(name = "currentMonth")
    public String currentMonth;

    @JSONField(name = "currentYear")
    public String currentYear;

    @JSONField(name = "customerId")
    public String customerId;

    @JSONField(name = "cvvHint")
    public String cvvHint;

    @JSONField(name = "cvvValidate")
    public ValidateData cvvValidate;

    @JSONField(name = "errorMessage")
    public String errorMessage;

    @JSONField(name = "expiredDateHint")
    public String expiredDateHint;

    @JSONField(name = "expiredDateValidate")
    public ValidateData expiredDateValidate;

    @JSONField(name = "expiryMonth")
    public String expiryMonth;

    @JSONField(name = "expiryYear")
    public String expiryYear;

    @JSONField(name = "isAgh")
    public boolean isAgh;

    @JSONField(name = "limitYear")
    public String limitYear;

    @JSONField(name = "needVerifyCardNo")
    public boolean needVerifyCardNo;

    @JSONField(name = "needVerifyCpf")
    public boolean needVerifyCpf;

    @JSONField(name = "needVerifyCvv")
    public boolean needVerifyCvv;

    @JSONField(name = "needVerifyExpiredDate")
    public boolean needVerifyExpiredDate;

    @JSONField(name = "permToken")
    public String permToken;

    @JSONField(name = "rsaPublicKey")
    public String rsaPublicKey;

    @JSONField(name = "tempToken")
    public String tempToken;

    @JSONField(name = "title")
    public String title;

    @JSONField(name = "tokenServerUrl")
    public String tokenServerUrl;

    /* JADX INFO: renamed from: ut, reason: collision with root package name */
    @JSONField(name = "ut")
    public JSONObject f13449ut;

    public static class ConfirmButton implements Serializable {

        @JSONField(name = "safeIcon")
        public String safeIcon;

        @JSONField(name = "safeText")
        public String safeText;

        @JSONField(name = "style")
        public String style;

        @JSONField(name = "text")
        public String text;
    }

    public static class ValidateData implements Serializable {

        @JSONField(name = "value")
        public List<ValidateItem> value;
    }

    public static class ValidateItem implements Serializable {

        @JSONField(name = "msg")
        public String msg;

        @JSONField(name = "regex")
        public String regex;
    }
}
