package y2;

import anet.channel.statist.StatObject;
import anet.channel.util.ALog;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f17060a;

    public b(c cVar) {
        this.f17060a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.f17067g = true;
        ALog.e("awcn.DefaultAppMonitor", "[flushWaitingMonitor]", null, new Object[0]);
        Iterator it = c.f17068h.iterator();
        while (it.hasNext()) {
            this.f17060a.commitStat((StatObject) it.next());
        }
        Iterator it2 = c.f17069i.iterator();
        while (it2.hasNext()) {
            this.f17060a.b((p3.a) it2.next());
        }
        Iterator it3 = c.f17070j.iterator();
        while (it3.hasNext()) {
            this.f17060a.c((p3.b) it3.next());
        }
    }
}
