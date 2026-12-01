package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap<String, String> a = new LinkedHashMap<>();

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "335530741") ? (Map) iSurgeon.surgeon$dispatch("335530741", new Object[]{this}) : new LinkedHashMap(this.a);
    }

    @NotNull
    public final LaunchDecision b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997804661")) {
            return (LaunchDecision) iSurgeon.surgeon$dispatch("1997804661", new Object[]{this, Boolean.valueOf(z)});
        }
        return z ? LaunchDecision.CONTINUE : LaunchDecision.NEED_LOGIN;
    }

    public final void c(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1507513786")) {
            iSurgeon.surgeon$dispatch("-1507513786", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "extras");
        LinkedHashMap<String, String> linkedHashMap = this.a;
        linkedHashMap.clear();
        linkedHashMap.putAll(map);
    }
}
