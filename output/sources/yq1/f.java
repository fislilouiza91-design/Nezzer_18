package yq1;

import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f74866a;

    public f(g gVar) {
        this.f74866a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f74866a.f74867a.iterator();
        while (it.hasNext()) {
            ((kr1.c) it.next()).f();
        }
    }
}
