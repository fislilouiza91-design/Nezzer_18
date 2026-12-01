package com.alibaba.aliexpress.gundam.ocean;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.TimerTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends TimerTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f7791a;

    public g(Context context) {
        this.f7791a = context;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912643248")) {
            iSurgeon.surgeon$dispatch("-1912643248", new Object[]{this});
            return;
        }
        try {
            l.e("GdmSecurityGuardUtil", "fillQueue Start", new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            h.a(this.f7791a);
            l.e("GdmSecurityGuardUtil", "fillQueue end " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, queue.size " + h.f7794c.size(), new Object[0]);
        } catch (Exception e10) {
            l.d("fillQueue error", e10, new Object[0]);
        }
    }
}
