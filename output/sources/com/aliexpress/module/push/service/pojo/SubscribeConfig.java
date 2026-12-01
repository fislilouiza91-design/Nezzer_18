package com.aliexpress.module.push.service.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/module/push/service/pojo/SubscribeConfig;", "Ljava/io/Serializable;", "()V", "context", "", "", "getContext", "()Ljava/util/Map;", "setContext", "(Ljava/util/Map;)V", "subCode", "getSubCode", "()Ljava/lang/String;", "setSubCode", "(Ljava/lang/String;)V", "subGroupCode", "getSubGroupCode", "setSubGroupCode", "module-push-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SubscribeConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Map<String, String> context;

    @Nullable
    private String subCode;

    @Nullable
    private String subGroupCode;

    @Nullable
    public final Map<String, String> getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-925941820") ? (Map) iSurgeon.surgeon$dispatch("-925941820", new Object[]{this}) : this.context;
    }

    @Nullable
    public final String getSubCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "835893327") ? (String) iSurgeon.surgeon$dispatch("835893327", new Object[]{this}) : this.subCode;
    }

    @Nullable
    public final String getSubGroupCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1429751264") ? (String) iSurgeon.surgeon$dispatch("-1429751264", new Object[]{this}) : this.subGroupCode;
    }

    public final void setContext(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834567606")) {
            iSurgeon.surgeon$dispatch("-1834567606", new Object[]{this, map});
        } else {
            this.context = map;
        }
    }

    public final void setSubCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1473364217")) {
            iSurgeon.surgeon$dispatch("-1473364217", new Object[]{this, str});
        } else {
            this.subCode = str;
        }
    }

    public final void setSubGroupCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-974735170")) {
            iSurgeon.surgeon$dispatch("-974735170", new Object[]{this, str});
        } else {
            this.subGroupCode = str;
        }
    }
}
