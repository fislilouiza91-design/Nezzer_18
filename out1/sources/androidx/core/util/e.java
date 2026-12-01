package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f1873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1874b;

    public e(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f1873a = new Object[i10];
    }

    @Override // androidx.core.util.d
    public boolean a(@NonNull T t7) {
        int i10 = 0;
        while (true) {
            int i11 = this.f1874b;
            Object[] objArr = this.f1873a;
            if (i10 >= i11) {
                if (i11 >= objArr.length) {
                    return false;
                }
                objArr[i11] = t7;
                this.f1874b = i11 + 1;
                return true;
            }
            if (objArr[i10] == t7) {
                throw new IllegalStateException("Already in the pool!");
            }
            i10++;
        }
    }

    @Override // androidx.core.util.d
    public T acquire() {
        int i10 = this.f1874b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f1873a;
        T t7 = (T) objArr[i11];
        objArr[i11] = null;
        this.f1874b = i10 - 1;
        return t7;
    }
}
