package com.aliexpress.android.aeflash.ability.switcher;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final HashMap<String, String> b;

    static {
        HashMap<String, String> map = new HashMap<>();
        b = map;
        map.put("enableSREFlash", "true");
        map.put("enablePageMonitor", "false");
        map.put("enableSafeMode", "true");
        map.put("enableUiAnalyzer", "false");
        map.put("enablePatrons", "true");
        map.put("enableNetworkInfoCollector", "false");
        map.put("enableActivityInfoCollector", "false");
        map.put("enableSystemInfoCollector", "false");
        e.a.a("SwitcherOrange", "init");
    }

    @NotNull
    public final String a(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141543483")) {
            return (String) iSurgeon.surgeon$dispatch("-141543483", new Object[]{this, "ae_sre_switcher", str, str2});
        }
        i.f(str, "key");
        i.f(str2, "defaultValue");
        String str3 = b.get(str);
        return str3 == null ? str2 : str3;
    }
}
