package yq1;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {
    public final /* synthetic */ g a;

    public f(g gVar) {
        this.a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.a.a.iterator();
        while (it.hasNext()) {
            ((kr1.c) it.next()).f();
        }
    }
}
