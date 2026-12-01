package com.taobao.message.kit.exception;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ApiException extends IOException {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String code;

    @Nullable
    private String customMessage;

    @Nullable
    public final transient Object extra;
    private final int httpCode;

    public ApiException(@Nullable String str, @Nullable String str2) {
        this(str, str2, (Object) null);
    }

    @Nullable
    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-287786377") ? (String) iSurgeon.surgeon$dispatch("-287786377", new Object[]{this}) : this.code;
    }

    @Nullable
    public Object getExtra() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1988143858") ? iSurgeon.surgeon$dispatch("-1988143858", new Object[]{this}) : this.extra;
    }

    public int getHttpCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-338992364") ? ((Integer) iSurgeon.surgeon$dispatch("-338992364", new Object[]{this})).intValue() : this.httpCode;
    }

    @Override // java.lang.Throwable
    @Nullable
    public String getMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1666996403")) {
            return (String) iSurgeon.surgeon$dispatch("1666996403", new Object[]{this});
        }
        String str = this.customMessage;
        return (str == null || str.isEmpty()) ? super.getMessage() : this.customMessage;
    }

    @Nullable
    public String getSuperMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1707667478") ? (String) iSurgeon.surgeon$dispatch("1707667478", new Object[]{this}) : super.getMessage();
    }

    public void setCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624199865")) {
            iSurgeon.surgeon$dispatch("-624199865", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setCustomMessage(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851138804")) {
            iSurgeon.surgeon$dispatch("1851138804", new Object[]{this, str});
        } else {
            this.customMessage = str;
        }
    }

    public ApiException(@Nullable String str, @Nullable String str2, @Nullable Object obj) {
        this(2000, str, str2, obj);
    }

    public ApiException(@Nullable String str, @Nullable String str2, @Nullable Throwable th2) {
        this(str, str2, (Object) null, th2);
    }

    public ApiException(@Nullable String str, @Nullable String str2, @Nullable Object obj, @Nullable Throwable th2) {
        this(2000, str, str2, obj, th2);
    }

    public ApiException(int i12, @Nullable String str, @Nullable String str2) {
        this(i12, str, str2, (Object) null);
    }

    public ApiException(int i12, @Nullable String str, @Nullable String str2, @Nullable Object obj) {
        super(str2);
        this.httpCode = i12;
        this.code = str;
        this.extra = obj;
    }

    public ApiException(int i12, @Nullable String str, @Nullable String str2, @Nullable Throwable th2) {
        this(i12, str, str2, null, th2);
    }

    public ApiException(int i12, @Nullable String str, @Nullable String str2, @Nullable Object obj, @Nullable Throwable th2) {
        super(str2, th2);
        this.httpCode = i12;
        this.code = str;
        this.extra = obj;
    }
}
