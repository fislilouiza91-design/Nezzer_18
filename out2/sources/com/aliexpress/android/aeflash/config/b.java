package com.aliexpress.android.aeflash.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.e;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements OConfigListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onConfigUpdate(@Nullable String str, @Nullable Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466495128")) {
            iSurgeon.surgeon$dispatch("466495128", new Object[]{this, str, map});
            return;
        }
        String customConfig = OrangeConfig.getInstance().getCustomConfig("ae_sre_monitor_config", (String) null);
        e eVar = e.a;
        c cVar = c.a;
        eVar.a("SREMonitorConfigUtils", i.l(customConfig, "configs is "));
        if (customConfig == null || customConfig.length() == 0) {
            return;
        }
        try {
            Object object = JSON.parseObject(customConfig, bv.a.class);
            i.e(object, "parseObject(configs, SREMonitorConfig::class.java)");
            c.b = (bv.a) object;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
