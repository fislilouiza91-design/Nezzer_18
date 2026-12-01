package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/UnifiedFailurePageData;", "Ljava/io/Serializable;", "()V", UnifiedFailureActivity.BUTTON_TEXT, "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", "errorCode", "getErrorCode", "setErrorCode", "errorMsg", "getErrorMsg", "setErrorMsg", UnifiedFailureActivity.ERROR_SOURCE, "getErrorSource", "setErrorSource", UnifiedFailureActivity.ERROR_TITLE, "getErrorTitle", "setErrorTitle", "icon", "getIcon", "setIcon", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UnifiedFailurePageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String buttonText;

    @Nullable
    private String errorCode;

    @Nullable
    private String errorMsg;

    @Nullable
    private String errorSource;

    @Nullable
    private String errorTitle;

    @Nullable
    private String icon;

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1157379970") ? (String) iSurgeon.surgeon$dispatch("-1157379970", new Object[]{this}) : this.buttonText;
    }

    @Nullable
    public final String getErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1418660396") ? (String) iSurgeon.surgeon$dispatch("1418660396", new Object[]{this}) : this.errorCode;
    }

    @Nullable
    public final String getErrorMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1176093352") ? (String) iSurgeon.surgeon$dispatch("-1176093352", new Object[]{this}) : this.errorMsg;
    }

    @Nullable
    public final String getErrorSource() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1061751718") ? (String) iSurgeon.surgeon$dispatch("-1061751718", new Object[]{this}) : this.errorSource;
    }

    @Nullable
    public final String getErrorTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-749440081") ? (String) iSurgeon.surgeon$dispatch("-749440081", new Object[]{this}) : this.errorTitle;
    }

    @Nullable
    public final String getIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1056859000") ? (String) iSurgeon.surgeon$dispatch("1056859000", new Object[]{this}) : this.icon;
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "666043168")) {
            iSurgeon.surgeon$dispatch("666043168", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setErrorCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936405558")) {
            iSurgeon.surgeon$dispatch("-936405558", new Object[]{this, str});
        } else {
            this.errorCode = str;
        }
    }

    public final void setErrorMsg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1981483386")) {
            iSurgeon.surgeon$dispatch("-1981483386", new Object[]{this, str});
        } else {
            this.errorMsg = str;
        }
    }

    public final void setErrorSource(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854516132")) {
            iSurgeon.surgeon$dispatch("-854516132", new Object[]{this, str});
        } else {
            this.errorSource = str;
        }
    }

    public final void setErrorTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427277839")) {
            iSurgeon.surgeon$dispatch("427277839", new Object[]{this, str});
        } else {
            this.errorTitle = str;
        }
    }

    public final void setIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1889866138")) {
            iSurgeon.surgeon$dispatch("-1889866138", new Object[]{this, str});
        } else {
            this.icon = str;
        }
    }
}
