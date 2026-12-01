package com.alibaba.analytics;

import android.os.RemoteException;
import com.alibaba.appmonitor.event.DurationEvent;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f8888b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f8889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ScheduledFuture f8890d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8891a;

    public /* synthetic */ c(int i10) {
        this.f8891a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8891a) {
            case 0:
                try {
                    AnalyticsMgr.f8852b.dispatchLocalHits();
                } catch (RemoteException e10) {
                    e10.printStackTrace();
                    return;
                }
                break;
            default:
                ph.e.f("CleanTask", "clean TimeoutEvent");
                com.alibaba.appmonitor.event.a aVarJ = com.alibaba.appmonitor.event.a.j();
                aVarJ.getClass();
                ConcurrentHashMap concurrentHashMap = aVarJ.f9304a;
                ArrayList arrayList = new ArrayList(concurrentHashMap.keySet());
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String str = (String) arrayList.get(i10);
                    DurationEvent durationEvent = (DurationEvent) concurrentHashMap.get(str);
                    if (durationEvent != null && durationEvent.isExpired()) {
                        concurrentHashMap.remove(str);
                    }
                }
                break;
        }
    }
}
