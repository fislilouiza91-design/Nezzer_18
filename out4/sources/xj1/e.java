package xj1;

import com.google.android.play.core.splitinstall.internal.y0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ a a;
    public final /* synthetic */ com.google.android.play.core.splitinstall.d b;

    public /* synthetic */ e(a aVar, com.google.android.play.core.splitinstall.d dVar) {
        this.a = aVar;
        this.b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.a;
        y0 y0Var = aVar.f;
        com.google.android.play.core.splitinstall.d dVar = this.b;
        y0Var.a(dVar);
        aVar.g.a(dVar);
    }
}
