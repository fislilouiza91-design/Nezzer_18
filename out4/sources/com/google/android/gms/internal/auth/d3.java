package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d3 implements Iterator {
    public int a = -1;
    public boolean b;
    public Iterator c;
    public final /* synthetic */ f3 d;

    public final Iterator b() {
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.a + 1;
        f3 f3Var = this.d;
        if (i >= f3Var.b.size()) {
            return !f3Var.c.isEmpty() && b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.b = true;
        int i = this.a + 1;
        this.a = i;
        f3 f3Var = this.d;
        return i < f3Var.b.size() ? (Map.Entry) f3Var.b.get(this.a) : (Map.Entry) b().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.b = false;
        int i = f3.g;
        f3 f3Var = this.d;
        f3Var.g();
        if (this.a >= f3Var.b.size()) {
            b().remove();
            return;
        }
        int i2 = this.a;
        this.a = i2 - 1;
        f3Var.e(i2);
    }
}
