package com.aliexpress.adc.sdk.monitor;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/adc/sdk/monitor/ErrorInfo;", "Ljava/io/Serializable;", InitSecurityBridge.BLANK_STRING, "subCode", InitSecurityBridge.BLANK_STRING, "message", "<init>", "(ILjava/lang/String;)V", "code", "(IILjava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "isFatalError", "()Z", "I", "getCode", "()I", "setCode", "(I)V", "getSubCode", "setSubCode", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "Companion", "a", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ErrorInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int SUB_CODE_BASE = 1000000;
    private int code;

    @NotNull
    private String message;
    private int subCode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorInfo(int i, @NotNull String str) {
        this(i / SUB_CODE_BASE, i, str);
        i.f(str, "message");
    }

    public final int getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "840785447") ? ((Integer) iSurgeon.surgeon$dispatch("840785447", new Object[]{this})).intValue() : this.code;
    }

    @NotNull
    public final String getMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1231045090") ? (String) iSurgeon.surgeon$dispatch("-1231045090", new Object[]{this}) : this.message;
    }

    public final int getSubCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1272964271") ? ((Integer) iSurgeon.surgeon$dispatch("1272964271", new Object[]{this})).intValue() : this.subCode;
    }

    @JSONField(serialize = false)
    public final boolean isFatalError() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1692208695")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1692208695", new Object[]{this})).booleanValue();
        }
        int i = this.code;
        return (i >= 1 && i < 4) || WhiteDetectConfig.d.Y(this.subCode);
    }

    public final void setCode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205995099")) {
            iSurgeon.surgeon$dispatch("205995099", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.code = i;
        }
    }

    public final void setMessage(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123945704")) {
            iSurgeon.surgeon$dispatch("-1123945704", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.message = str;
        }
    }

    public final void setSubCode(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-964519621")) {
            iSurgeon.surgeon$dispatch("-964519621", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.subCode = i;
        }
    }

    public ErrorInfo(int i, int i2, @NotNull String str) {
        i.f(str, "message");
        this.code = i;
        this.subCode = i2;
        this.message = str;
    }
}
