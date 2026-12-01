package fl;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f52882a;

    public e(a aVar) {
        this.f52882a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f52882a;
        Iterator it = aVar.f52865b.f6785a.values().iterator();
        while (it.hasNext()) {
            a.a(aVar, (cl.c.a) it.next(), bl.b.f5961m.f5962a);
        }
        aVar.f52865b.f6785a.clear();
    }
}
