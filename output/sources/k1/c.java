package k1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f57409a = new Object[256];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57410b;

    public final void a(androidx.constraintlayout.solver.b bVar) {
        int i12 = this.f57410b;
        Object[] objArr = this.f57409a;
        if (i12 < objArr.length) {
            objArr[i12] = bVar;
            this.f57410b = i12 + 1;
        }
    }
}
