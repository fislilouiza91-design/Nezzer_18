package com.aliexpress.android.aesearch.common.searchbar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(@NotNull String str, @NotNull String str2, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800303647")) {
            iSurgeon.surgeon$dispatch("1800303647", new Object[]{this, str, str2, map});
        } else {
            i.f(str, "pageName");
            ke.i.F(str, str2, map);
        }
    }

    public final void b(@NotNull String str, @NotNull String str2, @Nullable LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-537487291")) {
            iSurgeon.surgeon$dispatch("-537487291", new Object[]{this, str, str2, linkedHashMap});
        } else {
            i.f(str, "pageName");
            ke.i.f(str, str2, linkedHashMap);
        }
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1618837086")) {
            iSurgeon.surgeon$dispatch("-1618837086", new Object[]{this, str});
            return;
        }
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.updateNextPageUtparam(str);
        }
    }
}
