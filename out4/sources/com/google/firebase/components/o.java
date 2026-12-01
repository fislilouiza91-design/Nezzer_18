package com.google.firebase.components;

import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o<T> implements wk1.a<T> {
    public static final com.aliexpress.component.photopicker.m c = new com.aliexpress.component.photopicker.m();
    public static final n d = new n();

    @GuardedBy("this")
    public com.aliexpress.component.photopicker.m a;
    public volatile wk1.a<T> b;

    public o() {
        throw null;
    }

    @Override // wk1.a
    public final T get() {
        return this.b.get();
    }
}
