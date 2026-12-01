package com.aliexpress.android.moduleaisku.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();
    public static long b;

    public final void a(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1679854068")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1679854068", new Object[]{this, aVar})).getClass();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - b <= 300) {
            return;
        }
        aVar.invoke();
        b = jCurrentTimeMillis;
    }
}
