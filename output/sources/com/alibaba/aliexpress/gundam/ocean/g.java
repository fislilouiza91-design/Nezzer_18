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
    public final /* synthetic */ Context f9896a;

    public g(Context context) {
        this.f9896a = context;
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
            h.a(this.f9896a);
            l.e("GdmSecurityGuardUtil", "fillQueue end " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, queue.size " + h.f9899c.size(), new Object[0]);
        } catch (Exception e12) {
            l.d("fillQueue error", e12, new Object[0]);
        }
    }
}
