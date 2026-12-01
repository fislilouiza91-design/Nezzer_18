package com.google.firebase.components;

import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o<T> implements wk1.a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.aliexpress.component.photopicker.m f46397c = new com.aliexpress.component.photopicker.m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f46398d = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public com.aliexpress.component.photopicker.m f46399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile wk1.a<T> f46400b;

    public o() {
        throw null;
    }

    @Override // wk1.a
    public final T get() {
        return this.f46400b.get();
    }
}
