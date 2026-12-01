package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final u a = new u();
    public static long b;

    public final void a(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632884499")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-632884499", new Object[]{this, aVar})).getClass();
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
