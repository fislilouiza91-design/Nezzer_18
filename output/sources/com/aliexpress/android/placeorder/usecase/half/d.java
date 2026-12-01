package com.aliexpress.android.placeorder.usecase.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap<String, String> f24818a = new LinkedHashMap<>();

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "335530741") ? (Map) iSurgeon.surgeon$dispatch("335530741", new Object[]{this}) : new LinkedHashMap(this.f24818a);
    }

    @NotNull
    public final LaunchDecision b(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997804661")) {
            return (LaunchDecision) iSurgeon.surgeon$dispatch("1997804661", new Object[]{this, Boolean.valueOf(z12)});
        }
        return z12 ? LaunchDecision.CONTINUE : LaunchDecision.NEED_LOGIN;
    }

    public final void c(@NotNull Map<String, String> extras) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1507513786")) {
            iSurgeon.surgeon$dispatch("-1507513786", new Object[]{this, extras});
            return;
        }
        kotlin.jvm.internal.i.f(extras, "extras");
        LinkedHashMap<String, String> linkedHashMap = this.f24818a;
        linkedHashMap.clear();
        linkedHashMap.putAll(extras);
    }
}
