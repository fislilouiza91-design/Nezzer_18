package com.ahe.jscore.sdk;

import com.ahe.jscore.jni.JSRuntime;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/ahe/jscore/sdk/AHEJSRuntimeCacheManager;", CodeInputView.EMPTY_TEXT, "<init>", "()V", CodeInputView.EMPTY_TEXT, "threadId", "Lcom/ahe/jscore/jni/JSRuntime;", "getRuntime", "(I)Lcom/ahe/jscore/jni/JSRuntime;", "runtime", "Lkotlin/l;", "clearRuntimeCache", "(Lcom/ahe/jscore/jni/JSRuntime;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "threadJSRuntimeCache", "Ljava/util/concurrent/ConcurrentHashMap;", "hybrid_engine_jscore_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEJSRuntimeCacheManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AHEJSRuntimeCacheManager INSTANCE = new AHEJSRuntimeCacheManager();

    @NotNull
    private static final ConcurrentHashMap<Integer, JSRuntime> threadJSRuntimeCache = new ConcurrentHashMap<>();

    private AHEJSRuntimeCacheManager() {
    }

    public final void clearRuntimeCache(@Nullable JSRuntime runtime) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2034611078")) {
            iSurgeon.surgeon$dispatch("-2034611078", new Object[]{this, runtime});
            return;
        }
        if (runtime == null) {
            return;
        }
        Integer key = null;
        for (Map.Entry<Integer, JSRuntime> entry : threadJSRuntimeCache.entrySet()) {
            if (i.a(entry.getValue(), runtime)) {
                key = entry.getKey();
            }
        }
        Integer num = key;
        if (num == null) {
            return;
        }
        threadJSRuntimeCache.remove(Integer.valueOf(num.intValue()));
    }

    @NotNull
    public final JSRuntime getRuntime(int threadId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "584664270")) {
            return (JSRuntime) iSurgeon.surgeon$dispatch("584664270", new Object[]{this, Integer.valueOf(threadId)});
        }
        ConcurrentHashMap<Integer, JSRuntime> concurrentHashMap = threadJSRuntimeCache;
        JSRuntime jSRuntime = concurrentHashMap.get(Integer.valueOf(threadId));
        if (jSRuntime != null) {
            return jSRuntime;
        }
        JSRuntime jSRuntime2 = new JSRuntime();
        concurrentHashMap.put(Integer.valueOf(threadId), jSRuntime2);
        return jSRuntime2;
    }
}
