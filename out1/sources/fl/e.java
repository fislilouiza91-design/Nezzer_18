package fl;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f13407a;

    public e(a aVar) {
        this.f13407a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f13407a;
        Iterator it = aVar.f13390b.f4749a.values().iterator();
        while (it.hasNext()) {
            a.a(aVar, (cl.c.a) it.next(), bl.b.f4557m.f4558a);
        }
        aVar.f13390b.f4749a.clear();
    }
}
