package com.alibaba.arch;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c<T> {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final i<T> a() throws NoWhenBranchMatchedException {
        if (this instanceof d) {
            return new i<>(h.f9324d, ((d) this).f9320b);
        }
        if (this instanceof a) {
            return new i<>(h.f9324d, null);
        }
        if (!(this instanceof b)) {
            throw new NoWhenBranchMatchedException();
        }
        b bVar = (b) this;
        h hVar = h.f9324d;
        return new i<>(h.a.a(bVar.f9317b, bVar.f9318c), null);
    }
}
