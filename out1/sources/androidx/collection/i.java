package androidx.collection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i<E> implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f828e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f829a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f832d;

    public i() {
        int i10;
        int i11 = 4;
        while (true) {
            i10 = 40;
            if (i11 >= 32) {
                break;
            }
            int i12 = (1 << i11) - 12;
            if (40 <= i12) {
                i10 = i12;
                break;
            }
            i11++;
        }
        int i13 = i10 / 4;
        this.f830b = new int[i13];
        this.f831c = new Object[i13];
    }

    public final void a(int i10, E e10) {
        int i11 = this.f832d;
        if (i11 != 0 && i10 <= this.f830b[i11 - 1]) {
            g(i10, e10);
            return;
        }
        if (this.f829a && i11 >= this.f830b.length) {
            d();
        }
        int i12 = this.f832d;
        if (i12 >= this.f830b.length) {
            int i13 = (i12 + 1) * 4;
            for (int i14 = 4; i14 < 32; i14++) {
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
            }
            int i16 = i13 / 4;
            int[] iArr = new int[i16];
            Object[] objArr = new Object[i16];
            int[] iArr2 = this.f830b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f831c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f830b = iArr;
            this.f831c = objArr;
        }
        this.f830b[i12] = i10;
        this.f831c[i12] = e10;
        this.f832d = i12 + 1;
    }

    public final void b() {
        int i10 = this.f832d;
        Object[] objArr = this.f831c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f832d = 0;
        this.f829a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f830b = (int[]) this.f830b.clone();
            iVar.f831c = (Object[]) this.f831c.clone();
            return iVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public final void d() {
        int i10 = this.f832d;
        int[] iArr = this.f830b;
        Object[] objArr = this.f831c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f828e) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f829a = false;
        this.f832d = i11;
    }

    public final Object e(int i10, Integer num) {
        Object obj;
        int iA = d.a(this.f832d, i10, this.f830b);
        return (iA < 0 || (obj = this.f831c[iA]) == f828e) ? num : obj;
    }

    public final int f(int i10) {
        if (this.f829a) {
            d();
        }
        return this.f830b[i10];
    }

    public final void g(int i10, E e10) {
        int iA = d.a(this.f832d, i10, this.f830b);
        if (iA >= 0) {
            this.f831c[iA] = e10;
            return;
        }
        int i11 = ~iA;
        int i12 = this.f832d;
        if (i11 < i12) {
            Object[] objArr = this.f831c;
            if (objArr[i11] == f828e) {
                this.f830b[i11] = i10;
                objArr[i11] = e10;
                return;
            }
        }
        if (this.f829a && i12 >= this.f830b.length) {
            d();
            i11 = ~d.a(this.f832d, i10, this.f830b);
        }
        int i13 = this.f832d;
        if (i13 >= this.f830b.length) {
            int i14 = (i13 + 1) * 4;
            for (int i15 = 4; i15 < 32; i15++) {
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
            }
            int i17 = i14 / 4;
            int[] iArr = new int[i17];
            Object[] objArr2 = new Object[i17];
            int[] iArr2 = this.f830b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f831c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f830b = iArr;
            this.f831c = objArr2;
        }
        int i18 = this.f832d - i11;
        if (i18 != 0) {
            int[] iArr3 = this.f830b;
            int i19 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i19, i18);
            Object[] objArr4 = this.f831c;
            System.arraycopy(objArr4, i11, objArr4, i19, this.f832d - i11);
        }
        this.f830b[i11] = i10;
        this.f831c[i11] = e10;
        this.f832d++;
    }

    public final void i(int i10) {
        int iA = d.a(this.f832d, i10, this.f830b);
        if (iA >= 0) {
            Object[] objArr = this.f831c;
            Object obj = objArr[iA];
            Object obj2 = f828e;
            if (obj != obj2) {
                objArr[iA] = obj2;
                this.f829a = true;
            }
        }
    }

    public final int j() {
        if (this.f829a) {
            d();
        }
        return this.f832d;
    }

    public final E k(int i10) {
        if (this.f829a) {
            d();
        }
        return (E) this.f831c[i10];
    }

    public final String toString() {
        if (j() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f832d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f832d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(f(i10));
            sb2.append('=');
            E eK = k(i10);
            if (eK != this) {
                sb2.append(eK);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }
}
