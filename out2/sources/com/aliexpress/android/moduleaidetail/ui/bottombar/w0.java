package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w0 implements f0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIDetailBottomBarHelper$tracker$1 a;

    public w0(@NotNull AIDetailBottomBarHelper$tracker$1 aIDetailBottomBarHelper$tracker$1) {
        this.a = aIDetailBottomBarHelper$tracker$1;
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.f0
    public final void a(@NotNull String str, @Nullable String str2, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952395651")) {
            iSurgeon.surgeon$dispatch("952395651", new Object[]{this, "Page_Detail", str, str2, map});
        } else {
            x0.a.a(str, str2, c(map));
        }
    }

    @Override // com.aliexpress.android.moduleaidetail.ui.bottombar.f0
    public final void b(@NotNull String str, @Nullable String str2, @NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1010434416")) {
            iSurgeon.surgeon$dispatch("-1010434416", new Object[]{this, "Page_Detail", str, str2, map});
        } else {
            x0.a.b(str, str2, c(map));
        }
    }

    public final Map<String, String> c(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2014549193")) {
            return (Map) iSurgeon.surgeon$dispatch("-2014549193", new Object[]{this, map});
        }
        HashMap map2 = new HashMap((Map) invoke());
        map2.putAll(map);
        return map2;
    }
}
