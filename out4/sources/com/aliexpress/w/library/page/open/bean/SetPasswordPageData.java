package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/SetPasswordPageData;", "Ljava/io/Serializable;", "()V", UnifiedFailureActivity.BUTTON_TEXT, "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", CommonConstant.KEY_COUNTRY_CODE, "getCountryCode", "setCountryCode", "passwordRegex", "getPasswordRegex", "setPasswordRegex", "passwordRegexErrorMsg", "getPasswordRegexErrorMsg", "setPasswordRegexErrorMsg", "publicKey", "getPublicKey", "setPublicKey", "subTitle", "getSubTitle", "setSubTitle", "title", "getTitle", "setTitle", "token", "getToken", "setToken", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SetPasswordPageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String buttonText;

    @Nullable
    private String countryCode;

    @Nullable
    private String passwordRegex;

    @Nullable
    private String passwordRegexErrorMsg;

    @Nullable
    private String publicKey;

    @Nullable
    private String subTitle;

    @Nullable
    private String title;

    @Nullable
    private String token;

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1950381785") ? (String) iSurgeon.surgeon$dispatch("1950381785", new Object[]{this}) : this.buttonText;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-741318721") ? (String) iSurgeon.surgeon$dispatch("-741318721", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getPasswordRegex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1975639864") ? (String) iSurgeon.surgeon$dispatch("-1975639864", new Object[]{this}) : this.passwordRegex;
    }

    @Nullable
    public final String getPasswordRegexErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1940586047") ? (String) iSurgeon.surgeon$dispatch("-1940586047", new Object[]{this}) : this.passwordRegexErrorMsg;
    }

    @Nullable
    public final String getPublicKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1167521518") ? (String) iSurgeon.surgeon$dispatch("-1167521518", new Object[]{this}) : this.publicKey;
    }

    @Nullable
    public final String getSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1794858130") ? (String) iSurgeon.surgeon$dispatch("1794858130", new Object[]{this}) : this.subTitle;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2106361780") ? (String) iSurgeon.surgeon$dispatch("2106361780", new Object[]{this}) : this.title;
    }

    @Nullable
    public final String getToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1919941419") ? (String) iSurgeon.surgeon$dispatch("-1919941419", new Object[]{this}) : this.token;
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1777590235")) {
            iSurgeon.surgeon$dispatch("-1777590235", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "488972183")) {
            iSurgeon.surgeon$dispatch("488972183", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setPasswordRegex(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311009966")) {
            iSurgeon.surgeon$dispatch("1311009966", new Object[]{this, str});
        } else {
            this.passwordRegex = str;
        }
    }

    public final void setPasswordRegexErrorMsg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493560107")) {
            iSurgeon.surgeon$dispatch("-493560107", new Object[]{this, str});
        } else {
            this.passwordRegexErrorMsg = str;
        }
    }

    public final void setPublicKey(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "496333732")) {
            iSurgeon.surgeon$dispatch("496333732", new Object[]{this, str});
        } else {
            this.publicKey = str;
        }
    }

    public final void setSubTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-76300660")) {
            iSurgeon.surgeon$dispatch("-76300660", new Object[]{this, str});
        } else {
            this.subTitle = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930894014")) {
            iSurgeon.surgeon$dispatch("-930894014", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setToken(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192241599")) {
            iSurgeon.surgeon$dispatch("-1192241599", new Object[]{this, str});
        } else {
            this.token = str;
        }
    }
}
