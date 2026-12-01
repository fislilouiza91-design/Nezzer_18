package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/SafeTip;", "Ljava/io/Serializable;", "()V", "iconUrl", "", "getIconUrl", "()Ljava/lang/String;", "setIconUrl", "(Ljava/lang/String;)V", "mainTitle", "getMainTitle", "setMainTitle", "safeImage1", "getSafeImage1", "setSafeImage1", "safeImage2", "getSafeImage2", "setSafeImage2", "safeImage3", "getSafeImage3", "setSafeImage3", "subTitle", "getSubTitle", "setSubTitle", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SafeTip implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String iconUrl;

    @Nullable
    private String mainTitle;

    @Nullable
    private String safeImage1;

    @Nullable
    private String safeImage2;

    @Nullable
    private String safeImage3;

    @Nullable
    private String subTitle;

    @Nullable
    public final String getIconUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1995561206") ? (String) iSurgeon.surgeon$dispatch("-1995561206", new Object[]{this}) : this.iconUrl;
    }

    @Nullable
    public final String getMainTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1265041459") ? (String) iSurgeon.surgeon$dispatch("1265041459", new Object[]{this}) : this.mainTitle;
    }

    @Nullable
    public final String getSafeImage1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-74428475") ? (String) iSurgeon.surgeon$dispatch("-74428475", new Object[]{this}) : this.safeImage1;
    }

    @Nullable
    public final String getSafeImage2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "136922438") ? (String) iSurgeon.surgeon$dispatch("136922438", new Object[]{this}) : this.safeImage2;
    }

    @Nullable
    public final String getSafeImage3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "348273351") ? (String) iSurgeon.surgeon$dispatch("348273351", new Object[]{this}) : this.safeImage3;
    }

    @Nullable
    public final String getSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "775571674") ? (String) iSurgeon.surgeon$dispatch("775571674", new Object[]{this}) : this.subTitle;
    }

    public final void setIconUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945858476")) {
            iSurgeon.surgeon$dispatch("945858476", new Object[]{this, str});
        } else {
            this.iconUrl = str;
        }
    }

    public final void setMainTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1403625309")) {
            iSurgeon.surgeon$dispatch("-1403625309", new Object[]{this, str});
        } else {
            this.mainTitle = str;
        }
    }

    public final void setSafeImage1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122198855")) {
            iSurgeon.surgeon$dispatch("-122198855", new Object[]{this, str});
        } else {
            this.safeImage1 = str;
        }
    }

    public final void setSafeImage2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2134712152")) {
            iSurgeon.surgeon$dispatch("2134712152", new Object[]{this, str});
        } else {
            this.safeImage2 = str;
        }
    }

    public final void setSafeImage3(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96655863")) {
            iSurgeon.surgeon$dispatch("96655863", new Object[]{this, str});
        } else {
            this.safeImage3 = str;
        }
    }

    public final void setSubTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609409724")) {
            iSurgeon.surgeon$dispatch("-1609409724", new Object[]{this, str});
        } else {
            this.subTitle = str;
        }
    }
}
