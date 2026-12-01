package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/SmsResp;", "Ljava/io/Serializable;", "()V", "cdTime", "", "getCdTime", "()J", "setCdTime", "(J)V", "msg", "", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "otpLength", "", "getOtpLength", "()Ljava/lang/Integer;", "setOtpLength", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "sessionId", "getSessionId", "setSessionId", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SmsResp implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private long cdTime;

    @Nullable
    private String msg;

    @Nullable
    private Integer otpLength;

    @Nullable
    private String sessionId;

    public final long getCdTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-733068321") ? ((Long) iSurgeon.surgeon$dispatch("-733068321", new Object[]{this})).longValue() : this.cdTime;
    }

    @Nullable
    public final String getMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1021253072") ? (String) iSurgeon.surgeon$dispatch("1021253072", new Object[]{this}) : this.msg;
    }

    @Nullable
    public final Integer getOtpLength() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "85564039") ? (Integer) iSurgeon.surgeon$dispatch("85564039", new Object[]{this}) : this.otpLength;
    }

    @Nullable
    public final String getSessionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-925380192") ? (String) iSurgeon.surgeon$dispatch("-925380192", new Object[]{this}) : this.sessionId;
    }

    public final void setCdTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476119483")) {
            iSurgeon.surgeon$dispatch("-476119483", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.cdTime = j12;
        }
    }

    public final void setMsg(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282345050")) {
            iSurgeon.surgeon$dispatch("-1282345050", new Object[]{this, str});
        } else {
            this.msg = str;
        }
    }

    public final void setOtpLength(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838876299")) {
            iSurgeon.surgeon$dispatch("838876299", new Object[]{this, num});
        } else {
            this.otpLength = num;
        }
    }

    public final void setSessionId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-587219754")) {
            iSurgeon.surgeon$dispatch("-587219754", new Object[]{this, str});
        } else {
            this.sessionId = str;
        }
    }
}
