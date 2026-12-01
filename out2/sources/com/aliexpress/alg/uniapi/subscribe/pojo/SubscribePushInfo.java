package com.aliexpress.alg.uniapi.subscribe.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/alg/uniapi/subscribe/pojo/SubscribePushInfo;", InitSecurityBridge.BLANK_STRING, "()V", "subscribeConfig", "Lcom/aliexpress/alg/uniapi/subscribe/pojo/SubscribePushConfig;", "getSubscribeConfig", "()Lcom/aliexpress/alg/uniapi/subscribe/pojo/SubscribePushConfig;", "setSubscribeConfig", "(Lcom/aliexpress/alg/uniapi/subscribe/pojo/SubscribePushConfig;)V", "uiConfig", "Lcom/aliexpress/alg/uniapi/subscribe/pojo/SubscribePushUiConfig;", "getUiConfig", "()Lcom/aliexpress/alg/uniapi/subscribe/pojo/SubscribePushUiConfig;", "setUiConfig", "(Lcom/aliexpress/alg/uniapi/subscribe/pojo/SubscribePushUiConfig;)V", "alg-uniapi_release"}, k = 1, mv = {1, 4, 2})
public final class SubscribePushInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private SubscribePushConfig subscribeConfig;

    @Nullable
    private SubscribePushUiConfig uiConfig;

    @Nullable
    public final SubscribePushConfig getSubscribeConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "320821443") ? (SubscribePushConfig) iSurgeon.surgeon$dispatch("320821443", new Object[]{this}) : this.subscribeConfig;
    }

    @Nullable
    public final SubscribePushUiConfig getUiConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1653053445") ? (SubscribePushUiConfig) iSurgeon.surgeon$dispatch("1653053445", new Object[]{this}) : this.uiConfig;
    }

    public final void setSubscribeConfig(@Nullable SubscribePushConfig subscribePushConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056657705")) {
            iSurgeon.surgeon$dispatch("-1056657705", new Object[]{this, subscribePushConfig});
        } else {
            this.subscribeConfig = subscribePushConfig;
        }
    }

    public final void setUiConfig(@Nullable SubscribePushUiConfig subscribePushUiConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "586209173")) {
            iSurgeon.surgeon$dispatch("586209173", new Object[]{this, subscribePushUiConfig});
        } else {
            this.uiConfig = subscribePushUiConfig;
        }
    }
}
