package com.aliexpress.module.dispute.util;

import androidx.p004lifecycle.LiveData;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f<T> extends LiveData<Object> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f29904l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f29905m;

    @Override // androidx.p004lifecycle.LiveData
    public final void j(T t7) {
        throw null;
    }

    @Override // androidx.p004lifecycle.LiveData
    public final void m(T t7) {
        if (!this.f29904l || ((t7 == null && this.f29905m != null) || t7 != this.f29905m)) {
            this.f29904l = true;
            this.f29905m = t7;
            super.m(t7);
        }
    }
}
