package xj1;

import com.google.android.play.core.splitinstall.internal.y0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f73142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.play.core.splitinstall.d f73143b;

    public /* synthetic */ e(a aVar, com.google.android.play.core.splitinstall.d dVar) {
        this.f73142a = aVar;
        this.f73143b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f73142a;
        y0 y0Var = aVar.f73126f;
        com.google.android.play.core.splitinstall.d dVar = this.f73143b;
        y0Var.a(dVar);
        aVar.f73127g.a(dVar);
    }
}
