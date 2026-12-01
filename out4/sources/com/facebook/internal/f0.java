package com.facebook.internal;

import com.facebook.appevents.ml.ModelManager;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class f0 implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ f0(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AtomicBoolean atomicBoolean = g0.d;
                try {
                    if (dh1.a.b(g0.class)) {
                        return;
                    }
                    try {
                        Iterator it = g0.b.iterator();
                        while (it.hasNext()) {
                            ((g0.e) it.next()).a(true);
                        }
                        atomicBoolean.set(false);
                        return;
                    } catch (Throwable th) {
                        atomicBoolean.set(false);
                        throw th;
                    }
                } catch (Throwable th2) {
                    dh1.a.a(g0.class, th2);
                    return;
                }
            case 1:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 2:
                if (dh1.a.b(ModelManager.class)) {
                    return;
                }
                try {
                    com.facebook.appevents.integrity.b bVar = com.facebook.appevents.integrity.b.a;
                    if (dh1.a.b(com.facebook.appevents.integrity.b.class)) {
                        return;
                    }
                    try {
                        com.facebook.appevents.integrity.b.b = true;
                        n nVar = n.a;
                        com.facebook.appevents.integrity.b.c = n.b("FBSDKFeatureIntegritySample", com.facebook.p.b(), false);
                        return;
                    } catch (Throwable th3) {
                        dh1.a.a(com.facebook.appevents.integrity.b.class, th3);
                        return;
                    }
                } catch (Throwable th4) {
                    dh1.a.a(ModelManager.class, th4);
                    return;
                }
            default:
                wf.b.b();
                return;
        }
    }
}
