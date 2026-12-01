package wl1;

import com.google.android.gms.measurement.internal.j6;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f<TResult> implements vl1.b<TResult> {
    public final vl1.e<TResult> a;
    public final a.ExecutorC0139a b;
    public final Object c = new Object();

    public f(a.ExecutorC0139a executorC0139a, vl1.e eVar) {
        this.a = eVar;
        this.b = executorC0139a;
    }

    @Override // vl1.b
    public final void a(g gVar) {
        if (gVar.d()) {
            this.b.execute(new j6(this, gVar, 1));
        }
    }
}
