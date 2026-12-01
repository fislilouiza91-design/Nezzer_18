package com.aliexpress.android.aeflash.health.tools;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.util.OrangeUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();
    public static final long b = OrangeUtils.hash(ne.a.c(com.aidc.immortal.a.a));

    public final boolean a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-937116327")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-937116327", new Object[]{this, 100, Integer.valueOf(i)})).booleanValue();
        }
        return b % ((long) 100) < ((long) i);
    }
}
