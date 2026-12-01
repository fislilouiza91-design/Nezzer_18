package com.alibaba.global.payment.sdk.pojo;

import aa0.z0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/alibaba/global/payment/sdk/pojo/TrackErrorInfo;", CodeInputView.EMPTY_TEXT, "errorCode", CodeInputView.EMPTY_TEXT, "errorName", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorCode", "()Ljava/lang/String;", "setErrorCode", "(Ljava/lang/String;)V", "getErrorName", "setErrorName", "component1", "component2", "copy", "equals", CodeInputView.EMPTY_TEXT, "other", "hashCode", CodeInputView.EMPTY_TEXT, "toString", "global-payment-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TrackErrorInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String errorCode;

    @Nullable
    private String errorName;

    public TrackErrorInfo(@Nullable String str, @Nullable String str2) {
        this.errorCode = str;
        this.errorName = str2;
    }

    public static /* synthetic */ TrackErrorInfo copy$default(TrackErrorInfo trackErrorInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = trackErrorInfo.errorCode;
        }
        if ((i10 & 2) != 0) {
            str2 = trackErrorInfo.errorName;
        }
        return trackErrorInfo.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "331219741") ? (String) iSurgeon.surgeon$dispatch("331219741", new Object[]{this}) : this.errorCode;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "542570654") ? (String) iSurgeon.surgeon$dispatch("542570654", new Object[]{this}) : this.errorName;
    }

    @NotNull
    public final TrackErrorInfo copy(@Nullable String errorCode, @Nullable String errorName) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1911049790") ? (TrackErrorInfo) iSurgeon.surgeon$dispatch("-1911049790", new Object[]{this, errorCode, errorName}) : new TrackErrorInfo(errorCode, errorName);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980645368")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("980645368", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackErrorInfo)) {
            return false;
        }
        TrackErrorInfo trackErrorInfo = (TrackErrorInfo) other;
        return i.a(this.errorCode, trackErrorInfo.errorCode) && i.a(this.errorName, trackErrorInfo.errorName);
    }

    @Nullable
    public final String getErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1392494248") ? (String) iSurgeon.surgeon$dispatch("1392494248", new Object[]{this}) : this.errorCode;
    }

    @Nullable
    public final String getErrorName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-754051002") ? (String) iSurgeon.surgeon$dispatch("-754051002", new Object[]{this}) : this.errorName;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-103130705")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-103130705", new Object[]{this})).intValue();
        }
        String str = this.errorCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setErrorCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1747556146")) {
            iSurgeon.surgeon$dispatch("-1747556146", new Object[]{this, str});
        } else {
            this.errorCode = str;
        }
    }

    public final void setErrorName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "429017840")) {
            iSurgeon.surgeon$dispatch("429017840", new Object[]{this, str});
        } else {
            this.errorName = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446911541")) {
            return (String) iSurgeon.surgeon$dispatch("1446911541", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("TrackErrorInfo(errorCode=");
        sb2.append(this.errorCode);
        sb2.append(", errorName=");
        return z0.b(sb2, this.errorName, ')');
    }
}
