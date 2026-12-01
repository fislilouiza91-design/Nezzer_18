package com.alibaba.aliexpress.gundam.ocean.netscene;

import android.os.Handler;
import aq0.a0;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class e<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String bizId;
    private long cacheTTL = 0;
    private String customUrl = null;
    private a dataVerifier;
    private boolean enableCookie;
    private boolean enableThreadSwitchOpt;
    private boolean enableZstd;
    private String reqId;
    private int requestCallbackTimeout;
    private int retryInterval;
    public final b rr;
    private boolean securitySignDegraded;
    private Handler threadSwitchOptCustomHandler;

    public e() {
        b bVar = new b();
        c cVar = new c();
        cVar.f7838a = new HashMap<>();
        cVar.f7839b = null;
        bVar.f7836a = cVar;
        d dVar = new d();
        dVar.f7840a = null;
        dVar.f7841b = null;
        dVar.f7842c = null;
        dVar.f7843d = null;
        bVar.f7837b = dVar;
        this.rr = bVar;
        this.enableCookie = true;
        this.enableThreadSwitchOpt = false;
        this.retryInterval = 0;
    }

    @Deprecated
    public void enableZstd(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569666381")) {
            iSurgeon.surgeon$dispatch("1569666381", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.enableZstd = z10;
        }
    }

    public abstract String getApiName();

    public abstract String getApiVersion();

    public String getBizId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "565751781") ? (String) iSurgeon.surgeon$dispatch("565751781", new Object[]{this}) : this.bizId;
    }

    public long getCacheTTL() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "868794539") ? ((Long) iSurgeon.surgeon$dispatch("868794539", new Object[]{this})).longValue() : this.cacheTTL;
    }

    public String getCustomUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1076394859") ? (String) iSurgeon.surgeon$dispatch("-1076394859", new Object[]{this}) : this.customUrl;
    }

    public a getDataVerifier() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1983323412") ? (a) iSurgeon.surgeon$dispatch("-1983323412", new Object[]{this}) : this.dataVerifier;
    }

    public abstract Class<T> getEntityClass();

    public ec.g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-787653271")) {
            return (ec.g) iSurgeon.surgeon$dispatch("-787653271", new Object[]{this});
        }
        return null;
    }

    public String getLogReqId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "529469364") ? (String) iSurgeon.surgeon$dispatch("529469364", new Object[]{this}) : a0.b(new StringBuilder("[reqID:"), this.reqId, "] ");
    }

    public abstract String getNetType();

    public String getReqId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-654778064") ? (String) iSurgeon.surgeon$dispatch("-654778064", new Object[]{this}) : this.reqId;
    }

    public int getRequestCallbackTimeout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-971858681") ? ((Integer) iSurgeon.surgeon$dispatch("-971858681", new Object[]{this})).intValue() : this.requestCallbackTimeout;
    }

    public abstract T getResponse() throws GdmBaseException;

    public abstract Class<?> getResultType();

    public int getRetryInterval() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-194068561") ? ((Integer) iSurgeon.surgeon$dispatch("-194068561", new Object[]{this})).intValue() : this.retryInterval;
    }

    public Handler getThreadSwitchOptCustomHandler() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "530588873") ? (Handler) iSurgeon.surgeon$dispatch("530588873", new Object[]{this}) : this.threadSwitchOptCustomHandler;
    }

    public abstract String getUrl();

    public boolean isEnableCookie() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1333115706") ? ((Boolean) iSurgeon.surgeon$dispatch("-1333115706", new Object[]{this})).booleanValue() : this.enableCookie;
    }

    public boolean isEnableThreadSwitchOpt() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2124774317") ? ((Boolean) iSurgeon.surgeon$dispatch("-2124774317", new Object[]{this})).booleanValue() : this.enableThreadSwitchOpt;
    }

    @Deprecated
    public boolean isEnableZstd() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1521313311") ? ((Boolean) iSurgeon.surgeon$dispatch("-1521313311", new Object[]{this})).booleanValue() : this.enableZstd;
    }

    public boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1219421530")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1219421530", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean isNeedHandleComException() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1725848031")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1725848031", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean isNeedSignature() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654532995")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("654532995", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208519920")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("208519920", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean isSecuritySignDegraded() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "62744738") ? ((Boolean) iSurgeon.surgeon$dispatch("62744738", new Object[]{this})).booleanValue() : this.securitySignDegraded;
    }

    public abstract T parseResponse(ec.f fVar) throws GdmBaseException;

    public abstract T parseResponse(String str) throws GdmBaseException;

    public final void putRequest(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1760520327")) {
            iSurgeon.surgeon$dispatch("1760520327", new Object[]{this, str, str2});
        } else {
            this.rr.f7836a.f(str, str2);
        }
    }

    public final void removeRequest(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-666392010")) {
            iSurgeon.surgeon$dispatch("-666392010", new Object[]{this, str});
        } else {
            this.rr.f7836a.g(str);
        }
    }

    public abstract T request() throws GdmBaseException;

    public void securitySignDegraded(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "926765868")) {
            iSurgeon.surgeon$dispatch("926765868", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.securitySignDegraded = z10;
        }
    }

    public void setBizId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445163727")) {
            iSurgeon.surgeon$dispatch("-1445163727", new Object[]{this, str});
        } else {
            this.bizId = str;
        }
    }

    public void setCacheTTL(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073610233")) {
            iSurgeon.surgeon$dispatch("2073610233", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.cacheTTL = j10;
        }
    }

    public void setCustomUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973707135")) {
            iSurgeon.surgeon$dispatch("-973707135", new Object[]{this, str});
        } else {
            this.customUrl = str;
        }
    }

    public void setDataVerifier(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548002900")) {
            iSurgeon.surgeon$dispatch("-1548002900", new Object[]{this, aVar});
        } else {
            this.dataVerifier = aVar;
        }
    }

    public void setEnableCookie(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516996166")) {
            iSurgeon.surgeon$dispatch("516996166", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.enableCookie = z10;
        }
    }

    public void setEnableThreadSwitchOpt(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-234851087")) {
            iSurgeon.surgeon$dispatch("-234851087", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.enableThreadSwitchOpt = z10;
        }
    }

    public void setReqId(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626883258")) {
            iSurgeon.surgeon$dispatch("-626883258", new Object[]{this, str});
        } else {
            this.reqId = str;
        }
    }

    public void setRequestCallbackTimeout(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-335532421")) {
            iSurgeon.surgeon$dispatch("-335532421", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.requestCallbackTimeout = i10;
        }
    }

    public void setRetryInterval(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1962915643")) {
            iSurgeon.surgeon$dispatch("1962915643", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.retryInterval = i10;
        }
    }

    public void setThreadSwitchOptCustomHandler(Handler handler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13543681")) {
            iSurgeon.surgeon$dispatch("13543681", new Object[]{this, handler});
        } else {
            this.threadSwitchOptCustomHandler = handler;
        }
    }
}
