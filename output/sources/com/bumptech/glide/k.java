package com.bumptech.glide;

import com.bumptech.glide.k;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class k<CHILD extends k<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public sf1.g<? super TranscodeType> f41437a = sf1.e.f68120b;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e12) {
            throw new RuntimeException(e12);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return m.b(this.f41437a, ((k) obj).f41437a);
        }
        return false;
    }

    public int hashCode() {
        sf1.g<? super TranscodeType> gVar = this.f41437a;
        if (gVar != null) {
            return gVar.hashCode();
        }
        return 0;
    }
}
