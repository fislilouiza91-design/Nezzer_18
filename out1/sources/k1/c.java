package k1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f14301a = new Object[256];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14302b;

    public final void a(androidx.constraintlayout.solver.b bVar) {
        int i10 = this.f14302b;
        Object[] objArr = this.f14301a;
        if (i10 < objArr.length) {
            objArr[i10] = bVar;
            this.f14302b = i10 + 1;
        }
    }
}
