package com.alibaba.sky.auth.user.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AuthInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String accessToken;
    public long accessTokenTimeout;
    public String accountId;
    public String aliId;
    public long authorizedTimeLocal;
    public String refreshToken;

    public AuthInfo(String str, long j12, String str2, long j13) {
        this.accessToken = str;
        this.accessTokenTimeout = j12;
        this.refreshToken = str2;
        this.authorizedTimeLocal = j13;
    }

    public String getAccessToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-664999022") ? (String) iSurgeon.surgeon$dispatch("-664999022", new Object[]{this}) : this.accessToken;
    }

    public long getAccessTokenTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1891157745") ? ((Long) iSurgeon.surgeon$dispatch("-1891157745", new Object[]{this})).longValue() : this.accessTokenTimeout;
    }

    public String getAccountId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1522002373") ? (String) iSurgeon.surgeon$dispatch("1522002373", new Object[]{this}) : this.accountId;
    }

    public String getAliId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-167118986") ? (String) iSurgeon.surgeon$dispatch("-167118986", new Object[]{this}) : this.aliId;
    }

    public long getAuthorizedTimeLocal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "552983476") ? ((Long) iSurgeon.surgeon$dispatch("552983476", new Object[]{this})).longValue() : this.authorizedTimeLocal;
    }

    public String getRefreshToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1438684567") ? (String) iSurgeon.surgeon$dispatch("1438684567", new Object[]{this}) : this.refreshToken;
    }

    public void setAccessToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1440084444")) {
            iSurgeon.surgeon$dispatch("-1440084444", new Object[]{this, str});
        } else {
            this.accessToken = str;
        }
    }

    public void setAccessTokenTimeout(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1947992811")) {
            iSurgeon.surgeon$dispatch("-1947992811", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.accessTokenTimeout = j12;
        }
    }

    public void setAccountId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2027771567")) {
            iSurgeon.surgeon$dispatch("-2027771567", new Object[]{this, str});
        } else {
            this.accountId = str;
        }
    }

    public void setAliId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605646272")) {
            iSurgeon.surgeon$dispatch("1605646272", new Object[]{this, str});
        } else {
            this.aliId = str;
        }
    }

    public void setAuthorizedTimeLocal(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334887032")) {
            iSurgeon.surgeon$dispatch("334887032", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.authorizedTimeLocal = j12;
        }
    }

    public void setRefreshToken(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047429671")) {
            iSurgeon.surgeon$dispatch("2047429671", new Object[]{this, str});
        } else {
            this.refreshToken = str;
        }
    }
}
