package com.alibaba.global.verifysdk.password;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\b¨\u0006'"}, d2 = {"Lcom/alibaba/global/verifysdk/password/PasswordVerifyData;", "Ljava/io/Serializable;", "()V", "btmHint", CodeInputView.EMPTY_TEXT, "getBtmHint", "()Ljava/lang/String;", "setBtmHint", "(Ljava/lang/String;)V", "confirmBtnTxt", "getConfirmBtnTxt", "setConfirmBtnTxt", "countryCode", "getCountryCode", "setCountryCode", AHESnapshotModel.KEY_ERROR_MSG, "getErrorMsg", "setErrorMsg", "extendInfo", "getExtendInfo", "setExtendInfo", "inputLength", CodeInputView.EMPTY_TEXT, "getInputLength", "()I", "setInputLength", "(I)V", "items", "getItems", "setItems", "mainHint", "getMainHint", "setMainHint", "mainTitle", "getMainTitle", "setMainTitle", "publicKey", "getPublicKey", "setPublicKey", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PasswordVerifyData implements Serializable {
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
    private int inputLength = 6;

    @Nullable
    private String items;

    @Nullable
    private String mainHint;

    @Nullable
    private String mainTitle;

    @Nullable
    private String publicKey;

    @Nullable
    public final String getBtmHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1376843168") ? (String) iSurgeon.surgeon$dispatch("-1376843168", new Object[]{this}) : this.btmHint;
    }

    @Nullable
    public final String getConfirmBtnTxt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "587745522") ? (String) iSurgeon.surgeon$dispatch("587745522", new Object[]{this}) : this.confirmBtnTxt;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "130580865") ? (String) iSurgeon.surgeon$dispatch("130580865", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-523777039") ? (String) iSurgeon.surgeon$dispatch("-523777039", new Object[]{this}) : this.errorMsg;
    }

    @Nullable
    public final String getExtendInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182873152") ? (String) iSurgeon.surgeon$dispatch("-1182873152", new Object[]{this}) : this.extendInfo;
    }

    public final int getInputLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "163058981") ? ((Integer) iSurgeon.surgeon$dispatch("163058981", new Object[]{this})).intValue() : this.inputLength;
    }

    @Nullable
    public final String getItems() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1818057634") ? (String) iSurgeon.surgeon$dispatch("-1818057634", new Object[]{this}) : this.items;
    }

    @Nullable
    public final String getMainHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-865282568") ? (String) iSurgeon.surgeon$dispatch("-865282568", new Object[]{this}) : this.mainHint;
    }

    @Nullable
    public final String getMainTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-494793283") ? (String) iSurgeon.surgeon$dispatch("-494793283", new Object[]{this}) : this.mainTitle;
    }

    @Nullable
    public final String getPublicKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-165498028") ? (String) iSurgeon.surgeon$dispatch("-165498028", new Object[]{this}) : this.publicKey;
    }

    public final void setBtmHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1348718826")) {
            iSurgeon.surgeon$dispatch("-1348718826", new Object[]{this, str});
        } else {
            this.btmHint = str;
        }
    }

    public final void setConfirmBtnTxt(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828421692")) {
            iSurgeon.surgeon$dispatch("-828421692", new Object[]{this, str});
        } else {
            this.confirmBtnTxt = str;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748055573")) {
            iSurgeon.surgeon$dispatch("1748055573", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setErrorMsg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060453133")) {
            iSurgeon.surgeon$dispatch("1060453133", new Object[]{this, str});
        } else {
            this.errorMsg = str;
        }
    }

    public final void setExtendInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124245474")) {
            iSurgeon.surgeon$dispatch("-124245474", new Object[]{this, str});
        } else {
            this.extendInfo = str;
        }
    }

    public final void setInputLength(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1679924613")) {
            iSurgeon.surgeon$dispatch("1679924613", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.inputLength = i10;
        }
    }

    public final void setItems(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966155736")) {
            iSurgeon.surgeon$dispatch("1966155736", new Object[]{this, str});
        } else {
            this.items = str;
        }
    }

    public final void setMainHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936283674")) {
            iSurgeon.surgeon$dispatch("-936283674", new Object[]{this, str});
        } else {
            this.mainHint = str;
        }
    }

    public final void setMainTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123927463")) {
            iSurgeon.surgeon$dispatch("-123927463", new Object[]{this, str});
        } else {
            this.mainTitle = str;
        }
    }

    public final void setPublicKey(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494290850")) {
            iSurgeon.surgeon$dispatch("1494290850", new Object[]{this, str});
        } else {
            this.publicKey = str;
        }
    }
}
