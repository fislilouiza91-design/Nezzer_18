package com.aliexpress.module.coinsdk.service.account;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class CoinGrantResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String errorCode;
    private final String requestId;
    private final CoinGrantStatus status;

    public CoinGrantResult(@NonNull CoinGrantStatus coinGrantStatus, @Nullable String str, @Nullable String str2) {
        this.status = coinGrantStatus == null ? CoinGrantStatus.FAILED : coinGrantStatus;
        this.errorCode = str;
        this.requestId = str2;
    }

    @Nullable
    public String getErrorCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1770999953") ? (String) iSurgeon.surgeon$dispatch("1770999953", new Object[]{this}) : this.errorCode;
    }

    @Nullable
    public String getRequestId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-639457274") ? (String) iSurgeon.surgeon$dispatch("-639457274", new Object[]{this}) : this.requestId;
    }

    @NonNull
    public CoinGrantStatus getStatus() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1212163554") ? (CoinGrantStatus) iSurgeon.surgeon$dispatch("-1212163554", new Object[]{this}) : this.status;
    }
}
