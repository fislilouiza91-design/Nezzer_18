package androidx.coroutines;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c<C, T, A> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2243a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2244b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f2245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a<C, T, A> f2247e;

    public static abstract class a<C, T, A> {
        public abstract void a(Object obj, Object obj2, int i10, i.b bVar);
    }

    public c(a<C, T, A> aVar) {
        this.f2247e = aVar;
    }

    public final synchronized void a(C c10) {
        try {
            if (c10 == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.f2243a.lastIndexOf(c10);
            if (iLastIndexOf < 0 || b(iLastIndexOf)) {
                this.f2243a.add(c10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean b(int i10) {
        int i11;
        if (i10 < 64) {
            return ((1 << i10) & this.f2244b) != 0;
        }
        long[] jArr = this.f2245c;
        if (jArr != null && (i11 = (i10 / 64) - 1) < jArr.length) {
            return ((1 << (i10 % 64)) & jArr[i11]) != 0;
        }
        return false;
    }

    public synchronized void c(int i10, Object obj, Object obj2) {
        try {
            try {
                this.f2246d++;
                int size = this.f2243a.size();
                long[] jArr = this.f2245c;
                int length = jArr == null ? -1 : jArr.length - 1;
                e(obj, i10, (i.b) obj2, length);
                d(obj, i10, (i.b) obj2, (length + 2) * 64, size, 0L);
                int i11 = this.f2246d - 1;
                this.f2246d = i11;
                if (i11 == 0) {
                    long[] jArr2 = this.f2245c;
                    if (jArr2 != null) {
                        for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                            long j10 = this.f2245c[length2];
                            if (j10 != 0) {
                                g((length2 + 1) * 64, j10);
                                this.f2245c[length2] = 0;
                            }
                        }
                    }
                    long j11 = this.f2244b;
                    if (j11 != 0) {
                        g(0, j11);
                        this.f2244b = 0L;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final Object clone() throws CloneNotSupportedException {
        c cVar;
        CloneNotSupportedException e10;
        synchronized (this) {
            try {
                cVar = (c) super.clone();
                try {
                    cVar.f2244b = 0L;
                    cVar.f2245c = null;
                    cVar.f2246d = 0;
                    cVar.f2243a = new ArrayList();
                    int size = this.f2243a.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (!b(i10)) {
                            cVar.f2243a.add(this.f2243a.get(i10));
                        }
                    }
                } catch (CloneNotSupportedException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                }
            } catch (CloneNotSupportedException e12) {
                cVar = null;
                e10 = e12;
            }
        }
        return cVar;
    }

    public final void d(Object obj, int i10, i.b bVar, int i11, int i12, long j10) {
        long j11 = 1;
        while (i11 < i12) {
            if ((j10 & j11) == 0) {
                this.f2247e.a(this.f2243a.get(i11), obj, i10, bVar);
            }
            j11 <<= 1;
            i11++;
        }
    }

    public final void e(Object obj, int i10, i.b bVar, int i11) {
        if (i11 < 0) {
            d(obj, i10, bVar, 0, Math.min(64, this.f2243a.size()), this.f2244b);
            return;
        }
        long j10 = this.f2245c[i11];
        int i12 = (i11 + 1) * 64;
        int iMin = Math.min(this.f2243a.size(), i12 + 64);
        e(obj, i10, bVar, i11 - 1);
        d(obj, i10, bVar, i12, iMin, j10);
    }

    public final synchronized void f(C c10) {
        try {
            if (this.f2246d == 0) {
                this.f2243a.remove(c10);
            } else {
                int iLastIndexOf = this.f2243a.lastIndexOf(c10);
                if (iLastIndexOf >= 0) {
                    i(iLastIndexOf);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void g(int i10, long j10) {
        long j11 = Long.MIN_VALUE;
        for (int i11 = i10 + 63; i11 >= i10; i11--) {
            if ((j10 & j11) != 0) {
                this.f2243a.remove(i11);
            }
            j11 >>>= 1;
        }
    }

    public final void i(int i10) {
        if (i10 < 64) {
            this.f2244b = (1 << i10) | this.f2244b;
            return;
        }
        int i11 = (i10 / 64) - 1;
        long[] jArr = this.f2245c;
        if (jArr == null) {
            this.f2245c = new long[this.f2243a.size() / 64];
        } else if (jArr.length <= i11) {
            long[] jArr2 = new long[this.f2243a.size() / 64];
            long[] jArr3 = this.f2245c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f2245c = jArr2;
        }
        long j10 = 1 << (i10 % 64);
        long[] jArr4 = this.f2245c;
        jArr4[i11] = j10 | jArr4[i11];
    }
}
