package com.aliexpress.w.counter.signup.components.submitBtmButton;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u000eR\u001e\u0010\"\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u000eR\u001e\u0010%\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u000eR\u001e\u0010(\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b)\u0010\f\"\u0004\b*\u0010\u000eR\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0013\"\u0004\b3\u0010\u0015¨\u00065"}, d2 = {"Lcom/aliexpress/w/counter/signup/components/submitBtmButton/DTO4SubmitBtmButton;", "Ljava/io/Serializable;", "()V", "agreementAlert", "Lcom/aliexpress/w/counter/signup/components/submitBtmButton/DTO4SubmitBtmButton$AgreementAlert;", "getAgreementAlert", "()Lcom/aliexpress/w/counter/signup/components/submitBtmButton/DTO4SubmitBtmButton$AgreementAlert;", "setAgreementAlert", "(Lcom/aliexpress/w/counter/signup/components/submitBtmButton/DTO4SubmitBtmButton$AgreementAlert;)V", "agreementChecked", "", "getAgreementChecked", "()Ljava/lang/Boolean;", "setAgreementChecked", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "agreementText", "", "getAgreementText", "()Ljava/lang/String;", "setAgreementText", "(Ljava/lang/String;)V", "btnImgUrl", "getBtnImgUrl", "setBtnImgUrl", "btnSubText", "getBtnSubText", "setBtnSubText", "btnText", "getBtnText", "setBtnText", "cardVerification", "getCardVerification", "setCardVerification", "disable", "getDisable", "setDisable", "hideAgreement", "getHideAgreement", "setHideAgreement", "needSkipVerifyAgreement", "getNeedSkipVerifyAgreement", "setNeedSkipVerifyAgreement", "ut", "Lcom/alibaba/fastjson/JSONObject;", "getUt", "()Lcom/alibaba/fastjson/JSONObject;", "setUt", "(Lcom/alibaba/fastjson/JSONObject;)V", "verificationPageUrl", "getVerificationPageUrl", "setVerificationPageUrl", "AgreementAlert", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DTO4SubmitBtmButton implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private AgreementAlert agreementAlert;

    @Nullable
    private Boolean agreementChecked;

    @Nullable
    private String agreementText;

    @Nullable
    private String btnImgUrl;

    @Nullable
    private String btnSubText;

    @Nullable
    private String btnText;

    @Nullable
    private Boolean cardVerification;

    @Nullable
    private Boolean disable;

    @Nullable
    private Boolean hideAgreement;

    @Nullable
    private Boolean needSkipVerifyAgreement;

    @Nullable
    private JSONObject ut;

    @Nullable
    private String verificationPageUrl;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/w/counter/signup/components/submitBtmButton/DTO4SubmitBtmButton$AgreementAlert;", "Ljava/io/Serializable;", "()V", UnifiedFailureActivity.BUTTON_TEXT, "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", "contentText", "getContentText", "setContentText", "title", "getTitle", "setTitle", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AgreementAlert implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String buttonText = "";

        @Nullable
        private String contentText = "";

        @Nullable
        private String title = "";

        @Nullable
        public final String getButtonText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1344901338") ? (String) iSurgeon.surgeon$dispatch("-1344901338", new Object[]{this}) : this.buttonText;
        }

        @Nullable
        public final String getContentText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1406333899") ? (String) iSurgeon.surgeon$dispatch("-1406333899", new Object[]{this}) : this.contentText;
        }

        @Nullable
        public final String getTitle() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-941239481") ? (String) iSurgeon.surgeon$dispatch("-941239481", new Object[]{this}) : this.title;
        }

        public final void setButtonText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-852151944")) {
                iSurgeon.surgeon$dispatch("-852151944", new Object[]{this, str});
            } else {
                this.buttonText = str;
            }
        }

        public final void setContentText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1348338145")) {
                iSurgeon.surgeon$dispatch("1348338145", new Object[]{this, str});
            } else {
                this.contentText = str;
            }
        }

        public final void setTitle(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-917252593")) {
                iSurgeon.surgeon$dispatch("-917252593", new Object[]{this, str});
            } else {
                this.title = str;
            }
        }
    }

    public DTO4SubmitBtmButton() {
        Boolean bool = Boolean.FALSE;
        this.agreementChecked = bool;
        this.needSkipVerifyAgreement = bool;
        this.disable = bool;
        this.cardVerification = bool;
    }

    @Nullable
    public final AgreementAlert getAgreementAlert() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "916173104") ? (AgreementAlert) iSurgeon.surgeon$dispatch("916173104", new Object[]{this}) : this.agreementAlert;
    }

    @Nullable
    public final Boolean getAgreementChecked() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-344038403") ? (Boolean) iSurgeon.surgeon$dispatch("-344038403", new Object[]{this}) : this.agreementChecked;
    }

    @Nullable
    public final String getAgreementText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1952846602") ? (String) iSurgeon.surgeon$dispatch("1952846602", new Object[]{this}) : this.agreementText;
    }

    @Nullable
    public final String getBtnImgUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1849929307") ? (String) iSurgeon.surgeon$dispatch("1849929307", new Object[]{this}) : this.btnImgUrl;
    }

    @Nullable
    public final String getBtnSubText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1040224908") ? (String) iSurgeon.surgeon$dispatch("-1040224908", new Object[]{this}) : this.btnSubText;
    }

    @Nullable
    public final String getBtnText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1994020700") ? (String) iSurgeon.surgeon$dispatch("1994020700", new Object[]{this}) : this.btnText;
    }

    @Nullable
    public final Boolean getCardVerification() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-729218641") ? (Boolean) iSurgeon.surgeon$dispatch("-729218641", new Object[]{this}) : this.cardVerification;
    }

    @Nullable
    public final Boolean getDisable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1269832290") ? (Boolean) iSurgeon.surgeon$dispatch("1269832290", new Object[]{this}) : this.disable;
    }

    @Nullable
    public final Boolean getHideAgreement() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1736641634") ? (Boolean) iSurgeon.surgeon$dispatch("1736641634", new Object[]{this}) : this.hideAgreement;
    }

    @Nullable
    public final Boolean getNeedSkipVerifyAgreement() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1484815314") ? (Boolean) iSurgeon.surgeon$dispatch("-1484815314", new Object[]{this}) : this.needSkipVerifyAgreement;
    }

    @Nullable
    public final JSONObject getUt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1163825150") ? (JSONObject) iSurgeon.surgeon$dispatch("1163825150", new Object[]{this}) : this.ut;
    }

    @Nullable
    public final String getVerificationPageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-950626952") ? (String) iSurgeon.surgeon$dispatch("-950626952", new Object[]{this}) : this.verificationPageUrl;
    }

    public final void setAgreementAlert(@Nullable AgreementAlert agreementAlert) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-660215018")) {
            iSurgeon.surgeon$dispatch("-660215018", new Object[]{this, agreementAlert});
        } else {
            this.agreementAlert = agreementAlert;
        }
    }

    public final void setAgreementChecked(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033449255")) {
            iSurgeon.surgeon$dispatch("-1033449255", new Object[]{this, bool});
        } else {
            this.agreementChecked = bool;
        }
    }

    public final void setAgreementText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1459961172")) {
            iSurgeon.surgeon$dispatch("-1459961172", new Object[]{this, str});
        } else {
            this.agreementText = str;
        }
    }

    public final void setBtnImgUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451971205")) {
            iSurgeon.surgeon$dispatch("-451971205", new Object[]{this, str});
        } else {
            this.btnImgUrl = str;
        }
    }

    public final void setBtnSubText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2882794")) {
            iSurgeon.surgeon$dispatch("2882794", new Object[]{this, str});
        } else {
            this.btnSubText = str;
        }
    }

    public final void setBtnText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "68845978")) {
            iSurgeon.surgeon$dispatch("68845978", new Object[]{this, str});
        } else {
            this.btnText = str;
        }
    }

    public final void setCardVerification(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89134745")) {
            iSurgeon.surgeon$dispatch("-89134745", new Object[]{this, bool});
        } else {
            this.cardVerification = bool;
        }
    }

    public final void setDisable(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858579324")) {
            iSurgeon.surgeon$dispatch("858579324", new Object[]{this, bool});
        } else {
            this.disable = bool;
        }
    }

    public final void setHideAgreement(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084979076")) {
            iSurgeon.surgeon$dispatch("-1084979076", new Object[]{this, bool});
        } else {
            this.hideAgreement = bool;
        }
    }

    public final void setNeedSkipVerifyAgreement(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534637776")) {
            iSurgeon.surgeon$dispatch("-1534637776", new Object[]{this, bool});
        } else {
            this.needSkipVerifyAgreement = bool;
        }
    }

    public final void setUt(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1561130462")) {
            iSurgeon.surgeon$dispatch("1561130462", new Object[]{this, jSONObject});
        } else {
            this.ut = jSONObject;
        }
    }

    public final void setVerificationPageUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024942338")) {
            iSurgeon.surgeon$dispatch("-2024942338", new Object[]{this, str});
        } else {
            this.verificationPageUrl = str;
        }
    }
}
