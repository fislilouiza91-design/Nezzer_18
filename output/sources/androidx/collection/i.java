package androidx.collection;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i<E> implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f1356e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1357a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f1358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f1359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1360d;

    public i() {
        int i12;
        int i13 = 4;
        while (true) {
            i12 = 40;
            if (i13 >= 32) {
                break;
            }
            int i14 = (1 << i13) - 12;
            if (40 <= i14) {
                i12 = i14;
                break;
            }
            i13++;
        }
        int i15 = i12 / 4;
        this.f1358b = new int[i15];
        this.f1359c = new Object[i15];
    }

    public final void a(int i12, E e12) {
        int i13 = this.f1360d;
        if (i13 != 0 && i12 <= this.f1358b[i13 - 1]) {
            g(i12, e12);
            return;
        }
        if (this.f1357a && i13 >= this.f1358b.length) {
            d();
        }
        int i14 = this.f1360d;
        if (i14 >= this.f1358b.length) {
            int i15 = (i14 + 1) * 4;
            for (int i16 = 4; i16 < 32; i16++) {
                int i17 = (1 << i16) - 12;
                if (i15 <= i17) {
                    i15 = i17;
                    break;
                }
            }
            int i18 = i15 / 4;
            int[] iArr = new int[i18];
            Object[] objArr = new Object[i18];
            int[] iArr2 = this.f1358b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f1359c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f1358b = iArr;
            this.f1359c = objArr;
        }
        this.f1358b[i14] = i12;
        this.f1359c[i14] = e12;
        this.f1360d = i14 + 1;
    }

    public final void b() {
        int i12 = this.f1360d;
        Object[] objArr = this.f1359c;
        for (int i13 = 0; i13 < i12; i13++) {
            objArr[i13] = null;
        }
        this.f1360d = 0;
        this.f1357a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final i<E> clone() {
        try {
            i<E> iVar = (i) super.clone();
            iVar.f1358b = (int[]) this.f1358b.clone();
            iVar.f1359c = (Object[]) this.f1359c.clone();
            return iVar;
        } catch (CloneNotSupportedException e12) {
            throw new AssertionError(e12);
        }
    }

    public final void d() {
        int i12 = this.f1360d;
        int[] iArr = this.f1358b;
        Object[] objArr = this.f1359c;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            Object obj = objArr[i14];
            if (obj != f1356e) {
                if (i14 != i13) {
                    iArr[i13] = iArr[i14];
                    objArr[i13] = obj;
                    objArr[i14] = null;
                }
                i13++;
            }
        }
        this.f1357a = false;
        this.f1360d = i13;
    }

    public final Object e(int i12, Integer num) {
        Object obj;
        int iA = d.a(this.f1360d, i12, this.f1358b);
        return (iA < 0 || (obj = this.f1359c[iA]) == f1356e) ? num : obj;
    }

    public final int f(int i12) {
        if (this.f1357a) {
            d();
        }
        return this.f1358b[i12];
    }

    public final void g(int i12, E e12) {
        int iA = d.a(this.f1360d, i12, this.f1358b);
        if (iA >= 0) {
            this.f1359c[iA] = e12;
            return;
        }
        int i13 = ~iA;
        int i14 = this.f1360d;
        if (i13 < i14) {
            Object[] objArr = this.f1359c;
            if (objArr[i13] == f1356e) {
                this.f1358b[i13] = i12;
                objArr[i13] = e12;
                return;
            }
        }
        if (this.f1357a && i14 >= this.f1358b.length) {
            d();
            i13 = ~d.a(this.f1360d, i12, this.f1358b);
        }
        int i15 = this.f1360d;
        if (i15 >= this.f1358b.length) {
            int i16 = (i15 + 1) * 4;
            for (int i17 = 4; i17 < 32; i17++) {
                int i18 = (1 << i17) - 12;
                if (i16 <= i18) {
                    i16 = i18;
                    break;
                }
            }
            int i19 = i16 / 4;
            int[] iArr = new int[i19];
            Object[] objArr2 = new Object[i19];
            int[] iArr2 = this.f1358b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f1359c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f1358b = iArr;
            this.f1359c = objArr2;
        }
        int i22 = this.f1360d - i13;
        if (i22 != 0) {
            int[] iArr3 = this.f1358b;
            int i23 = i13 + 1;
            System.arraycopy(iArr3, i13, iArr3, i23, i22);
            Object[] objArr4 = this.f1359c;
            System.arraycopy(objArr4, i13, objArr4, i23, this.f1360d - i13);
        }
        this.f1358b[i13] = i12;
        this.f1359c[i13] = e12;
        this.f1360d++;
    }

    public final void i(int i12) {
        int iA = d.a(this.f1360d, i12, this.f1358b);
        if (iA >= 0) {
            Object[] objArr = this.f1359c;
            Object obj = objArr[iA];
            Object obj2 = f1356e;
            if (obj != obj2) {
                objArr[iA] = obj2;
                this.f1357a = true;
            }
        }
    }

    public final int j() {
        if (this.f1357a) {
            d();
        }
        return this.f1360d;
    }

    public final E k(int i12) {
        if (this.f1357a) {
            d();
        }
        return (E) this.f1359c[i12];
    }

    public final String toString() {
        if (j() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f1360d * 28);
        sb2.append('{');
        for (int i12 = 0; i12 < this.f1360d; i12++) {
            if (i12 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            sb2.append(f(i12));
            sb2.append('=');
            E eK = k(i12);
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
