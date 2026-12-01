package com.aliexpress.w.library.page.rebind.data;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletBindPageData;
import com.lazada.msg.ui.quickandautoreply.AutoReplySettingActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\u001c\u0010%\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\b¨\u0006("}, d2 = {"Lcom/aliexpress/w/library/page/rebind/data/RebindWallet;", "Lcom/aliexpress/w/library/page/open/bean/OpenWalletBindPageData;", "()V", "areaCodeName", "", "getAreaCodeName", "()Ljava/lang/String;", "setAreaCodeName", "(Ljava/lang/String;)V", "confirmBtnName", "getConfirmBtnName", "setConfirmBtnName", "getCodeBtnName", "getGetCodeBtnName", "setGetCodeBtnName", "otpLength", "", "getOtpLength", "()Ljava/lang/Integer;", "setOtpLength", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "phoneInvalidText", "getPhoneInvalidText", "setPhoneInvalidText", "phoneName", "getPhoneName", "setPhoneName", "resendCodeBtnName", "getResendCodeBtnName", "setResendCodeBtnName", "tip", "getTip", "setTip", "verificationCodePlaceholder", "getVerificationCodePlaceholder", "setVerificationCodePlaceholder", AutoReplySettingActivity.KEY_REQ_EDIT_WELCOME, "getWelcome", "setWelcome", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RebindWallet extends OpenWalletBindPageData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String areaCodeName;

    @Nullable
    private String confirmBtnName;

    @Nullable
    private String getCodeBtnName;

    @Nullable
    private Integer otpLength;

    @Nullable
    private String phoneInvalidText;

    @Nullable
    private String phoneName;

    @Nullable
    private String resendCodeBtnName;

    @Nullable
    private String tip;

    @Nullable
    private String verificationCodePlaceholder;

    @Nullable
    private String welcome;

    @Nullable
    public final String getAreaCodeName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1628823328") ? (String) iSurgeon.surgeon$dispatch("-1628823328", new Object[]{this}) : this.areaCodeName;
    }

    @Nullable
    public final String getConfirmBtnName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1027025474") ? (String) iSurgeon.surgeon$dispatch("1027025474", new Object[]{this}) : this.confirmBtnName;
    }

    @Nullable
    public final String getGetCodeBtnName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-675525441") ? (String) iSurgeon.surgeon$dispatch("-675525441", new Object[]{this}) : this.getCodeBtnName;
    }

    @Nullable
    public final Integer getOtpLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1394831397") ? (Integer) iSurgeon.surgeon$dispatch("-1394831397", new Object[]{this}) : this.otpLength;
    }

    @Nullable
    public final String getPhoneInvalidText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1170600465") ? (String) iSurgeon.surgeon$dispatch("1170600465", new Object[]{this}) : this.phoneInvalidText;
    }

    @Nullable
    public final String getPhoneName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1293601644") ? (String) iSurgeon.surgeon$dispatch("-1293601644", new Object[]{this}) : this.phoneName;
    }

    @Nullable
    public final String getResendCodeBtnName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "333016474") ? (String) iSurgeon.surgeon$dispatch("333016474", new Object[]{this}) : this.resendCodeBtnName;
    }

    @Nullable
    public final String getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1483423510") ? (String) iSurgeon.surgeon$dispatch("1483423510", new Object[]{this}) : this.tip;
    }

    @Nullable
    public final String getVerificationCodePlaceholder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2015938598") ? (String) iSurgeon.surgeon$dispatch("2015938598", new Object[]{this}) : this.verificationCodePlaceholder;
    }

    @Nullable
    public final String getWelcome() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1679861667") ? (String) iSurgeon.surgeon$dispatch("-1679861667", new Object[]{this}) : this.welcome;
    }

    public final void setAreaCodeName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1443965438")) {
            iSurgeon.surgeon$dispatch("1443965438", new Object[]{this, str});
        } else {
            this.areaCodeName = str;
        }
    }

    public final void setConfirmBtnName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1639055396")) {
            iSurgeon.surgeon$dispatch("-1639055396", new Object[]{this, str});
        } else {
            this.confirmBtnName = str;
        }
    }

    public final void setGetCodeBtnName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416441087")) {
            iSurgeon.surgeon$dispatch("1416441087", new Object[]{this, str});
        } else {
            this.getCodeBtnName = str;
        }
    }

    public final void setOtpLength(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103709257")) {
            iSurgeon.surgeon$dispatch("-2103709257", new Object[]{this, num});
        } else {
            this.otpLength = num;
        }
    }

    public final void setPhoneInvalidText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757081325")) {
            iSurgeon.surgeon$dispatch("757081325", new Object[]{this, str});
        } else {
            this.phoneInvalidText = str;
        }
    }

    public final void setPhoneName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "882817122")) {
            iSurgeon.surgeon$dispatch("882817122", new Object[]{this, str});
        } else {
            this.phoneName = str;
        }
    }

    public final void setResendCodeBtnName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1550396388")) {
            iSurgeon.surgeon$dispatch("-1550396388", new Object[]{this, str});
        } else {
            this.resendCodeBtnName = str;
        }
    }

    public final void setTip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160036640")) {
            iSurgeon.surgeon$dispatch("160036640", new Object[]{this, str});
        } else {
            this.tip = str;
        }
    }

    public final void setVerificationCodePlaceholder(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547054096")) {
            iSurgeon.surgeon$dispatch("1547054096", new Object[]{this, str});
        } else {
            this.verificationCodePlaceholder = str;
        }
    }

    public final void setWelcome(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142609593")) {
            iSurgeon.surgeon$dispatch("2142609593", new Object[]{this, str});
        } else {
            this.welcome = str;
        }
    }
}
