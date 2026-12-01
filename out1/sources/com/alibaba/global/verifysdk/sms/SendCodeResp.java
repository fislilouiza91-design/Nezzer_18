package com.alibaba.global.verifysdk.sms;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/alibaba/global/verifysdk/sms/SendCodeResp;", "Ljava/io/Serializable;", "()V", "cdTime", CodeInputView.EMPTY_TEXT, "getCdTime", "()J", "setCdTime", "(J)V", "msg", CodeInputView.EMPTY_TEXT, "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "otpLength", CodeInputView.EMPTY_TEXT, "getOtpLength", "()Ljava/lang/Integer;", "setOtpLength", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "VerifySDK_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SendCodeResp implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long cdTime;

    @Nullable
    private String msg;

    @Nullable
    private Integer otpLength;

    public final long getCdTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1439364041") ? ((Long) iSurgeon.surgeon$dispatch("1439364041", new Object[]{this})).longValue() : this.cdTime;
    }

    @Nullable
    public final String getMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1785945030") ? (String) iSurgeon.surgeon$dispatch("-1785945030", new Object[]{this}) : this.msg;
    }

    @Nullable
    public final Integer getOtpLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-370351907") ? (Integer) iSurgeon.surgeon$dispatch("-370351907", new Object[]{this}) : this.otpLength;
    }

    public final void setCdTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1850192997")) {
            iSurgeon.surgeon$dispatch("-1850192997", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.cdTime = j10;
        }
    }

    public final void setMsg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888827004")) {
            iSurgeon.surgeon$dispatch("1888827004", new Object[]{this, str});
        } else {
            this.msg = str;
        }
    }

    public final void setOtpLength(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409616139")) {
            iSurgeon.surgeon$dispatch("-409616139", new Object[]{this, num});
        } else {
            this.otpLength = num;
        }
    }
}
