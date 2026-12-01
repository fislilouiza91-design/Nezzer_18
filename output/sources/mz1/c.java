package mz1;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a<T>[] f62568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f62569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62571d;

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f62572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference f62573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a<T> f62574c;

        public a(long j12, WeakReference weakReference, a aVar) {
            this.f62572a = j12;
            this.f62573b = weakReference;
            this.f62574c = aVar;
        }
    }

    public final T a(long j12) {
        for (a<T> aVar = this.f62568a[((((int) j12) ^ ((int) (j12 >>> 32))) & Integer.MAX_VALUE) % this.f62569b]; aVar != null; aVar = aVar.f62574c) {
            if (aVar.f62572a == j12) {
                return (T) aVar.f62573b;
            }
        }
        return null;
    }

    public final void b(long j12, WeakReference weakReference) {
        int i12 = ((((int) j12) ^ ((int) (j12 >>> 32))) & Integer.MAX_VALUE) % this.f62569b;
        a<T> aVar = this.f62568a[i12];
        for (a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f62574c) {
            if (aVar2.f62572a == j12) {
                aVar2.f62573b = weakReference;
                return;
            }
        }
        this.f62568a[i12] = new a<>(j12, weakReference, aVar);
        int i13 = this.f62571d + 1;
        this.f62571d = i13;
        if (i13 > this.f62570c) {
            d(this.f62569b * 2);
        }
    }

    public final void c(long j12) {
        int i12 = ((((int) j12) ^ ((int) (j12 >>> 32))) & Integer.MAX_VALUE) % this.f62569b;
        a<T> aVar = this.f62568a[i12];
        a<T> aVar2 = null;
        while (aVar != null) {
            a<T> aVar3 = aVar.f62574c;
            if (aVar.f62572a == j12) {
                if (aVar2 == null) {
                    this.f62568a[i12] = aVar3;
                } else {
                    aVar2.f62574c = aVar3;
                }
                this.f62571d--;
                return;
            }
            aVar2 = aVar;
            aVar = aVar3;
        }
    }

    public final void d(int i12) {
        a<T>[] aVarArr = new a[i12];
        int length = this.f62568a.length;
        for (int i13 = 0; i13 < length; i13++) {
            a<T> aVar = this.f62568a[i13];
            while (aVar != null) {
                long j12 = aVar.f62572a;
                int i14 = ((((int) (j12 >>> 32)) ^ ((int) j12)) & Integer.MAX_VALUE) % i12;
                a<T> aVar2 = aVar.f62574c;
                aVar.f62574c = aVarArr[i14];
                aVarArr[i14] = aVar;
                aVar = aVar2;
            }
        }
        this.f62568a = aVarArr;
        this.f62569b = i12;
        this.f62570c = (i12 * 4) / 3;
    }
}
