package vp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nBridgeHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeHolder.kt\ncom/aliexpress/adc/bridge/BridgeHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1855#2,2:31\n*S KotlinDebug\n*F\n+ 1 BridgeHolder.kt\ncom/aliexpress/adc/bridge/BridgeHolder\n*L\n25#1:31,2\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<String, com.aliexpress.adc.bridge.handlers.c> a = new ConcurrentHashMap<>();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1231836809")) {
            iSurgeon.surgeon$dispatch("1231836809", new Object[]{this});
            return;
        }
        ConcurrentHashMap<String, com.aliexpress.adc.bridge.handlers.c> concurrentHashMap = this.a;
        Collection<com.aliexpress.adc.bridge.handlers.c> collectionValues = concurrentHashMap.values();
        i.e(collectionValues, "handlerMap.values");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((com.aliexpress.adc.bridge.handlers.c) it.next()).destroy();
        }
        concurrentHashMap.clear();
    }

    @Nullable
    public final com.aliexpress.adc.bridge.handlers.c b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1652172008")) {
            return (com.aliexpress.adc.bridge.handlers.c) iSurgeon.surgeon$dispatch("-1652172008", new Object[]{this, str});
        }
        i.f(str, "name");
        return this.a.get(str);
    }

    public final void c(@NotNull String str, @NotNull com.aliexpress.adc.bridge.handlers.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2060532259")) {
            iSurgeon.surgeon$dispatch("-2060532259", new Object[]{this, str, cVar});
            return;
        }
        i.f(str, "name");
        i.f(cVar, "handler");
        this.a.put(str, cVar);
    }
}
