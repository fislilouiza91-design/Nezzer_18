package com.aliexpress.android.moduleaidetail.ui.bottombar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final u f21210a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f21211b;

    public final void a(@NotNull kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632884499")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-632884499", new Object[]{this, aVar})).getClass();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f21211b <= 300) {
            return;
        }
        aVar.invoke();
        f21211b = jCurrentTimeMillis;
    }
}
