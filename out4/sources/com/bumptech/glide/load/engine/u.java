package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u extends ef1.a implements ef1.c {
    public static final uf1.i<Class<?>, byte[]> k = new uf1.i<>(50);
    public final com.bumptech.glide.load.engine.bitmap_recycle.b c;
    public ef1.c d;
    public final ef1.c e;
    public int f;
    public int g;
    public final Class<?> h;
    public final ef1.f i;
    public final ef1.i<?> j;

    public u(com.bumptech.glide.load.engine.bitmap_recycle.b bVar, ef1.c cVar, ef1.c cVar2, int i, int i2, ef1.i<?> iVar, Class<?> cls, ef1.f fVar) {
        super(cVar2);
        this.c = bVar;
        this.d = cVar;
        this.e = cVar2;
        this.f = i;
        this.g = i2;
        this.j = iVar;
        this.h = cls;
        this.i = fVar;
    }

    @Override // ef1.c
    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.g == uVar.g && this.f == uVar.f && uf1.m.b(this.j, uVar.j) && this.h.equals(uVar.h) && this.d.equals(uVar.d) && this.e.equals(uVar.e) && this.i.equals(uVar.i)) {
                return true;
            }
        }
        return false;
    }

    @Override // ef1.c
    public final int hashCode() {
        int iHashCode = ((((this.e.hashCode() + (this.d.hashCode() * 31)) * 31) + this.f) * 31) + this.g;
        ef1.i<?> iVar = this.j;
        if (iVar != null) {
            iHashCode = (iHashCode * 31) + iVar.hashCode();
        }
        return this.i.b.hashCode() + ((this.h.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.d + ", signature=" + this.e + ", width=" + this.f + ", height=" + this.g + ", decodedResourceClass=" + this.h + ", transformation='" + this.j + "', options=" + this.i + '}';
    }

    @Override // ef1.c
    public final void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        com.bumptech.glide.load.engine.bitmap_recycle.b bVar = this.c;
        byte[] bArr = (byte[]) bVar.c();
        ByteBuffer.wrap(bArr).putInt(this.f).putInt(this.g).array();
        this.e.updateDiskCacheKey(messageDigest);
        this.d.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        ef1.i<?> iVar = this.j;
        if (iVar != null) {
            iVar.updateDiskCacheKey(messageDigest);
        }
        this.i.updateDiskCacheKey(messageDigest);
        uf1.i<Class<?>, byte[]> iVar2 = k;
        Class<?> cls = this.h;
        byte[] bytes = iVar2.get(cls);
        if (bytes == null) {
            bytes = cls.getName().getBytes(ef1.c.a);
            iVar2.put(cls, bytes);
        }
        messageDigest.update(bytes);
        bVar.put(bArr);
    }
}
