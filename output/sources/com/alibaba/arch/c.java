package com.alibaba.arch;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c<T> {
    @NotNull
    public final i<T> a() {
        if (this instanceof d) {
            return new i<>(h.f11431d, ((d) this).f11427b);
        }
        if (this instanceof a) {
            return new i<>(h.f11431d, null);
        }
        if (!(this instanceof b)) {
            throw new NoWhenBranchMatchedException();
        }
        b bVar = (b) this;
        h hVar = h.f11431d;
        return new i<>(h.a.a(bVar.f11424b, bVar.f11425c), null);
    }
}
