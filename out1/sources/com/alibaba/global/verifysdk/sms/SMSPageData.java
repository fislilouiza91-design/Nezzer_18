package com.alibaba.global.verifysdk.sms;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001e\u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010.\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001aR\u001c\u00101\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0006\"\u0004\b3\u0010\bR\u001a\u00104\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0018\"\u0004\b6\u0010\u001a¨\u00067"}, d2 = {"Lcom/alibaba/global/verifysdk/sms/SMSPageData;", "Ljava/io/Serializable;", "()V", "btmHint", CodeInputView.EMPTY_TEXT, "getBtmHint", "()Ljava/lang/String;", "setBtmHint", "(Ljava/lang/String;)V", "confirmBtnTxt", "getConfirmBtnTxt", "setConfirmBtnTxt", "countryCode", "getCountryCode", "setCountryCode", AHESnapshotModel.KEY_ERROR_MSG, "getErrorMsg", "setErrorMsg", "extendInfo", "getExtendInfo", "setExtendInfo", "inputLength", CodeInputView.EMPTY_TEXT, "getInputLength", "()I", "setInputLength", "(I)V", "mainHint", "getMainHint", "setMainHint", "mainTitle", "getMainTitle", "setMainTitle", "phoneAreaCode", "getPhoneAreaCode", "setPhoneAreaCode", "phoneNum", "getPhoneNum", "setPhoneNum", "riskChallenge", CodeInputView.EMPTY_TEXT, "getRiskChallenge", "()Ljava/lang/Boolean;", "setRiskChallenge", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "riskNum", "getRiskNum", "setRiskNum", "sendBtnTxt", "getSendBtnTxt", "setSendBtnTxt", "sendDuration", "getSendDuration", "setSendDuration", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SMSPageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String btmHint;

    @Nullable
    private String confirmBtnTxt;

    @Nullable
    private String countryCode;

    @Nullable
    private String errorMsg;

    @Nullable
    private String extendInfo;

    @Nullable
    private String mainHint;

    @Nullable
    private String mainTitle;

    @Nullable
    private String phoneAreaCode;

    @Nullable
    private String phoneNum;

    @Nullable
    private Boolean riskChallenge;

    @Nullable
    private String sendBtnTxt;
    private int inputLength = 5;
    private int riskNum = 10;
    private int sendDuration = 60;

    @Nullable
    public final String getBtmHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-161099796") ? (String) iSurgeon.surgeon$dispatch("-161099796", new Object[]{this}) : this.btmHint;
    }

    @Nullable
    public final String getConfirmBtnTxt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-729827970") ? (String) iSurgeon.surgeon$dispatch("-729827970", new Object[]{this}) : this.confirmBtnTxt;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "84517133") ? (String) iSurgeon.surgeon$dispatch("84517133", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1490438171") ? (String) iSurgeon.surgeon$dispatch("-1490438171", new Object[]{this}) : this.errorMsg;
    }

    @Nullable
    public final String getExtendInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1863682228") ? (String) iSurgeon.surgeon$dispatch("1863682228", new Object[]{this}) : this.extendInfo;
    }

    public final int getInputLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2087926809") ? ((Integer) iSurgeon.surgeon$dispatch("2087926809", new Object[]{this})).intValue() : this.inputLength;
    }

    @Nullable
    public final String getMainHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1831943700") ? (String) iSurgeon.surgeon$dispatch("-1831943700", new Object[]{this}) : this.mainHint;
    }

    @Nullable
    public final String getMainTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-396517303") ? (String) iSurgeon.surgeon$dispatch("-396517303", new Object[]{this}) : this.mainTitle;
    }

    @Nullable
    public final String getPhoneAreaCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1418470958") ? (String) iSurgeon.surgeon$dispatch("-1418470958", new Object[]{this}) : this.phoneAreaCode;
    }

    @Nullable
    public final String getPhoneNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "268216644") ? (String) iSurgeon.surgeon$dispatch("268216644", new Object[]{this}) : this.phoneNum;
    }

    @Nullable
    public final Boolean getRiskChallenge() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-157236385") ? (Boolean) iSurgeon.surgeon$dispatch("-157236385", new Object[]{this}) : this.riskChallenge;
    }

    public final int getRiskNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1224639570") ? ((Integer) iSurgeon.surgeon$dispatch("1224639570", new Object[]{this})).intValue() : this.riskNum;
    }

    @Nullable
    public final String getSendBtnTxt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "312492008") ? (String) iSurgeon.surgeon$dispatch("312492008", new Object[]{this}) : this.sendBtnTxt;
    }

    public final int getSendDuration() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1463969483") ? ((Integer) iSurgeon.surgeon$dispatch("1463969483", new Object[]{this})).intValue() : this.sendDuration;
    }

    public final void setBtmHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979587338")) {
            iSurgeon.surgeon$dispatch("1979587338", new Object[]{this, str});
        } else {
            this.btmHint = str;
        }
    }

    public final void setConfirmBtnTxt(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1276473016")) {
            iSurgeon.surgeon$dispatch("1276473016", new Object[]{this, str});
        } else {
            this.confirmBtnTxt = str;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320079881")) {
            iSurgeon.surgeon$dispatch("320079881", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setErrorMsg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158729113")) {
            iSurgeon.surgeon$dispatch("1158729113", new Object[]{this, str});
        } else {
            this.errorMsg = str;
        }
    }

    public final void setExtendInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-170309206")) {
            iSurgeon.surgeon$dispatch("-170309206", new Object[]{this, str});
        } else {
            this.extendInfo = str;
        }
    }

    public final void setInputLength(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221285137")) {
            iSurgeon.surgeon$dispatch("1221285137", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.inputLength = i10;
        }
    }

    public final void setMainHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-838007694")) {
            iSurgeon.surgeon$dispatch("-838007694", new Object[]{this, str});
        } else {
            this.mainHint = str;
        }
    }

    public final void setMainTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372339379")) {
            iSurgeon.surgeon$dispatch("-1372339379", new Object[]{this, str});
        } else {
            this.mainTitle = str;
        }
    }

    public final void setPhoneAreaCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1403376868")) {
            iSurgeon.surgeon$dispatch("1403376868", new Object[]{this, str});
        } else {
            this.phoneAreaCode = str;
        }
    }

    public final void setPhoneNum(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-157546470")) {
            iSurgeon.surgeon$dispatch("-157546470", new Object[]{this, str});
        } else {
            this.phoneNum = str;
        }
    }

    public final void setRiskChallenge(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334344479")) {
            iSurgeon.surgeon$dispatch("334344479", new Object[]{this, bool});
        } else {
            this.riskChallenge = bool;
        }
    }

    public final void setRiskNum(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1832381944")) {
            iSurgeon.surgeon$dispatch("1832381944", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.riskNum = i10;
        }
    }

    public final void setSendBtnTxt(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012565770")) {
            iSurgeon.surgeon$dispatch("-1012565770", new Object[]{this, str});
        } else {
            this.sendBtnTxt = str;
        }
    }

    public final void setSendDuration(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "889682999")) {
            iSurgeon.surgeon$dispatch("889682999", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.sendDuration = i10;
        }
    }
}
