package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.n;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.load.resource.bitmap.w;
import com.bumptech.glide.load.resource.bitmap.y;
import com.bumptech.glide.request.a;
import com.taobao.accs.data.Message;
import lf1.k;
import uf1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    public int a;

    @Nullable
    public Drawable d;
    public int e;

    @Nullable
    public Drawable f;
    public int g;
    public boolean l;
    public boolean q;

    @Nullable
    public Resources.Theme r;
    public boolean s;
    public boolean t;
    public boolean v;

    @NonNull
    public com.bumptech.glide.load.engine.i b = com.bumptech.glide.load.engine.i.c;

    @NonNull
    public Priority c = Priority.NORMAL;
    public boolean h = true;
    public int i = -1;
    public int j = -1;

    @NonNull
    public ef1.c k = tf1.c.b;
    public boolean m = true;

    @NonNull
    public ef1.f n = new ef1.f();

    @NonNull
    public uf1.b o = new uf1.b();

    @NonNull
    public Class<?> p = Object.class;
    public boolean u = true;

    public static boolean n(int i, int i2) {
        return (i & i2) != 0;
    }

    @NonNull
    @CheckResult
    public T A(@NonNull Priority priority) {
        if (this.s) {
            return (T) clone().A(priority);
        }
        l.c(priority, "Argument must not be null");
        this.c = priority;
        this.a |= 8;
        D();
        return this;
    }

    public final T B(@NonNull ef1.e<?> eVar) {
        if (this.s) {
            return (T) clone().B(eVar);
        }
        this.n.b.remove(eVar);
        D();
        return this;
    }

    @NonNull
    public final void D() {
        if (this.q) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    @NonNull
    @CheckResult
    public <Y> T F(@NonNull ef1.e<Y> eVar, @NonNull Y y) {
        if (this.s) {
            return (T) clone().F(eVar, y);
        }
        l.b(eVar);
        l.b(y);
        this.n.b.put(eVar, y);
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T G(@NonNull ef1.c cVar) {
        if (this.s) {
            return (T) clone().G(cVar);
        }
        this.k = cVar;
        this.a |= 1024;
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T H(boolean z) {
        if (this.s) {
            return (T) clone().H(true);
        }
        this.h = !z;
        this.a |= 256;
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T I(@Nullable Resources.Theme theme) {
        if (this.s) {
            return (T) clone().I(theme);
        }
        this.r = theme;
        if (theme != null) {
            this.a |= Message.FLAG_DATA_TYPE;
            return (T) F(k.b, theme);
        }
        this.a &= -32769;
        return (T) B(k.b);
    }

    @NonNull
    @CheckResult
    public final a J(@NonNull DownsampleStrategy.d dVar, @NonNull m mVar) {
        if (this.s) {
            return clone().J(dVar, mVar);
        }
        i(dVar);
        return K(mVar);
    }

    @NonNull
    @CheckResult
    public T K(@NonNull ef1.i<Bitmap> iVar) {
        return (T) L(iVar, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public final T L(@NonNull ef1.i<Bitmap> iVar, boolean z) {
        if (this.s) {
            return (T) clone().L(iVar, z);
        }
        w wVar = new w(iVar, z);
        M(Bitmap.class, iVar, z);
        M(Drawable.class, wVar, z);
        M(BitmapDrawable.class, wVar, z);
        M(nf1.c.class, new nf1.f(iVar), z);
        D();
        return this;
    }

    @NonNull
    public final <Y> T M(@NonNull Class<Y> cls, @NonNull ef1.i<Y> iVar, boolean z) {
        if (this.s) {
            return (T) clone().M(cls, iVar, z);
        }
        l.b(iVar);
        this.o.put(cls, iVar);
        int i = this.a;
        this.m = true;
        this.a = 67584 | i;
        this.u = false;
        if (z) {
            this.a = i | 198656;
            this.l = true;
        }
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public a N() {
        if (this.s) {
            return clone().N();
        }
        this.v = true;
        this.a |= 1048576;
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T a(@NonNull a<?> aVar) {
        if (this.s) {
            return (T) clone().a(aVar);
        }
        int i = aVar.a;
        if (n(aVar.a, 1048576)) {
            this.v = aVar.v;
        }
        if (n(aVar.a, 4)) {
            this.b = aVar.b;
        }
        if (n(aVar.a, 8)) {
            this.c = aVar.c;
        }
        if (n(aVar.a, 16)) {
            this.d = aVar.d;
            this.e = 0;
            this.a &= -33;
        }
        if (n(aVar.a, 32)) {
            this.e = aVar.e;
            this.d = null;
            this.a &= -17;
        }
        if (n(aVar.a, 64)) {
            this.f = aVar.f;
            this.g = 0;
            this.a &= -129;
        }
        if (n(aVar.a, 128)) {
            this.g = aVar.g;
            this.f = null;
            this.a &= -65;
        }
        if (n(aVar.a, 256)) {
            this.h = aVar.h;
        }
        if (n(aVar.a, 512)) {
            this.j = aVar.j;
            this.i = aVar.i;
        }
        if (n(aVar.a, 1024)) {
            this.k = aVar.k;
        }
        if (n(aVar.a, Message.FLAG_ERR)) {
            this.p = aVar.p;
        }
        if (n(aVar.a, Message.FLAG_REQ_BIT2)) {
            this.a &= -16385;
        }
        if (n(aVar.a, Message.FLAG_REQ_BIT1)) {
            this.a &= -8193;
        }
        if (n(aVar.a, Message.FLAG_DATA_TYPE)) {
            this.r = aVar.r;
        }
        if (n(aVar.a, 65536)) {
            this.m = aVar.m;
        }
        if (n(aVar.a, 131072)) {
            this.l = aVar.l;
        }
        if (n(aVar.a, Message.FLAG_RET)) {
            this.o.putAll(aVar.o);
            this.u = aVar.u;
        }
        if (n(aVar.a, 524288)) {
            this.t = aVar.t;
        }
        if (!this.m) {
            this.o.clear();
            int i2 = this.a;
            this.l = false;
            this.a = i2 & (-133121);
            this.u = true;
        }
        this.a |= aVar.a;
        this.n.b.putAll(aVar.n.b);
        D();
        return this;
    }

    @NonNull
    public T b() {
        if (this.q && !this.s) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.s = true;
        return (T) o();
    }

    @NonNull
    @CheckResult
    public T c() {
        return (T) J(DownsampleStrategy.c, new m());
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.collection.a, java.util.Map, uf1.b] */
    @Override // 
    @CheckResult
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t = (T) super.clone();
            ef1.f fVar = new ef1.f();
            t.n = fVar;
            fVar.b.putAll(this.n.b);
            ?? bVar = new uf1.b();
            t.o = bVar;
            bVar.putAll(this.o);
            t.q = false;
            t.s = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    public T e(@NonNull Class<?> cls) {
        if (this.s) {
            return (T) clone().e(cls);
        }
        this.p = cls;
        this.a |= Message.FLAG_ERR;
        D();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return m((a) obj);
        }
        return false;
    }

    @NonNull
    @CheckResult
    public T f(@NonNull com.bumptech.glide.load.engine.i iVar) {
        if (this.s) {
            return (T) clone().f(iVar);
        }
        l.c(iVar, "Argument must not be null");
        this.b = iVar;
        this.a |= 4;
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T g() {
        return (T) F(nf1.i.b, Boolean.TRUE);
    }

    public int hashCode() {
        char[] cArr = uf1.m.a;
        return uf1.m.h(uf1.m.h(uf1.m.h(uf1.m.h(uf1.m.h(uf1.m.h(uf1.m.h(uf1.m.g(this.t ? 1 : 0, uf1.m.g(0, uf1.m.g(this.m ? 1 : 0, uf1.m.g(this.l ? 1 : 0, uf1.m.g(this.j, uf1.m.g(this.i, uf1.m.g(this.h ? 1 : 0, uf1.m.h(uf1.m.g(0, uf1.m.h(uf1.m.g(this.g, uf1.m.h(uf1.m.g(this.e, uf1.m.g(Float.floatToIntBits(1.0f), 17)), this.d)), this.f)), null)))))))), this.b), this.c), this.n), this.o), this.p), this.k), this.r);
    }

    @NonNull
    @CheckResult
    public T i(@NonNull DownsampleStrategy downsampleStrategy) {
        ef1.e eVar = DownsampleStrategy.f;
        l.c(downsampleStrategy, "Argument must not be null");
        return (T) F(eVar, downsampleStrategy);
    }

    @NonNull
    @CheckResult
    public T j(@DrawableRes int i) {
        if (this.s) {
            return (T) clone().j(i);
        }
        this.e = i;
        int i2 = this.a | 32;
        this.d = null;
        this.a = i2 & (-17);
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T k(@Nullable Drawable drawable) {
        if (this.s) {
            return (T) clone().k(drawable);
        }
        this.d = drawable;
        int i = this.a | 16;
        this.e = 0;
        this.a = i & (-33);
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T l(@NonNull DecodeFormat decodeFormat) {
        l.b(decodeFormat);
        return (T) F(u.f, decodeFormat).F(nf1.i.a, decodeFormat);
    }

    public final boolean m(a<?> aVar) {
        aVar.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && this.e == aVar.e && uf1.m.b(this.d, aVar.d) && this.g == aVar.g && uf1.m.b(this.f, aVar.f) && this.h == aVar.h && this.i == aVar.i && this.j == aVar.j && this.l == aVar.l && this.m == aVar.m && this.t == aVar.t && this.b.equals(aVar.b) && this.c == aVar.c && this.n.equals(aVar.n) && this.o.equals(aVar.o) && this.p.equals(aVar.p) && uf1.m.b(this.k, aVar.k) && uf1.m.b(this.r, aVar.r);
    }

    @NonNull
    public T o() {
        this.q = true;
        return this;
    }

    @NonNull
    @CheckResult
    public T p(boolean z) {
        if (this.s) {
            return (T) clone().p(z);
        }
        this.t = z;
        this.a |= 524288;
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T q() {
        return (T) v(DownsampleStrategy.c, new m());
    }

    @NonNull
    @CheckResult
    public T t() {
        T t = (T) v(DownsampleStrategy.b, new n());
        t.u = true;
        return t;
    }

    @NonNull
    @CheckResult
    public T u() {
        T t = (T) v(DownsampleStrategy.a, new y());
        t.u = true;
        return t;
    }

    @NonNull
    public final a v(@NonNull DownsampleStrategy downsampleStrategy, @NonNull com.bumptech.glide.load.resource.bitmap.i iVar) {
        if (this.s) {
            return clone().v(downsampleStrategy, iVar);
        }
        i(downsampleStrategy);
        return L(iVar, false);
    }

    @NonNull
    @CheckResult
    public T w(int i, int i2) {
        if (this.s) {
            return (T) clone().w(i, i2);
        }
        this.j = i;
        this.i = i2;
        this.a |= 512;
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T x(@DrawableRes int i) {
        if (this.s) {
            return (T) clone().x(i);
        }
        this.g = i;
        int i2 = this.a | 128;
        this.f = null;
        this.a = i2 & (-65);
        D();
        return this;
    }

    @NonNull
    @CheckResult
    public T z(@Nullable Drawable drawable) {
        if (this.s) {
            return (T) clone().z(drawable);
        }
        this.f = drawable;
        int i = this.a | 64;
        this.g = 0;
        this.a = i & (-129);
        D();
        return this;
    }
}
