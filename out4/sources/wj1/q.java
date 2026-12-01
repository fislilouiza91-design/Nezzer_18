package wj1;

import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements Runnable {
    public final /* synthetic */ HashSet a;
    public final /* synthetic */ a b;

    public q(a aVar, HashSet hashSet) {
        this.b = aVar;
        this.a = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.c(this.a);
        } catch (Exception unused) {
        }
    }
}
