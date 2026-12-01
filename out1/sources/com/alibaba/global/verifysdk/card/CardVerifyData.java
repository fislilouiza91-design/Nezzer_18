package com.alibaba.global.verifysdk.card;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.payment.ui.pojo.ExchangeTokenInfoV2;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR \u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR \u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR \u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR \u0010'\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010-\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR \u00100\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\u0013\u00103\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0006R \u00105\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0006\"\u0004\b7\u0010\bR\u001c\u00108\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0006\"\u0004\b:\u0010\bR \u0010;\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0006\"\u0004\b=\u0010\bR \u0010>\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0006\"\u0004\b@\u0010\bR \u0010A\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0006\"\u0004\bC\u0010\bR\u001c\u0010D\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0006\"\u0004\bF\u0010\bR\u001a\u0010G\u001a\u00020HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001c\u0010M\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0006\"\u0004\bO\u0010\bR \u0010P\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0006\"\u0004\bR\u0010\bR\u001c\u0010S\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0006\"\u0004\bU\u0010\bR\u001c\u0010V\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u0006\"\u0004\bX\u0010\bR\u001e\u0010Y\u001a\u00020Z8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001e\u0010_\u001a\u00020Z8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\\\"\u0004\ba\u0010^R\u001e\u0010b\u001a\u00020Z8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\\\"\u0004\bd\u0010^R\u001e\u0010e\u001a\u00020Z8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\\\"\u0004\bg\u0010^R \u0010h\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0006\"\u0004\bj\u0010\bR\u001c\u0010k\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0006\"\u0004\bm\u0010\bR \u0010n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0006\"\u0004\bp\u0010\bR \u0010q\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u0006\"\u0004\bs\u0010\b¨\u0006t"}, d2 = {"Lcom/alibaba/global/verifysdk/card/CardVerifyData;", "Ljava/io/Serializable;", "()V", "btmHint", CodeInputView.EMPTY_TEXT, "getBtmHint", "()Ljava/lang/String;", "setBtmHint", "(Ljava/lang/String;)V", "btmHintIcon", "getBtmHintIcon", "setBtmHintIcon", "cardBrand", "getCardBrand", "setCardBrand", "cardBrandIcon", "getCardBrandIcon", "setCardBrandIcon", "cardNoHint", "getCardNoHint", "setCardNoHint", ExchangeTokenInfoV2.REQUIRED_KEY_CLIENT_ID, "getClientId", "setClientId", "confirm", "getConfirm", "setConfirm", "confirmBtnTxt", "getConfirmBtnTxt", "setConfirmBtnTxt", "content", "getContent", "setContent", "countryCode", "getCountryCode", "setCountryCode", "cpfHint", "getCpfHint", "setCpfHint", "cpfTxtInput", "Lcom/alibaba/global/payment/sdk/pojo/TextInputFieldData;", "getCpfTxtInput", "()Lcom/alibaba/global/payment/sdk/pojo/TextInputFieldData;", "setCpfTxtInput", "(Lcom/alibaba/global/payment/sdk/pojo/TextInputFieldData;)V", "currentMonth", "getCurrentMonth", "setCurrentMonth", "currentYear", "getCurrentYear", "setCurrentYear", "customerId", "getCustomerId", "cvvHint", "getCvvHint", "setCvvHint", AHESnapshotModel.KEY_ERROR_MSG, "getErrorMsg", "setErrorMsg", "expiredDateHint", "getExpiredDateHint", "setExpiredDateHint", "expiryMonth", "getExpiryMonth", "setExpiryMonth", "expiryYear", "getExpiryYear", "setExpiryYear", "extendInfo", "getExtendInfo", "setExtendInfo", "inputLength", CodeInputView.EMPTY_TEXT, "getInputLength", "()I", "setInputLength", "(I)V", "items", "getItems", "setItems", "limitYear", "getLimitYear", "setLimitYear", "mainHint", "getMainHint", "setMainHint", "mainTitle", "getMainTitle", "setMainTitle", "needVerifyCardNo", CodeInputView.EMPTY_TEXT, "getNeedVerifyCardNo", "()Z", "setNeedVerifyCardNo", "(Z)V", "needVerifyCpf", "getNeedVerifyCpf", "setNeedVerifyCpf", "needVerifyCvv", "getNeedVerifyCvv", "setNeedVerifyCvv", "needVerifyExpiredDate", "getNeedVerifyExpiredDate", "setNeedVerifyExpiredDate", "permToken", "getPermToken", "setPermToken", "publicKey", "getPublicKey", "setPublicKey", "tempToken", "getTempToken", "setTempToken", "tokenServerUrl", "getTokenServerUrl", "setTokenServerUrl", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardVerifyData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String btmHint;

    @Nullable
    private String btmHintIcon;

    @JSONField(name = "cardBrand")
    @Nullable
    private String cardBrand;

    @JSONField(name = "cardBrandIcon")
    @Nullable
    private String cardBrandIcon;

    @JSONField(name = "cardNoHint")
    @Nullable
    private String cardNoHint;

    @JSONField(name = ExchangeTokenInfoV2.REQUIRED_KEY_CLIENT_ID)
    @Nullable
    private String clientId;

    @JSONField(name = "confirm")
    @Nullable
    private String confirm;

    @Nullable
    private String confirmBtnTxt;

    @JSONField(name = "content")
    @Nullable
    private String content;

    @Nullable
    private String countryCode;

    @JSONField(name = "cpfHint")
    @Nullable
    private String cpfHint;

    @JSONField(name = "cpfTxtInput")
    @Nullable
    private TextInputFieldData cpfTxtInput;

    @JSONField(name = "currentMonth")
    @Nullable
    private String currentMonth;

    @JSONField(name = "currentYear")
    @Nullable
    private String currentYear;

    @Nullable
    private final String customerId;

    @JSONField(name = "cvvHint")
    @Nullable
    private String cvvHint;

    @Nullable
    private String errorMsg;

    @JSONField(name = "expiredDateHint")
    @Nullable
    private String expiredDateHint;

    @JSONField(name = "expiryMonth")
    @Nullable
    private String expiryMonth;

    @JSONField(name = "expiryYear")
    @Nullable
    private String expiryYear;

    @Nullable
    private String extendInfo;
    private int inputLength = 6;

    @Nullable
    private String items;

    @JSONField(name = "limitYear")
    @Nullable
    private String limitYear;

    @Nullable
    private String mainHint;

    @Nullable
    private String mainTitle;

    @JSONField(name = "needVerifyCardNo")
    private boolean needVerifyCardNo;

    @JSONField(name = "needVerifyCpf")
    private boolean needVerifyCpf;

    @JSONField(name = "needVerifyCvv")
    private boolean needVerifyCvv;

    @JSONField(name = "needVerifyExpiredDate")
    private boolean needVerifyExpiredDate;

    @JSONField(name = "permToken")
    @Nullable
    private String permToken;

    @Nullable
    private String publicKey;

    @JSONField(name = "tempToken")
    @Nullable
    private String tempToken;

    @JSONField(name = "tokenServerUrl")
    @Nullable
    private String tokenServerUrl;

    @Nullable
    public final String getBtmHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1125319680") ? (String) iSurgeon.surgeon$dispatch("-1125319680", new Object[]{this}) : this.btmHint;
    }

    @Nullable
    public final String getBtmHintIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "371737497") ? (String) iSurgeon.surgeon$dispatch("371737497", new Object[]{this}) : this.btmHintIcon;
    }

    @Nullable
    public final String getCardBrand() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1921761899") ? (String) iSurgeon.surgeon$dispatch("-1921761899", new Object[]{this}) : this.cardBrand;
    }

    @Nullable
    public final String getCardBrandIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-413486418") ? (String) iSurgeon.surgeon$dispatch("-413486418", new Object[]{this}) : this.cardBrandIcon;
    }

    @Nullable
    public final String getCardNoHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2624432") ? (String) iSurgeon.surgeon$dispatch("-2624432", new Object[]{this}) : this.cardNoHint;
    }

    @Nullable
    public final String getClientId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1665485758") ? (String) iSurgeon.surgeon$dispatch("1665485758", new Object[]{this}) : this.clientId;
    }

    @Nullable
    public final String getConfirm() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1152996290") ? (String) iSurgeon.surgeon$dispatch("-1152996290", new Object[]{this}) : this.confirm;
    }

    @Nullable
    public final String getConfirmBtnTxt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "233996946") ? (String) iSurgeon.surgeon$dispatch("233996946", new Object[]{this}) : this.confirmBtnTxt;
    }

    @Nullable
    public final String getContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1733434505") ? (String) iSurgeon.surgeon$dispatch("-1733434505", new Object[]{this}) : this.content;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1657494751") ? (String) iSurgeon.surgeon$dispatch("-1657494751", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getCpfHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1367778622") ? (String) iSurgeon.surgeon$dispatch("1367778622", new Object[]{this}) : this.cpfHint;
    }

    @Nullable
    public final TextInputFieldData getCpfTxtInput() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-266286739") ? (TextInputFieldData) iSurgeon.surgeon$dispatch("-266286739", new Object[]{this}) : this.cpfTxtInput;
    }

    @Nullable
    public final String getCurrentMonth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1663810305") ? (String) iSurgeon.surgeon$dispatch("-1663810305", new Object[]{this}) : this.currentMonth;
    }

    @Nullable
    public final String getCurrentYear() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1025252780") ? (String) iSurgeon.surgeon$dispatch("-1025252780", new Object[]{this}) : this.currentYear;
    }

    @Nullable
    public final String getCustomerId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-509394863") ? (String) iSurgeon.surgeon$dispatch("-509394863", new Object[]{this}) : this.customerId;
    }

    @Nullable
    public final String getCvvHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1616680952") ? (String) iSurgeon.surgeon$dispatch("-1616680952", new Object[]{this}) : this.cvvHint;
    }

    @Nullable
    public final String getErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1316483503") ? (String) iSurgeon.surgeon$dispatch("-1316483503", new Object[]{this}) : this.errorMsg;
    }

    @Nullable
    public final String getExpiredDateHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1606959896") ? (String) iSurgeon.surgeon$dispatch("1606959896", new Object[]{this}) : this.expiredDateHint;
    }

    @Nullable
    public final String getExpiryMonth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1062270837") ? (String) iSurgeon.surgeon$dispatch("-1062270837", new Object[]{this}) : this.expiryMonth;
    }

    @Nullable
    public final String getExpiryYear() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "102530376") ? (String) iSurgeon.surgeon$dispatch("102530376", new Object[]{this}) : this.expiryYear;
    }

    @Nullable
    public final String getExtendInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1530393632") ? (String) iSurgeon.surgeon$dispatch("1530393632", new Object[]{this}) : this.extendInfo;
    }

    public final int getInputLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2027028357") ? ((Integer) iSurgeon.surgeon$dispatch("2027028357", new Object[]{this})).intValue() : this.inputLength;
    }

    @Nullable
    public final String getItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "783318526") ? (String) iSurgeon.surgeon$dispatch("783318526", new Object[]{this}) : this.items;
    }

    @Nullable
    public final String getLimitYear() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1407829162") ? (String) iSurgeon.surgeon$dispatch("-1407829162", new Object[]{this}) : this.limitYear;
    }

    @Nullable
    public final String getMainHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1657989032") ? (String) iSurgeon.surgeon$dispatch("-1657989032", new Object[]{this}) : this.mainHint;
    }

    @Nullable
    public final String getMainTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "701110109") ? (String) iSurgeon.surgeon$dispatch("701110109", new Object[]{this}) : this.mainTitle;
    }

    public final boolean getNeedVerifyCardNo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1159503956") ? ((Boolean) iSurgeon.surgeon$dispatch("-1159503956", new Object[]{this})).booleanValue() : this.needVerifyCardNo;
    }

    public final boolean getNeedVerifyCpf() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-877861124") ? ((Boolean) iSurgeon.surgeon$dispatch("-877861124", new Object[]{this})).booleanValue() : this.needVerifyCpf;
    }

    public final boolean getNeedVerifyCvv() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-871843342") ? ((Boolean) iSurgeon.surgeon$dispatch("-871843342", new Object[]{this})).booleanValue() : this.needVerifyCvv;
    }

    public final boolean getNeedVerifyExpiredDate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1991267810") ? ((Boolean) iSurgeon.surgeon$dispatch("1991267810", new Object[]{this})).booleanValue() : this.needVerifyExpiredDate;
    }

    @Nullable
    public final String getPermToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2063704871") ? (String) iSurgeon.surgeon$dispatch("2063704871", new Object[]{this}) : this.permToken;
    }

    @Nullable
    public final String getPublicKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1030405364") ? (String) iSurgeon.surgeon$dispatch("1030405364", new Object[]{this}) : this.publicKey;
    }

    @Nullable
    public final String getTempToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "121100995") ? (String) iSurgeon.surgeon$dispatch("121100995", new Object[]{this}) : this.tempToken;
    }

    @Nullable
    public final String getTokenServerUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1073960853") ? (String) iSurgeon.surgeon$dispatch("-1073960853", new Object[]{this}) : this.tokenServerUrl;
    }

    public final void setBtmHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141425290")) {
            iSurgeon.surgeon$dispatch("-2141425290", new Object[]{this, str});
        } else {
            this.btmHint = str;
        }
    }

    public final void setBtmHintIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633976573")) {
            iSurgeon.surgeon$dispatch("633976573", new Object[]{this, str});
        } else {
            this.btmHintIcon = str;
        }
    }

    public final void setCardBrand(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1410281599")) {
            iSurgeon.surgeon$dispatch("-1410281599", new Object[]{this, str});
        } else {
            this.cardBrand = str;
        }
    }

    public final void setCardBrandIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1801840760")) {
            iSurgeon.surgeon$dispatch("-1801840760", new Object[]{this, str});
        } else {
            this.cardBrandIcon = str;
        }
    }

    public final void setCardNoHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2103726478")) {
            iSurgeon.surgeon$dispatch("2103726478", new Object[]{this, str});
        } else {
            this.cardNoHint = str;
        }
    }

    public final void setClientId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208123104")) {
            iSurgeon.surgeon$dispatch("208123104", new Object[]{this, str});
        } else {
            this.clientId = str;
        }
    }

    public final void setConfirm(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1295567096")) {
            iSurgeon.surgeon$dispatch("1295567096", new Object[]{this, str});
        } else {
            this.confirm = str;
        }
    }

    public final void setConfirmBtnTxt(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1090274340")) {
            iSurgeon.surgeon$dispatch("1090274340", new Object[]{this, str});
        } else {
            this.confirmBtnTxt = str;
        }
    }

    public final void setContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481851615")) {
            iSurgeon.surgeon$dispatch("481851615", new Object[]{this, str});
        } else {
            this.content = str;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142680971")) {
            iSurgeon.surgeon$dispatch("-2142680971", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setCpfHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2130178040")) {
            iSurgeon.surgeon$dispatch("2130178040", new Object[]{this, str});
        } else {
            this.cpfHint = str;
        }
    }

    public final void setCpfTxtInput(@Nullable TextInputFieldData textInputFieldData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211128801")) {
            iSurgeon.surgeon$dispatch("211128801", new Object[]{this, textInputFieldData});
        } else {
            this.cpfTxtInput = textInputFieldData;
        }
    }

    public final void setCurrentMonth(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "359369151")) {
            iSurgeon.surgeon$dispatch("359369151", new Object[]{this, str});
        } else {
            this.currentMonth = str;
        }
    }

    public final void setCurrentYear(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "276950946")) {
            iSurgeon.surgeon$dispatch("276950946", new Object[]{this, str});
        } else {
            this.currentYear = str;
        }
    }

    public final void setCvvHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193755538")) {
            iSurgeon.surgeon$dispatch("-193755538", new Object[]{this, str});
        } else {
            this.cvvHint = str;
        }
    }

    public final void setErrorMsg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038610771")) {
            iSurgeon.surgeon$dispatch("-2038610771", new Object[]{this, str});
        } else {
            this.errorMsg = str;
        }
    }

    public final void setExpiredDateHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1442037410")) {
            iSurgeon.surgeon$dispatch("-1442037410", new Object[]{this, str});
        } else {
            this.expiredDateHint = str;
        }
    }

    public final void setExpiryMonth(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870608821")) {
            iSurgeon.surgeon$dispatch("-870608821", new Object[]{this, str});
        } else {
            this.expiryMonth = str;
        }
    }

    public final void setExpiryYear(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068558230")) {
            iSurgeon.surgeon$dispatch("1068558230", new Object[]{this, str});
        } else {
            this.expiryYear = str;
        }
    }

    public final void setExtendInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912321090")) {
            iSurgeon.surgeon$dispatch("-1912321090", new Object[]{this, str});
        } else {
            this.extendInfo = str;
        }
    }

    public final void setInputLength(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666566875")) {
            iSurgeon.surgeon$dispatch("-666566875", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.inputLength = i10;
        }
    }

    public final void setItems(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004438072")) {
            iSurgeon.surgeon$dispatch("1004438072", new Object[]{this, str});
        } else {
            this.items = str;
        }
    }

    public final void setLimitYear(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1636731360")) {
            iSurgeon.surgeon$dispatch("1636731360", new Object[]{this, str});
        } else {
            this.limitYear = str;
        }
    }

    public final void setMainHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "259619718")) {
            iSurgeon.surgeon$dispatch("259619718", new Object[]{this, str});
        } else {
            this.mainHint = str;
        }
    }

    public final void setMainTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1705627975")) {
            iSurgeon.surgeon$dispatch("-1705627975", new Object[]{this, str});
        } else {
            this.mainTitle = str;
        }
    }

    public final void setNeedVerifyCardNo(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "467433272")) {
            iSurgeon.surgeon$dispatch("467433272", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.needVerifyCardNo = z10;
        }
    }

    public final void setNeedVerifyCpf(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2054768816")) {
            iSurgeon.surgeon$dispatch("-2054768816", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.needVerifyCpf = z10;
        }
    }

    public final void setNeedVerifyCvv(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868217574")) {
            iSurgeon.surgeon$dispatch("-1868217574", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.needVerifyCvv = z10;
        }
    }

    public final void setNeedVerifyExpiredDate(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1457032918")) {
            iSurgeon.surgeon$dispatch("-1457032918", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.needVerifyExpiredDate = z10;
        }
    }

    public final void setPermToken(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880103983")) {
            iSurgeon.surgeon$dispatch("1880103983", new Object[]{this, str});
        } else {
            this.permToken = str;
        }
    }

    public final void setPublicKey(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87409662")) {
            iSurgeon.surgeon$dispatch("-87409662", new Object[]{this, str});
        } else {
            this.publicKey = str;
        }
    }

    public final void setTempToken(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788925971")) {
            iSurgeon.surgeon$dispatch("1788925971", new Object[]{this, str});
        } else {
            this.tempToken = str;
        }
    }

    public final void setTokenServerUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1949845203")) {
            iSurgeon.surgeon$dispatch("1949845203", new Object[]{this, str});
        } else {
            this.tokenServerUrl = str;
        }
    }
}
