package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.l;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class c<T extends l> {
    public final ArrayDeque a;

    public c() {
        char[] cArr = uf1.m.a;
        this.a = new ArrayDeque(20);
    }

    public final void a(T t) {
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(t);
        }
    }
}
