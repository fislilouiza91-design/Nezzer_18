package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d3 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43624a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f43625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f43626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f43627d;

    public final Iterator b() {
        if (this.f43626c == null) {
            this.f43626c = this.f43627d.f43641c.entrySet().iterator();
        }
        return this.f43626c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i12 = this.f43624a + 1;
        f3 f3Var = this.f43627d;
        if (i12 >= f3Var.f43640b.size()) {
            return !f3Var.f43641c.isEmpty() && b().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f43625b = true;
        int i12 = this.f43624a + 1;
        this.f43624a = i12;
        f3 f3Var = this.f43627d;
        return i12 < f3Var.f43640b.size() ? (Map.Entry) f3Var.f43640b.get(this.f43624a) : (Map.Entry) b().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f43625b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f43625b = false;
        int i12 = f3.f43638g;
        f3 f3Var = this.f43627d;
        f3Var.g();
        if (this.f43624a >= f3Var.f43640b.size()) {
            b().remove();
            return;
        }
        int i13 = this.f43624a;
        this.f43624a = i13 - 1;
        f3Var.e(i13);
    }
}
