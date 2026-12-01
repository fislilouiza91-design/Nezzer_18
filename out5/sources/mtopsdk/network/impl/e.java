package mtopsdk.network.impl;

import anetwork.channel.aidl.DefaultFinishEvent;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements Runnable {
    public final /* synthetic */ DefaultFinishEvent a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ d c;

    public e(d dVar, DefaultFinishEvent defaultFinishEvent, Object obj) {
        this.c = dVar;
        this.a = defaultFinishEvent;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.c;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            dVar.a(this.a);
            if (TBSdkLog.h(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.b("mtopsdk.NetworkListenerAdapter", dVar.b, "[callFinish] execute onFinishTask time[ms] " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (Exception e) {
            TBSdkLog.e("mtopsdk.NetworkListenerAdapter", dVar.b, "[callFinish]execute onFinishTask error.", e);
        }
    }
}
