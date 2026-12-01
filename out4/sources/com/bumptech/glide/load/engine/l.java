package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements ef1.c {
    public final Object b;
    public final int c;
    public final int d;
    public final Class<?> e;
    public final Class<?> f;
    public final ef1.c g;
    public final Map<Class<?>, ef1.i<?>> h;
    public final ef1.f i;
    public int j;

    public l(Object obj, ef1.c cVar, int i, int i2, Map<Class<?>, ef1.i<?>> map, Class<?> cls, Class<?> cls2, ef1.f fVar) {
        uf1.l.c(obj, "Argument must not be null");
        this.b = obj;
        uf1.l.c(cVar, "Signature must not be null");
        this.g = cVar;
        this.c = i;
        this.d = i2;
        uf1.l.c(map, "Argument must not be null");
        this.h = map;
        uf1.l.c(cls, "Resource class must not be null");
        this.e = cls;
        uf1.l.c(cls2, "Transcode class must not be null");
        this.f = cls2;
        uf1.l.c(fVar, "Argument must not be null");
        this.i = fVar;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.b.equals(lVar.b) && this.g.equals(lVar.g) && this.d == lVar.d && this.c == lVar.c && this.h.equals(lVar.h) && this.e.equals(lVar.e) && this.f.equals(lVar.f) && this.i.equals(lVar.i)) {
                return true;
            }
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = ((((this.g.hashCode() + (iHashCode * 31)) * 31) + this.c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = this.h.hashCode() + (iHashCode2 * 31);
            this.j = iHashCode3;
            int iHashCode4 = this.e.hashCode() + (iHashCode3 * 31);
            this.j = iHashCode4;
            int iHashCode5 = this.f.hashCode() + (iHashCode4 * 31);
            this.j = iHashCode5;
            this.j = this.i.b.hashCode() + (iHashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
