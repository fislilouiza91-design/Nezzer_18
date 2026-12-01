package com.aliexpress.alg.uniapi.subscribe.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.push.service.pojo.SubscribeConfig;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/alg/uniapi/subscribe/pojo/SubscribePushConfig;", InitSecurityBridge.BLANK_STRING, "()V", "context", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "getContext", "()Ljava/util/Map;", "setContext", "(Ljava/util/Map;)V", "subCode", "getSubCode", "()Ljava/lang/String;", "setSubCode", "(Ljava/lang/String;)V", "subGroupCode", "getSubGroupCode", "setSubGroupCode", "convertToPushConfigModel", "Lcom/aliexpress/module/push/service/pojo/SubscribeConfig;", "alg-uniapi_release"}, k = 1, mv = {1, 4, 2})
public final class SubscribePushConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Map<String, String> context;

    @Nullable
    private String subCode;

    @Nullable
    private String subGroupCode;

    @NotNull
    public final SubscribeConfig convertToPushConfigModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2085479671")) {
            return (SubscribeConfig) iSurgeon.surgeon$dispatch("2085479671", new Object[]{this});
        }
        SubscribeConfig subscribeConfig = new SubscribeConfig();
        subscribeConfig.setSubCode(this.subCode);
        subscribeConfig.setSubGroupCode(this.subGroupCode);
        subscribeConfig.setContext(this.context);
        return subscribeConfig;
    }

    @Nullable
    public final Map<String, String> getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1042883") ? (Map) iSurgeon.surgeon$dispatch("-1042883", new Object[]{this}) : this.context;
    }

    @Nullable
    public final String getSubCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2010045642") ? (String) iSurgeon.surgeon$dispatch("-2010045642", new Object[]{this}) : this.subCode;
    }

    @Nullable
    public final String getSubGroupCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "185272217") ? (String) iSurgeon.surgeon$dispatch("185272217", new Object[]{this}) : this.subGroupCode;
    }

    public final void setContext(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1067495665")) {
            iSurgeon.surgeon$dispatch("1067495665", new Object[]{this, map});
        } else {
            this.context = map;
        }
    }

    public final void setSubCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "496840960")) {
            iSurgeon.surgeon$dispatch("496840960", new Object[]{this, str});
        } else {
            this.subCode = str;
        }
    }

    public final void setSubGroupCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846352485")) {
            iSurgeon.surgeon$dispatch("1846352485", new Object[]{this, str});
        } else {
            this.subGroupCode = str;
        }
    }
}
