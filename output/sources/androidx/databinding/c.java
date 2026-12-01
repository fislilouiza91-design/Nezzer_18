package androidx.databinding;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c<C, T, A> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2771a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2772b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f2773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a<C, T, A> f2775e;

    public static abstract class a<C, T, A> {
        public abstract void a(Object obj, Object obj2, int i12, i.b bVar);
    }

    public c(a<C, T, A> aVar) {
        this.f2775e = aVar;
    }

    public final synchronized void a(C c12) {
        try {
            if (c12 == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.f2771a.lastIndexOf(c12);
            if (iLastIndexOf < 0 || b(iLastIndexOf)) {
                this.f2771a.add(c12);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean b(int i12) {
        int i13;
        if (i12 < 64) {
            return ((1 << i12) & this.f2772b) != 0;
        }
        long[] jArr = this.f2773c;
        if (jArr != null && (i13 = (i12 / 64) - 1) < jArr.length) {
            return ((1 << (i12 % 64)) & jArr[i13]) != 0;
        }
        return false;
    }

    public synchronized void c(int i12, Object obj, Object obj2) {
        try {
            try {
                this.f2774d++;
                int size = this.f2771a.size();
                long[] jArr = this.f2773c;
                int length = jArr == null ? -1 : jArr.length - 1;
                e(obj, i12, (i.b) obj2, length);
                d(obj, i12, (i.b) obj2, (length + 2) * 64, size, 0L);
                int i13 = this.f2774d - 1;
                this.f2774d = i13;
                if (i13 == 0) {
                    long[] jArr2 = this.f2773c;
                    if (jArr2 != null) {
                        for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                            long j12 = this.f2773c[length2];
                            if (j12 != 0) {
                                g((length2 + 1) * 64, j12);
                                this.f2773c[length2] = 0;
                            }
                        }
                    }
                    long j13 = this.f2772b;
                    if (j13 != 0) {
                        g(0, j13);
                        this.f2772b = 0L;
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
        CloneNotSupportedException e12;
        synchronized (this) {
            try {
                cVar = (c) super.clone();
                try {
                    cVar.f2772b = 0L;
                    cVar.f2773c = null;
                    cVar.f2774d = 0;
                    cVar.f2771a = new ArrayList();
                    int size = this.f2771a.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        if (!b(i12)) {
                            cVar.f2771a.add(this.f2771a.get(i12));
                        }
                    }
                } catch (CloneNotSupportedException e13) {
                    e12 = e13;
                    e12.printStackTrace();
                }
            } catch (CloneNotSupportedException e14) {
                cVar = null;
                e12 = e14;
            }
        }
        return cVar;
    }

    public final void d(Object obj, int i12, i.b bVar, int i13, int i14, long j12) {
        long j13 = 1;
        while (i13 < i14) {
            if ((j12 & j13) == 0) {
                this.f2775e.a(this.f2771a.get(i13), obj, i12, bVar);
            }
            j13 <<= 1;
            i13++;
        }
    }

    public final void e(Object obj, int i12, i.b bVar, int i13) {
        if (i13 < 0) {
            d(obj, i12, bVar, 0, Math.min(64, this.f2771a.size()), this.f2772b);
            return;
        }
        long j12 = this.f2773c[i13];
        int i14 = (i13 + 1) * 64;
        int iMin = Math.min(this.f2771a.size(), i14 + 64);
        e(obj, i12, bVar, i13 - 1);
        d(obj, i12, bVar, i14, iMin, j12);
    }

    public final synchronized void f(C c12) {
        try {
            if (this.f2774d == 0) {
                this.f2771a.remove(c12);
            } else {
                int iLastIndexOf = this.f2771a.lastIndexOf(c12);
                if (iLastIndexOf >= 0) {
                    i(iLastIndexOf);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void g(int i12, long j12) {
        long j13 = Long.MIN_VALUE;
        for (int i13 = i12 + 63; i13 >= i12; i13--) {
            if ((j12 & j13) != 0) {
                this.f2771a.remove(i13);
            }
            j13 >>>= 1;
        }
    }

    public final void i(int i12) {
        if (i12 < 64) {
            this.f2772b = (1 << i12) | this.f2772b;
            return;
        }
        int i13 = (i12 / 64) - 1;
        long[] jArr = this.f2773c;
        if (jArr == null) {
            this.f2773c = new long[this.f2771a.size() / 64];
        } else if (jArr.length <= i13) {
            long[] jArr2 = new long[this.f2771a.size() / 64];
            long[] jArr3 = this.f2773c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f2773c = jArr2;
        }
        long j12 = 1 << (i12 % 64);
        long[] jArr4 = this.f2773c;
        jArr4[i13] = j12 | jArr4[i13];
    }
}
