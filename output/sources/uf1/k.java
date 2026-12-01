package uf1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class<?> f70614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class<?> f70615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class<?> f70616c;

    public k() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f70614a.equals(kVar.f70614a) && this.f70615b.equals(kVar.f70615b) && m.b(this.f70616c, kVar.f70616c);
    }

    public final int hashCode() {
        int iHashCode = (this.f70615b.hashCode() + (this.f70614a.hashCode() * 31)) * 31;
        Class<?> cls = this.f70616c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f70614a + ", second=" + this.f70615b + '}';
    }

    public k(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f70614a = cls;
        this.f70615b = cls2;
        this.f70616c = cls3;
    }
}
