package io.reactivex.internal.util;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T[] f56439d;

    public final void a(io.reactivex.disposables.b bVar) {
        T t7;
        Object obj;
        Object[] objArr = this.f56439d;
        int i12 = this.f56436a;
        int iHashCode = bVar.hashCode() * (-1640531527);
        int i13 = (iHashCode ^ (iHashCode >>> 16)) & i12;
        Object obj2 = objArr[i13];
        if (obj2 != null) {
            if (obj2.equals(bVar)) {
                return;
            }
            do {
                i13 = (i13 + 1) & i12;
                obj = objArr[i13];
                if (obj == null) {
                }
            } while (!obj.equals(bVar));
            return;
        }
        objArr[i13] = bVar;
        int i14 = this.f56437b + 1;
        this.f56437b = i14;
        if (i14 < this.f56438c) {
            return;
        }
        T[] tArr = this.f56439d;
        int length = tArr.length;
        int i15 = length << 1;
        int i16 = i15 - 1;
        T[] tArr2 = (T[]) new Object[i15];
        while (true) {
            int i17 = i14 - 1;
            if (i14 == 0) {
                this.f56436a = i16;
                this.f56438c = (int) (i15 * 0.75f);
                this.f56439d = tArr2;
                return;
            }
            do {
                length--;
                t7 = tArr[length];
            } while (t7 == null);
            int iHashCode2 = t7.hashCode() * (-1640531527);
            int i18 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i16;
            if (tArr2[i18] != null) {
                do {
                    i18 = (i18 + 1) & i16;
                } while (tArr2[i18] != null);
            }
            tArr2[i18] = tArr[length];
            i14 = i17;
        }
    }

    public final void b(int i12, int i13, Object[] objArr) {
        int i14;
        Object obj;
        this.f56437b--;
        while (true) {
            int i15 = i12 + 1;
            while (true) {
                i14 = i15 & i13;
                obj = objArr[i14];
                if (obj != null) {
                    int iHashCode = obj.hashCode() * (-1640531527);
                    int i16 = (iHashCode ^ (iHashCode >>> 16)) & i13;
                    if (i12 > i14) {
                        if (i12 >= i16 && i16 > i14) {
                            break;
                        } else {
                            i15 = i14 + 1;
                        }
                    } else if (i12 >= i16 || i16 > i14) {
                        break;
                    } else {
                        i15 = i14 + 1;
                    }
                } else {
                    objArr[i12] = null;
                    return;
                }
            }
            objArr[i12] = obj;
            i12 = i14;
        }
    }
}
