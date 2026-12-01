package com.aliexpress.module.windvane.plugin.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.push.service.pojo.SubscribeConfig;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/aliexpress/module/windvane/plugin/pojo/SubscribePushConfig;", "", "()V", "context", "", "", "getContext", "()Ljava/util/Map;", "setContext", "(Ljava/util/Map;)V", "subCode", "getSubCode", "()Ljava/lang/String;", "setSubCode", "(Ljava/lang/String;)V", "subGroupCode", "getSubGroupCode", "setSubGroupCode", "convertToPushConfigModel", "Lcom/aliexpress/module/push/service/pojo/SubscribeConfig;", "module-windvane_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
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
        if (InstrumentAPI.support(iSurgeon, "872893780")) {
            return (SubscribeConfig) iSurgeon.surgeon$dispatch("872893780", new Object[]{this});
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
        return InstrumentAPI.support(iSurgeon, "1688680858") ? (Map) iSurgeon.surgeon$dispatch("1688680858", new Object[]{this}) : this.context;
    }

    @Nullable
    public final String getSubCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-466786631") ? (String) iSurgeon.surgeon$dispatch("-466786631", new Object[]{this}) : this.subCode;
    }

    @Nullable
    public final String getSubGroupCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "13336054") ? (String) iSurgeon.surgeon$dispatch("13336054", new Object[]{this}) : this.subGroupCode;
    }

    public final void setContext(@Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1909324084")) {
            iSurgeon.surgeon$dispatch("1909324084", new Object[]{this, map});
        } else {
            this.context = map;
        }
    }

    public final void setSubCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093230045")) {
            iSurgeon.surgeon$dispatch("1093230045", new Object[]{this, str});
        } else {
            this.subCode = str;
        }
    }

    public final void setSubGroupCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811298728")) {
            iSurgeon.surgeon$dispatch("811298728", new Object[]{this, str});
        } else {
            this.subGroupCode = str;
        }
    }
}
