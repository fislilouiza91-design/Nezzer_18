package com.aliexpress.service.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class w<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile T f39322a;

    public abstract T a();

    public final T b() {
        if (this.f39322a == null) {
            synchronized (this) {
                try {
                    if (this.f39322a == null) {
                        this.f39322a = a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f39322a;
    }
}
