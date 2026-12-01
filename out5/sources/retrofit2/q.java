package retrofit2;

import java.io.IOException;
import java.util.ArrayList;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class q<T> implements retrofit2.b<T> {
    public final y a;
    public final Object[] b;
    public final okhttp3.f.a c;
    public final h<e0, T> d;
    public volatile boolean e;

    @GuardedBy("this")
    @Nullable
    public okhttp3.f f;

    @GuardedBy("this")
    @Nullable
    public Throwable g;

    @GuardedBy("this")
    public boolean h;

    public class a implements okhttp3.g {
        public final /* synthetic */ d a;

        public a(d dVar) {
            this.a = dVar;
        }

        @Override // okhttp3.g
        public final void a(okhttp3.f fVar, IOException iOException) {
            try {
                this.a.a(q.this, iOException);
            } catch (Throwable th) {
                b0.m(th);
                th.printStackTrace();
            }
        }

        @Override // okhttp3.g
        public final void b(okhttp3.f fVar, d0 d0Var) {
            d dVar = this.a;
            q qVar = q.this;
            try {
                try {
                    dVar.b(qVar, qVar.c(d0Var));
                } catch (Throwable th) {
                    b0.m(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                b0.m(th2);
                try {
                    dVar.a(qVar, th2);
                } catch (Throwable th3) {
                    b0.m(th3);
                    th3.printStackTrace();
                }
            }
        }
    }

    public static final class b extends e0 {
        public final e0 c;
        public final gz1.y d;

        @Nullable
        public IOException e;

        public class a extends gz1.m {
            public a(gz1.j jVar) {
                super(jVar);
            }

            @Override // gz1.m, gz1.d0
            public final long v(gz1.g gVar, long j) throws IOException {
                try {
                    return super.v(gVar, j);
                } catch (IOException e) {
                    b.this.e = e;
                    throw e;
                }
            }
        }

        public b(e0 e0Var) {
            this.c = e0Var;
            this.d = gz1.s.b(new a(e0Var.n()));
        }

        @Override // okhttp3.e0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.c.close();
        }

        @Override // okhttp3.e0
        public final long h() {
            return this.c.h();
        }

        @Override // okhttp3.e0
        public final okhttp3.v i() {
            return this.c.i();
        }

        @Override // okhttp3.e0
        public final gz1.j n() {
            return this.d;
        }
    }

    public static final class c extends e0 {

        @Nullable
        public final okhttp3.v c;
        public final long d;

        public c(@Nullable okhttp3.v vVar, long j) {
            this.c = vVar;
            this.d = j;
        }

        @Override // okhttp3.e0
        public final long h() {
            return this.d;
        }

        @Override // okhttp3.e0
        public final okhttp3.v i() {
            return this.c;
        }

        @Override // okhttp3.e0
        public final gz1.j n() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public q(y yVar, Object[] objArr, okhttp3.f.a aVar, h<e0, T> hVar) {
        this.a = yVar;
        this.b = objArr;
        this.c = aVar;
        this.d = hVar;
    }

    public final okhttp3.f a() throws IOException {
        okhttp3.t tVarB;
        y yVar = this.a;
        yVar.getClass();
        Object[] objArr = this.b;
        int length = objArr.length;
        u<?>[] uVarArr = yVar.j;
        if (length != uVarArr.length) {
            throw new IllegalArgumentException(com.alibaba.fastjson.serializer.b.c(uVarArr.length, ")", androidx.core.app.q.a(length, "Argument count (", ") doesn't match expected count (")));
        }
        x xVar = new x(yVar.c, yVar.b, yVar.d, yVar.e, yVar.f, yVar.g, yVar.h, yVar.i);
        if (yVar.k) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            uVarArr[i].a(xVar, objArr[i]);
        }
        okhttp3.t.a aVar = xVar.d;
        if (aVar != null) {
            tVarB = aVar.b();
        } else {
            String link = xVar.c;
            okhttp3.t tVar = xVar.b;
            tVar.getClass();
            kotlin.jvm.internal.i.f(link, "link");
            okhttp3.t.a aVarG = tVar.g(link);
            tVarB = aVarG != null ? aVarG.b() : null;
            if (tVarB == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + tVar + ", Relative: " + xVar.c);
            }
        }
        c0 aVar2 = xVar.k;
        if (aVar2 == null) {
            okhttp3.r.a aVar3 = xVar.j;
            if (aVar3 != null) {
                aVar2 = new okhttp3.r(aVar3.a, aVar3.b);
            } else {
                okhttp3.w.a aVar4 = xVar.i;
                if (aVar4 != null) {
                    ArrayList arrayList2 = aVar4.c;
                    if (arrayList2.isEmpty()) {
                        throw new IllegalStateException("Multipart body must have at least one part.");
                    }
                    aVar2 = new okhttp3.w(aVar4.a, aVar4.b, wy1.d.w(arrayList2));
                } else if (xVar.h) {
                    c0.a.getClass();
                    aVar2 = c0.a.b(new byte[0], null, 0);
                }
            }
        }
        okhttp3.v vVar = xVar.g;
        okhttp3.s.a aVar5 = xVar.f;
        if (vVar != null) {
            if (aVar2 != null) {
                aVar2 = new x.a(aVar2, vVar);
            } else {
                aVar5.a("Content-Type", vVar.a);
            }
        }
        okhttp3.y.a aVar6 = xVar.e;
        aVar6.getClass();
        aVar6.a = tVarB;
        aVar6.d(aVar5.d());
        aVar6.e(xVar.a, aVar2);
        aVar6.f(n.class, new n(yVar.a, arrayList));
        return this.c.a(aVar6.b());
    }

    @GuardedBy("this")
    public final okhttp3.f b() throws IOException {
        okhttp3.f fVar = this.f;
        if (fVar != null) {
            return fVar;
        }
        Throwable th = this.g;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            okhttp3.f fVarA = a();
            this.f = fVarA;
            return fVarA;
        } catch (IOException | Error | RuntimeException e) {
            b0.m(e);
            this.g = e;
            throw e;
        }
    }

    public final z<T> c(d0 d0Var) throws IOException {
        e0 e0Var = d0Var.h;
        d0.a aVarI = d0Var.i();
        aVarI.g = new c(e0Var.i(), e0Var.h());
        d0 d0VarA = aVarI.a();
        int i = d0VarA.e;
        if (i < 200 || i >= 300) {
            try {
                gz1.g gVar = new gz1.g();
                e0Var.n().V(gVar);
                okhttp3.v vVarI = e0Var.i();
                long jH = e0Var.h();
                e0.b.getClass();
                f0 f0Var = new f0(gVar, vVarI, jH);
                if (d0VarA.h()) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                z<T> zVar = new z<>(d0VarA, null, f0Var);
                e0Var.close();
                return zVar;
            } catch (Throwable th) {
                e0Var.close();
                throw th;
            }
        }
        if (i == 204 || i == 205) {
            e0Var.close();
            if (d0VarA.h()) {
                return new z<>(d0VarA, null, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        }
        b bVar = new b(e0Var);
        try {
            T tA = this.d.a(bVar);
            if (d0VarA.h()) {
                return new z<>(d0VarA, tA, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = bVar.e;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // retrofit2.b
    public final void cancel() {
        okhttp3.f fVar;
        this.e = true;
        synchronized (this) {
            fVar = this.f;
        }
        if (fVar != null) {
            fVar.cancel();
        }
    }

    public final Object clone() throws CloneNotSupportedException {
        return new q(this.a, this.b, this.c, this.d);
    }

    @Override // retrofit2.b
    public final z<T> execute() throws IOException {
        okhttp3.f fVarB;
        synchronized (this) {
            if (this.h) {
                throw new IllegalStateException("Already executed.");
            }
            this.h = true;
            fVarB = b();
        }
        if (this.e) {
            fVarB.cancel();
        }
        return c(fVarB.execute());
    }

    @Override // retrofit2.b
    public final synchronized okhttp3.y h() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return b().h();
    }

    @Override // retrofit2.b
    public final boolean isCanceled() {
        boolean z = true;
        if (this.e) {
            return true;
        }
        synchronized (this) {
            try {
                okhttp3.f fVar = this.f;
                if (fVar == null || !fVar.isCanceled()) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // retrofit2.b
    public final void s(d<T> dVar) {
        okhttp3.f fVar;
        Throwable th;
        synchronized (this) {
            try {
                if (this.h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.h = true;
                fVar = this.f;
                th = this.g;
                if (fVar == null && th == null) {
                    try {
                        okhttp3.f fVarA = a();
                        this.f = fVarA;
                        fVar = fVarA;
                    } catch (Throwable th2) {
                        th = th2;
                        b0.m(th);
                        this.g = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            dVar.a(this, th);
            return;
        }
        if (this.e) {
            fVar.cancel();
        }
        fVar.C(new a(dVar));
    }

    @Override // retrofit2.b
    public final retrofit2.b clone() {
        return new q(this.a, this.b, this.c, this.d);
    }
}
