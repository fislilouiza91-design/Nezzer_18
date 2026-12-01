package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\b¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/OpenVerifyEmailPageData;", "Ljava/io/Serializable;", "()V", UnifiedFailureActivity.BUTTON_TEXT, "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", CommonConstant.KEY_COUNTRY_CODE, "getCountryCode", "setCountryCode", "emailAddress", "getEmailAddress", "setEmailAddress", "emailOtpLength", "", "getEmailOtpLength", "()Ljava/lang/Integer;", "setEmailOtpLength", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "extendInfo", "getExtendInfo", "setExtendInfo", "subTitle", "getSubTitle", "setSubTitle", "title", "getTitle", "setTitle", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenVerifyEmailPageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String buttonText;

    @Nullable
    private String countryCode;

    @Nullable
    private String emailAddress;

    @Nullable
    private Integer emailOtpLength;

    @Nullable
    private String extendInfo;

    @Nullable
    private String subTitle;

    @Nullable
    private String title;

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1731713149") ? (String) iSurgeon.surgeon$dispatch("1731713149", new Object[]{this}) : this.buttonText;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1069888155") ? (String) iSurgeon.surgeon$dispatch("1069888155", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getEmailAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-675968394") ? (String) iSurgeon.surgeon$dispatch("-675968394", new Object[]{this}) : this.emailAddress;
    }

    @Nullable
    public final Integer getEmailOtpLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2076114956") ? (Integer) iSurgeon.surgeon$dispatch("-2076114956", new Object[]{this}) : this.emailOtpLength;
    }

    @Nullable
    public final String getExtendInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1895468390") ? (String) iSurgeon.surgeon$dispatch("1895468390", new Object[]{this}) : this.extendInfo;
    }

    @Nullable
    public final String getSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1427712202") ? (String) iSurgeon.surgeon$dispatch("-1427712202", new Object[]{this}) : this.subTitle;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-354439280") ? (String) iSurgeon.surgeon$dispatch("-354439280", new Object[]{this}) : this.title;
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "33616641")) {
            iSurgeon.surgeon$dispatch("33616641", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801810491")) {
            iSurgeon.surgeon$dispatch("801810491", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setEmailAddress(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "917697320")) {
            iSurgeon.surgeon$dispatch("917697320", new Object[]{this, str});
        } else {
            this.emailAddress = str;
        }
    }

    public final void setEmailOtpLength(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "643033686")) {
            iSurgeon.surgeon$dispatch("643033686", new Object[]{this, num});
        } else {
            this.emailOtpLength = num;
        }
    }

    public final void setExtendInfo(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815061816")) {
            iSurgeon.surgeon$dispatch("815061816", new Object[]{this, str});
        } else {
            this.extendInfo = str;
        }
    }

    public final void setSubTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191733144")) {
            iSurgeon.surgeon$dispatch("-1191733144", new Object[]{this, str});
        } else {
            this.subTitle = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "93684454")) {
            iSurgeon.surgeon$dispatch("93684454", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
