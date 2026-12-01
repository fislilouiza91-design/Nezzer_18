package com.aliexpress.module.push.service.subscribe;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/module/push/service/subscribe/SubscribeCallbackHolder;", "", "<init>", "()V", "", "key", "Lcom/aliexpress/module/push/service/subscribe/CallbackHolder;", "holder", "Lkotlin/l;", "putHolder", "(Ljava/lang/String;Lcom/aliexpress/module/push/service/subscribe/CallbackHolder;)V", "getAndRemove", "(Ljava/lang/String;)Lcom/aliexpress/module/push/service/subscribe/CallbackHolder;", "", "holderMap", "Ljava/util/Map;", "module-push_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SubscribeCallbackHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final SubscribeCallbackHolder INSTANCE = new SubscribeCallbackHolder();

    @NotNull
    private static final Map<String, CallbackHolder> holderMap = new LinkedHashMap();

    private SubscribeCallbackHolder() {
    }

    @Nullable
    public final CallbackHolder getAndRemove(@NotNull String key) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1005023316")) {
            return (CallbackHolder) iSurgeon.surgeon$dispatch("-1005023316", new Object[]{this, key});
        }
        i.f(key, "key");
        return holderMap.get(key);
    }

    public final void putHolder(@NotNull String key, @NotNull CallbackHolder holder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278570210")) {
            iSurgeon.surgeon$dispatch("-278570210", new Object[]{this, key, holder});
            return;
        }
        i.f(key, "key");
        i.f(holder, "holder");
        holderMap.put(key, holder);
    }
}
