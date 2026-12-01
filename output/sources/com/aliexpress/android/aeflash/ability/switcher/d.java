package com.aliexpress.android.aeflash.ability.switcher;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f17359a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final HashMap<String, String> f17360b;

    static {
        HashMap<String, String> map = new HashMap<>();
        f17360b = map;
        map.put("enableSREFlash", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        map.put("enablePageMonitor", "false");
        map.put("enableSafeMode", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        map.put("enableUiAnalyzer", "false");
        map.put("enablePatrons", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        map.put("enableNetworkInfoCollector", "false");
        map.put("enableActivityInfoCollector", "false");
        map.put("enableSystemInfoCollector", "false");
        e.f17641a.a("SwitcherOrange", "init");
    }

    @NotNull
    public final String a(@NotNull String key, @NotNull String defaultValue) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141543483")) {
            return (String) iSurgeon.surgeon$dispatch("-141543483", new Object[]{this, "ae_sre_switcher", key, defaultValue});
        }
        i.f(key, "key");
        i.f(defaultValue, "defaultValue");
        String str = f17360b.get(key);
        return str == null ? defaultValue : str;
    }
}
