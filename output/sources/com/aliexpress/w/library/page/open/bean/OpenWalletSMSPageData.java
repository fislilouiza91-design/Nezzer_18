package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001c\u0010%\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\bR\u001c\u0010(\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010\b¨\u0006+"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/OpenWalletSMSPageData;", "Ljava/io/Serializable;", "()V", UnifiedFailureActivity.BUTTON_TEXT, "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", CommonConstant.KEY_COUNTRY_CODE, "getCountryCode", "setCountryCode", "extendInfo", "getExtendInfo", "setExtendInfo", "otpLength", "", "getOtpLength", "()I", "setOtpLength", "(I)V", "phoneAreaCode", "getPhoneAreaCode", "setPhoneAreaCode", "phoneNum", "getPhoneNum", "setPhoneNum", "riskChallenge", "", "getRiskChallenge", "()Ljava/lang/Boolean;", "setRiskChallenge", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "riskNum", "getRiskNum", "setRiskNum", "subTitle", "getSubTitle", "setSubTitle", "title", "getTitle", "setTitle", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenWalletSMSPageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String buttonText;

    @Nullable
    private String countryCode;

    @Nullable
    private String extendInfo;

    @Nullable
    private String phoneAreaCode;

    @Nullable
    private String phoneNum;

    @Nullable
    private Boolean riskChallenge;

    @Nullable
    private String subTitle;

    @Nullable
    private String title;
    private int otpLength = 5;
    private int riskNum = 10;

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1715050784") ? (String) iSurgeon.surgeon$dispatch("-1715050784", new Object[]{this}) : this.buttonText;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1594388632") ? (String) iSurgeon.surgeon$dispatch("1594388632", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getExtendInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1551295543") ? (String) iSurgeon.surgeon$dispatch("-1551295543", new Object[]{this}) : this.extendInfo;
    }

    public final int getOtpLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-342766483") ? ((Integer) iSurgeon.surgeon$dispatch("-342766483", new Object[]{this})).intValue() : this.otpLength;
    }

    @Nullable
    public final String getPhoneAreaCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2130906467") ? (String) iSurgeon.surgeon$dispatch("-2130906467", new Object[]{this}) : this.phoneAreaCode;
    }

    @Nullable
    public final String getPhoneNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1527513703") ? (String) iSurgeon.surgeon$dispatch("-1527513703", new Object[]{this}) : this.phoneNum;
    }

    @Nullable
    public final Boolean getRiskChallenge() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-767900684") ? (Boolean) iSurgeon.surgeon$dispatch("-767900684", new Object[]{this}) : this.riskChallenge;
    }

    public final int getRiskNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1146663911") ? ((Integer) iSurgeon.surgeon$dispatch("1146663911", new Object[]{this})).intValue() : this.riskNum;
    }

    @Nullable
    public final String getSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1350852007") ? (String) iSurgeon.surgeon$dispatch("-1350852007", new Object[]{this}) : this.subTitle;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "351563597") ? (String) iSurgeon.surgeon$dispatch("351563597", new Object[]{this}) : this.title;
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "558117118")) {
            iSurgeon.surgeon$dispatch("558117118", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118543906")) {
            iSurgeon.surgeon$dispatch("-118543906", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setExtendInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1339562293")) {
            iSurgeon.surgeon$dispatch("1339562293", new Object[]{this, str});
        } else {
            this.extendInfo = str;
        }
    }

    public final void setOtpLength(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427727933")) {
            iSurgeon.surgeon$dispatch("427727933", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.otpLength = i12;
        }
    }

    public final void setPhoneAreaCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792712569")) {
            iSurgeon.surgeon$dispatch("792712569", new Object[]{this, str});
        } else {
            this.phoneAreaCode = str;
        }
    }

    public final void setPhoneNum(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9387621")) {
            iSurgeon.surgeon$dispatch("9387621", new Object[]{this, str});
        } else {
            this.phoneNum = str;
        }
    }

    public final void setRiskChallenge(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1416379606")) {
            iSurgeon.surgeon$dispatch("-1416379606", new Object[]{this, bool});
        } else {
            this.riskChallenge = bool;
        }
    }

    public final void setRiskNum(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-584863485")) {
            iSurgeon.surgeon$dispatch("-584863485", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.riskNum = i12;
        }
    }

    public final void setSubTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190932901")) {
            iSurgeon.surgeon$dispatch("1190932901", new Object[]{this, str});
        } else {
            this.subTitle = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504937161")) {
            iSurgeon.surgeon$dispatch("504937161", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
