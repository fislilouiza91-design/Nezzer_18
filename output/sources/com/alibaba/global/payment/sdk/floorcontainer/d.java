package com.alibaba.global.payment.sdk.floorcontainer;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nDMDataContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DMDataContext.kt\ncom/alibaba/global/payment/sdk/floorcontainer/InputFloorCacheManager\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,62:1\n361#2,7:63\n215#3,2:70\n*S KotlinDebug\n*F\n+ 1 DMDataContext.kt\ncom/alibaba/global/payment/sdk/floorcontainer/InputFloorCacheManager\n*L\n17#1:63,7\n28#1:70,2\n*E\n"})
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f13173a = new LinkedHashMap();

    @NotNull
    public final Map<String, Map<String, Object>> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-498364382") ? (Map) iSurgeon.surgeon$dispatch("-498364382", new Object[]{this}) : i0.q(this.f13173a);
    }

    @NotNull
    public final Map<String, Object> b(@NotNull String floorId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "347454627")) {
            return (Map) iSurgeon.surgeon$dispatch("347454627", new Object[]{this, floorId});
        }
        i.f(floorId, "floorId");
        LinkedHashMap linkedHashMap = this.f13173a;
        Object linkedHashMap2 = linkedHashMap.get(floorId);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(floorId, linkedHashMap2);
        }
        return (Map) linkedHashMap2;
    }

    public final void c(@NotNull Map<String, ? extends Map<String, ? extends Object>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170588489")) {
            iSurgeon.surgeon$dispatch("170588489", new Object[]{this, map});
            return;
        }
        for (Map.Entry<String, ? extends Map<String, ? extends Object>> entry : map.entrySet()) {
            b(entry.getKey()).putAll(entry.getValue());
        }
    }
}
