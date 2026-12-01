package wl1;

import com.google.android.gms.measurement.internal.j6;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f<TResult> implements vl1.b<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vl1.e<TResult> f72220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a.ExecutorC1044a f72221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f72222c = new Object();

    public f(a.ExecutorC1044a executorC1044a, vl1.e eVar) {
        this.f72220a = eVar;
        this.f72221b = executorC1044a;
    }

    @Override // vl1.b
    public final void a(g gVar) {
        if (gVar.d()) {
            this.f72221b.execute(new j6(this, gVar, 1));
        }
    }
}
