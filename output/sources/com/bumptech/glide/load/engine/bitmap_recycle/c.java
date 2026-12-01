package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.l;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c<T extends l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f41531a;

    public c() {
        char[] cArr = uf1.m.f70617a;
        this.f41531a = new ArrayDeque(20);
    }

    public final void a(T t7) {
        ArrayDeque arrayDeque = this.f41531a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(t7);
        }
    }
}
