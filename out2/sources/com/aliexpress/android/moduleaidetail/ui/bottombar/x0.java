package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x0 implements f0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final x0 a = new x0();

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.f0
    public final void a(@NotNull String str, @Nullable String str2, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767278397")) {
            iSurgeon.surgeon$dispatch("767278397", new Object[]{this, "Page_Detail", str, str2, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        if (str2 != null) {
            ke.i.E("Page_Detail", str, str2, linkedHashMap);
        } else {
            ke.i.F("Page_Detail", str, linkedHashMap);
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.f0
    public final void b(@NotNull String str, @Nullable String str2, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1100540266")) {
            iSurgeon.surgeon$dispatch("-1100540266", new Object[]{this, "Page_Detail", str, str2, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "params");
        if (x50.a.a.b()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            if (str2 != null) {
                ke.i.e("Page_Detail", str, str2, linkedHashMap);
            } else {
                ke.i.f("Page_Detail", str, linkedHashMap);
            }
        }
    }
}
