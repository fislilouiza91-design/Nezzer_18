package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f2401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2402b;

    public e(int i12) {
        if (i12 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f2401a = new Object[i12];
    }

    @Override // androidx.core.util.d
    public boolean a(@NonNull T t7) {
        int i12 = 0;
        while (true) {
            int i13 = this.f2402b;
            Object[] objArr = this.f2401a;
            if (i12 >= i13) {
                if (i13 >= objArr.length) {
                    return false;
                }
                objArr[i13] = t7;
                this.f2402b = i13 + 1;
                return true;
            }
            if (objArr[i12] == t7) {
                throw new IllegalStateException("Already in the pool!");
            }
            i12++;
        }
    }

    @Override // androidx.core.util.d
    public T acquire() {
        int i12 = this.f2402b;
        if (i12 <= 0) {
            return null;
        }
        int i13 = i12 - 1;
        Object[] objArr = this.f2401a;
        T t7 = (T) objArr[i13];
        objArr[i13] = null;
        this.f2402b = i12 - 1;
        return t7;
    }
}
