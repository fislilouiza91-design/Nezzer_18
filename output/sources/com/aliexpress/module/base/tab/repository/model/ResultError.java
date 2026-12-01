package com.aliexpress.module.base.tab.repository.model;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/aliexpress/module/base/tab/repository/model/ResultError;", "", "errorCode", "", "message", "", "(ILjava/lang/String;)V", "getErrorCode", "()I", "getMessage", "()Ljava/lang/String;", "toString", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public final class ResultError {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final int errorCode;

    @NotNull
    private final String message;

    public ResultError(int i12, @NotNull String message) {
        i.f(message, "message");
        this.errorCode = i12;
        this.message = message;
    }

    public final int getErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1410732915") ? ((Integer) iSurgeon.surgeon$dispatch("1410732915", new Object[]{this})).intValue() : this.errorCode;
    }

    @NotNull
    public final String getMessage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-349297646") ? (String) iSurgeon.surgeon$dispatch("-349297646", new Object[]{this}) : this.message;
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1064543405")) {
            return (String) iSurgeon.surgeon$dispatch("1064543405", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ResultError(errorCode=");
        sb2.append(this.errorCode);
        sb2.append(", message='");
        return a0.b(sb2, this.message, "')");
    }
}
