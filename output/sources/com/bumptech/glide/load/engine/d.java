package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends ef1.a implements ef1.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ef1.c f41575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ef1.c f41576d;

    public d(ef1.c cVar, ef1.c cVar2) {
        super(cVar2);
        this.f41575c = cVar;
        this.f41576d = cVar2;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f41575c.equals(dVar.f41575c) && this.f41576d.equals(dVar.f41576d)) {
                return true;
            }
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        return this.f41576d.hashCode() + (this.f41575c.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f41575c + ", signature=" + this.f41576d + '}';
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        this.f41575c.updateDiskCacheKey(messageDigest);
        this.f41576d.updateDiskCacheKey(messageDigest);
    }
}
