package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\b¨\u0006\""}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/SetNamePageData;", "Ljava/io/Serializable;", "()V", UnifiedFailureActivity.BUTTON_TEXT, "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", CommonConstant.KEY_COUNTRY_CODE, "getCountryCode", "setCountryCode", "firstNameHint", "getFirstNameHint", "setFirstNameHint", "firstNameRegexes", "", "Lcom/aliexpress/w/library/page/open/bean/RegexItem;", "getFirstNameRegexes", "()Ljava/util/List;", "setFirstNameRegexes", "(Ljava/util/List;)V", "lastNameHint", "getLastNameHint", "setLastNameHint", "lastNameRegexes", "getLastNameRegexes", "setLastNameRegexes", "subTitle", "getSubTitle", "setSubTitle", "title", "getTitle", "setTitle", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SetNamePageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String buttonText;

    @Nullable
    private String countryCode;

    @Nullable
    private String firstNameHint;

    @Nullable
    private List<RegexItem> firstNameRegexes;

    @Nullable
    private String lastNameHint;

    @Nullable
    private List<RegexItem> lastNameRegexes;

    @Nullable
    private String subTitle;

    @Nullable
    private String title;

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1790586857") ? (String) iSurgeon.surgeon$dispatch("1790586857", new Object[]{this}) : this.buttonText;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1399994193") ? (String) iSurgeon.surgeon$dispatch("-1399994193", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getFirstNameHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2031317298") ? (String) iSurgeon.surgeon$dispatch("-2031317298", new Object[]{this}) : this.firstNameHint;
    }

    @Nullable
    public final List<RegexItem> getFirstNameRegexes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-119891541") ? (List) iSurgeon.surgeon$dispatch("-119891541", new Object[]{this}) : this.firstNameRegexes;
    }

    @Nullable
    public final String getLastNameHint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1475587730") ? (String) iSurgeon.surgeon$dispatch("1475587730", new Object[]{this}) : this.lastNameHint;
    }

    @Nullable
    public final List<RegexItem> getLastNameRegexes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1219981927") ? (List) iSurgeon.surgeon$dispatch("1219981927", new Object[]{this}) : this.lastNameRegexes;
    }

    @Nullable
    public final String getSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1146087006") ? (String) iSurgeon.surgeon$dispatch("-1146087006", new Object[]{this}) : this.subTitle;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1728537764") ? (String) iSurgeon.surgeon$dispatch("1728537764", new Object[]{this}) : this.title;
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1858701589")) {
            iSurgeon.surgeon$dispatch("1858701589", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1544869031")) {
            iSurgeon.surgeon$dispatch("1544869031", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setFirstNameHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-414990488")) {
            iSurgeon.surgeon$dispatch("-414990488", new Object[]{this, str});
        } else {
            this.firstNameHint = str;
        }
    }

    public final void setFirstNameRegexes(@Nullable List<RegexItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928197759")) {
            iSurgeon.surgeon$dispatch("-1928197759", new Object[]{this, list});
        } else {
            this.firstNameRegexes = list;
        }
    }

    public final void setLastNameHint(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103539572")) {
            iSurgeon.surgeon$dispatch("-1103539572", new Object[]{this, str});
        } else {
            this.lastNameHint = str;
        }
    }

    public final void setLastNameRegexes(@Nullable List<RegexItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798382883")) {
            iSurgeon.surgeon$dispatch("-1798382883", new Object[]{this, list});
        } else {
            this.lastNameRegexes = list;
        }
    }

    public final void setSubTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051286660")) {
            iSurgeon.surgeon$dispatch("-1051286660", new Object[]{this, str});
        } else {
            this.subTitle = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241463378")) {
            iSurgeon.surgeon$dispatch("241463378", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
