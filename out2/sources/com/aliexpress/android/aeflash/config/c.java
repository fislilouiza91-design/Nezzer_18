package com.aliexpress.android.aeflash.config;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a;

    @NotNull
    public static bv.a b;

    static {
        c cVar = new c();
        a = cVar;
        b = new bv.a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-570612768")) {
            iSurgeon.surgeon$dispatch("-570612768", new Object[]{cVar});
        } else {
            OrangeConfig.getInstance().getCustomConfig("ae_sre_monitor_config", (String) null);
            OrangeConfig.getInstance().registerListener(new String[]{"ae_sre_monitor_config"}, new b(), true);
        }
    }

    @Nullable
    public final bv.a.C0008a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1292335718")) {
            return (bv.a.C0008a) iSurgeon.surgeon$dispatch("1292335718", new Object[]{this});
        }
        bv.a.b bVarA = b.a();
        if (bVarA == null) {
            return null;
        }
        return bVarA.a();
    }
}
