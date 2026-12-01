package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated(message = "useless")
@SourceDebugExtension({"SMAP\nUTUniqueTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UTUniqueTrackHelper.kt\ncom/lazada/msg/ui/util/UTUniqueTrackHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1855#2,2:40\n1855#2,2:42\n*S KotlinDebug\n*F\n+ 1 UTUniqueTrackHelper.kt\ncom/lazada/msg/ui/util/UTUniqueTrackHelper\n*L\n28#1:40,2\n33#1:42,2\n*E\n"})
public final class o0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap b = new LinkedHashMap();

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-304256824") ? (String) iSurgeon.surgeon$dispatch("-304256824", new Object[]{this}) : "Page_IM_ChatDetail";
    }

    public final void b(@NotNull String str, @NotNull n0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-375896747")) {
            iSurgeon.surgeon$dispatch("-375896747", new Object[]{this, str, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(str, "uniqueId");
        int i = cVar.b;
        if (i == 2201) {
            LinkedHashMap linkedHashMap = this.a;
            if (linkedHashMap.containsKey(str)) {
                return;
            }
            linkedHashMap.put(str, cVar);
            return;
        }
        if (i == 2101) {
            LinkedHashMap linkedHashMap2 = this.b;
            if (linkedHashMap2.containsKey(str)) {
                return;
            }
            linkedHashMap2.put(str, cVar);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "89471978")) {
            iSurgeon.surgeon$dispatch("89471978", new Object[]{this});
            return;
        }
        LinkedHashMap linkedHashMap = this.a;
        for (n0.c cVar : linkedHashMap.values()) {
            r0.d(cVar.a, cVar.c, cVar.d);
        }
        linkedHashMap.clear();
        for (n0.c cVar2 : this.b.values()) {
            r0.f(cVar2.a, cVar2.c, cVar2.d);
        }
    }
}
