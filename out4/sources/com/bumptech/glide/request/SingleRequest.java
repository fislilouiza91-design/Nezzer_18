package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.ae.model.LogModel;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.n;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.model.Model;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import rf1.j;
import uf1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class SingleRequest<R> implements d, rf1.i, h {
    public static final boolean D = Log.isLoggable("GlideRequest", 2);

    @GuardedBy("requestLock")
    public boolean A;
    public long B;

    @Nullable
    public final RuntimeException C;
    public final vf1.d.a a;
    public final Object b;

    @Nullable
    public final e c;
    public final Object d;
    public final Context e;
    public final com.bumptech.glide.e f;

    @Nullable
    public final Object g;
    public final Class<R> h;
    public final a<?> i;
    public final int j;
    public final int k;
    public final Priority l;
    public final j<R> m;

    @Nullable
    public final ArrayList n;
    public final sf1.g<? super R> o;
    public final Executor p;

    @GuardedBy("requestLock")
    public s<R> q;

    @GuardedBy("requestLock")
    public n r;

    @GuardedBy("requestLock")
    public Engine.c s;
    public volatile Engine t;

    @GuardedBy("requestLock")
    public Status u;

    @Nullable
    @GuardedBy("requestLock")
    public Drawable v;

    @Nullable
    @GuardedBy("requestLock")
    public Drawable w;

    @Nullable
    @GuardedBy("requestLock")
    public Drawable x;

    @GuardedBy("requestLock")
    public int y;

    @GuardedBy("requestLock")
    public int z;

    public enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public SingleRequest(Context context, com.bumptech.glide.e eVar, @NonNull Object obj, @Nullable Object obj2, Class cls, a aVar, int i, int i2, Priority priority, j jVar, @Nullable e eVar2, @Nullable ArrayList arrayList, RequestCoordinator requestCoordinator, Engine engine, sf1.g gVar, Executor executor) {
        if (D) {
            String.valueOf(hashCode());
        }
        this.a = new vf1.d.a();
        this.b = obj;
        this.e = context;
        this.f = eVar;
        this.g = obj2;
        this.h = cls;
        this.i = aVar;
        this.j = i;
        this.k = i2;
        this.l = priority;
        this.m = jVar;
        this.c = eVar2;
        this.n = arrayList;
        this.d = requestCoordinator;
        this.t = engine;
        this.o = gVar;
        this.p = executor;
        this.u = Status.PENDING;
        if (this.C == null && eVar.h.a.containsKey(com.bumptech.glide.c.C0014c.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean a() {
        boolean z;
        synchronized (this.b) {
            z = this.u == Status.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // rf1.i
    public final void b(int i, int i2) {
        Object obj;
        SingleRequest<R> singleRequest = this;
        int iRound = i;
        singleRequest.a.a();
        Object obj2 = singleRequest.b;
        synchronized (obj2) {
            try {
                try {
                    boolean z = D;
                    if (z) {
                        int i3 = uf1.h.a;
                        SystemClock.elapsedRealtimeNanos();
                    }
                    if (singleRequest.u == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        singleRequest.u = status;
                        singleRequest.i.getClass();
                        if (iRound != Integer.MIN_VALUE) {
                            iRound = Math.round(iRound * 1.0f);
                        }
                        singleRequest.y = iRound;
                        singleRequest.z = i2 == Integer.MIN_VALUE ? i2 : Math.round(1.0f * i2);
                        if (z) {
                            int i4 = uf1.h.a;
                            SystemClock.elapsedRealtimeNanos();
                        }
                        Engine engine = singleRequest.t;
                        try {
                            com.bumptech.glide.e eVar = singleRequest.f;
                            Object obj3 = singleRequest.g;
                            a<?> aVar = singleRequest.i;
                            try {
                                ef1.c cVar = aVar.k;
                                int i5 = singleRequest.y;
                                try {
                                    int i6 = singleRequest.z;
                                    Class<?> cls = aVar.p;
                                    try {
                                        Class<R> cls2 = singleRequest.h;
                                        Priority priority = singleRequest.l;
                                        try {
                                            com.bumptech.glide.load.engine.i iVar = aVar.b;
                                            androidx.collection.a aVar2 = aVar.o;
                                            try {
                                                boolean z2 = aVar.l;
                                                boolean z3 = aVar.u;
                                                try {
                                                    ef1.f fVar = aVar.n;
                                                    boolean z4 = aVar.h;
                                                    boolean z5 = aVar.v;
                                                    boolean z6 = aVar.t;
                                                    Executor executor = singleRequest.p;
                                                    Object obj4 = obj2;
                                                    try {
                                                        singleRequest.s = engine.loadWithVariant(eVar, obj3, cVar, i5, i6, cls, cls2, priority, iVar, aVar2, z2, z3, fVar, z4, false, z5, z6, singleRequest, executor);
                                                        if (singleRequest.u != status) {
                                                            singleRequest.s = null;
                                                        }
                                                        if (z) {
                                                            int i7 = uf1.h.a;
                                                            SystemClock.elapsedRealtimeNanos();
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        obj = obj4;
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    obj = obj2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                obj = obj2;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj = obj2;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        obj = obj2;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    obj = obj2;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                obj = obj2;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    obj = obj2;
                }
            } catch (Throwable th10) {
                th = th10;
                obj = singleRequest;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    @Override // com.bumptech.glide.request.d
    public final void begin() {
        synchronized (this.b) {
            try {
                if (this.A) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.a.a();
                int i = uf1.h.a;
                SystemClock.elapsedRealtimeNanos();
                if (this.g == null) {
                    if (m.i(this.j, this.k)) {
                        this.y = this.j;
                        this.z = this.k;
                    }
                    if (this.x == null) {
                        this.i.getClass();
                        this.x = null;
                    }
                    i(new GlideException("Received null model"), this.x == null ? 5 : 3);
                    return;
                }
                Status status = this.u;
                if (status == Status.RUNNING) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (status == Status.COMPLETE) {
                    k(this.q, DataSource.MEMORY_CACHE, false);
                    return;
                }
                ArrayList<f> arrayList = this.n;
                if (arrayList != null) {
                    for (f fVar : arrayList) {
                        if (fVar instanceof c) {
                            ((c) fVar).getClass();
                        }
                    }
                }
                Status status2 = Status.WAITING_FOR_SIZE;
                this.u = status2;
                if (m.i(this.j, this.k)) {
                    b(this.j, this.k);
                } else {
                    this.m.c(this);
                }
                Status status3 = this.u;
                if (status3 == Status.RUNNING || status3 == status2) {
                    ?? r1 = this.d;
                    if ((r1 == 0 || r1.d(this)) && this.r == null) {
                        this.m.f(e());
                    }
                }
                if (D) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean c() {
        boolean z;
        synchronized (this.b) {
            z = this.u == Status.CLEARED;
        }
        return z;
    }

    @GuardedBy("requestLock")
    public final void d() {
        if (this.A) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.a.a();
        this.m.e(this);
        Engine.c cVar = this.s;
        if (cVar != null) {
            synchronized (Engine.this) {
                cVar.a.i(cVar.b);
            }
            this.s = null;
        }
    }

    @GuardedBy("requestLock")
    public final Drawable e() {
        int i;
        if (this.w == null) {
            a<?> aVar = this.i;
            Drawable drawable = aVar.f;
            this.w = drawable;
            if (drawable == null && (i = aVar.g) > 0) {
                Resources.Theme theme = aVar.r;
                Context context = this.e;
                if (theme == null) {
                    theme = context.getTheme();
                }
                this.w = lf1.g.a(context, context, i, theme);
            }
        }
        return this.w;
    }

    @Override // com.bumptech.glide.request.d
    public final boolean f() {
        boolean z;
        synchronized (this.b) {
            z = this.u == Status.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0019 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0023, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0028, code lost:
    
        r6 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(com.bumptech.glide.load.engine.n r6) {
        /*
            r5 = this;
            r0 = 0
            java.lang.Object r1 = r5.b     // Catch: java.lang.Throwable -> L2a
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L2a
            com.bumptech.glide.load.engine.s<Z> r2 = r6.c     // Catch: java.lang.Throwable -> L19
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L19
            boolean r3 = r2 instanceof android.graphics.drawable.Drawable     // Catch: java.lang.Throwable -> L19
            if (r3 == 0) goto L1b
            rf1.j<R> r3 = r5.m     // Catch: java.lang.Throwable -> L19
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2     // Catch: java.lang.Throwable -> L19
            r3.f(r2)     // Catch: java.lang.Throwable -> L19
            r5.r = r6     // Catch: java.lang.Throwable -> L19
            r6 = r0
            goto L1b
        L19:
            r6 = move-exception
            goto L28
        L1b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L24
            if (r6 == 0) goto L23
            com.bumptech.glide.load.engine.Engine r0 = r5.t
            r0.release(r6)
        L23:
            return
        L24:
            r0 = move-exception
            r4 = r0
            r0 = r6
            r6 = r4
        L28:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L19
            throw r6     // Catch: java.lang.Throwable -> L2a
        L2a:
            r6 = move-exception
            if (r0 == 0) goto L32
            com.bumptech.glide.load.engine.Engine r1 = r5.t
            r1.release(r0)
        L32:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.g(com.bumptech.glide.load.engine.n):void");
    }

    @Override // com.bumptech.glide.request.d
    public final boolean h(d dVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        a<?> aVar;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        a<?> aVar2;
        Priority priority2;
        int size2;
        boolean zIsEquivalentTo;
        boolean zM;
        if (!(dVar instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.b) {
            try {
                i = this.j;
                i2 = this.k;
                obj = this.g;
                cls = this.h;
                aVar = this.i;
                priority = this.l;
                ArrayList arrayList = this.n;
                size = arrayList != null ? arrayList.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        SingleRequest singleRequest = (SingleRequest) dVar;
        synchronized (singleRequest.b) {
            try {
                i3 = singleRequest.j;
                i4 = singleRequest.k;
                obj2 = singleRequest.g;
                cls2 = singleRequest.h;
                aVar2 = singleRequest.i;
                priority2 = singleRequest.l;
                ArrayList arrayList2 = singleRequest.n;
                size2 = arrayList2 != null ? arrayList2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i != i3 || i2 != i4) {
            return false;
        }
        char[] cArr = m.a;
        if (obj == null) {
            zIsEquivalentTo = obj2 == null;
        } else {
            zIsEquivalentTo = obj instanceof Model ? ((Model) obj).isEquivalentTo(obj2) : obj.equals(obj2);
        }
        if (!zIsEquivalentTo || !cls.equals(cls2)) {
            return false;
        }
        if (aVar == null) {
            zM = aVar2 == null;
        } else {
            zM = aVar.m(aVar2);
        }
        return zM && priority == priority2 && size == size2;
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    public final void i(GlideException glideException, int i) {
        boolean zB;
        int i2;
        this.a.a();
        synchronized (this.b) {
            try {
                glideException.setOrigin(this.C);
                int i3 = this.f.i;
                if (i3 <= i) {
                    Objects.toString(this.g);
                    if (i3 <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                Drawable drawableE = null;
                this.s = null;
                this.u = Status.FAILED;
                ?? r1 = this.d;
                if (r1 != 0) {
                    r1.g(this);
                }
                boolean z = true;
                this.A = true;
                try {
                    ArrayList<f> arrayList = this.n;
                    if (arrayList != null) {
                        zB = false;
                        for (f fVar : arrayList) {
                            Object obj = this.g;
                            j<R> jVar = this.m;
                            ?? r8 = this.d;
                            zB |= fVar.b(glideException, obj, jVar, r8 == 0 || !r8.b().a());
                        }
                    } else {
                        zB = false;
                    }
                    e eVar = this.c;
                    if (eVar != null) {
                        Object obj2 = this.g;
                        j<R> jVar2 = this.m;
                        ?? r7 = this.d;
                        eVar.b(glideException, obj2, jVar2, r7 == 0 || !r7.b().a());
                    }
                    if (!zB) {
                        ?? r10 = this.d;
                        if (r10 != 0 && !r10.d(this)) {
                            z = false;
                        }
                        if (z) {
                            if (this.g == null) {
                                if (this.x == null) {
                                    this.i.getClass();
                                    this.x = null;
                                }
                                drawableE = this.x;
                            }
                            if (drawableE == null) {
                                if (this.v == null) {
                                    a<?> aVar = this.i;
                                    Drawable drawable = aVar.d;
                                    this.v = drawable;
                                    if (drawable == null && (i2 = aVar.e) > 0) {
                                        Resources.Theme theme = aVar.r;
                                        Context context = this.e;
                                        if (theme == null) {
                                            theme = context.getTheme();
                                        }
                                        this.v = lf1.g.a(context, context, i2, theme);
                                    }
                                }
                                drawableE = this.v;
                            }
                            if (drawableE == null) {
                                drawableE = e();
                            }
                            this.m.j(drawableE);
                        }
                    }
                    this.A = false;
                } catch (Throwable th) {
                    this.A = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            try {
                Status status = this.u;
                z = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    @Override // com.bumptech.glide.request.d
    public final void j() {
        synchronized (this.b) {
            try {
                if (this.A) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.a.a();
                Status status = this.u;
                Status status2 = Status.CLEARED;
                if (status == status2) {
                    return;
                }
                d();
                s<R> sVar = this.q;
                n nVar = null;
                if (sVar != null) {
                    this.q = null;
                } else {
                    sVar = null;
                }
                n nVar2 = this.r;
                if (nVar2 != null) {
                    this.r = null;
                    nVar = nVar2;
                }
                ?? r4 = this.d;
                if (r4 == 0 || r4.k(this)) {
                    this.m.h(e());
                }
                this.u = status2;
                if (sVar != null) {
                    this.t.release(sVar);
                }
                if (nVar != null) {
                    this.t.release(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    public final void k(s<?> sVar, DataSource dataSource, boolean z) {
        this.a.a();
        s<?> sVar2 = null;
        try {
            synchronized (this.b) {
                try {
                    this.s = null;
                    if (sVar == null) {
                        i(new GlideException("Expected to receive a Resource<R> with an object of " + this.h + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = sVar.get();
                    try {
                        if (obj == null || !this.h.isAssignableFrom(obj.getClass())) {
                            this.q = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.h);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(sVar);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            i(new GlideException(sb.toString()), 5);
                        } else {
                            ?? r0 = this.d;
                            if (r0 == 0 || r0.e(this)) {
                                l(sVar, obj, dataSource, z);
                                return;
                            } else {
                                this.q = null;
                                this.u = Status.COMPLETE;
                            }
                        }
                        this.t.release(sVar);
                    } catch (Throwable th) {
                        sVar2 = sVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (sVar2 != null) {
                this.t.release(sVar2);
            }
            throw th3;
        }
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [com.bumptech.glide.request.RequestCoordinator, java.lang.Object] */
    @GuardedBy("requestLock")
    public final void l(s<R> sVar, R r, DataSource dataSource, boolean z) {
        boolean z2;
        ?? r13 = this.d;
        boolean z3 = r13 == 0 || !r13.b().a();
        this.u = Status.COMPLETE;
        this.q = sVar;
        int i = this.f.i;
        Object obj = this.g;
        if (i <= 3) {
            Objects.toString(dataSource);
            Objects.toString(obj);
            int i2 = uf1.h.a;
            SystemClock.elapsedRealtimeNanos();
        }
        if (r13 != 0) {
            r13.i(this);
        }
        this.A = true;
        try {
            if (obj instanceof LogModel) {
                ((LogModel) obj).finishTimeStamp = this.B;
            }
            ArrayList<f> arrayList = this.n;
            if (arrayList != null) {
                z2 = false;
                for (f fVar : arrayList) {
                    R r2 = r;
                    DataSource dataSource2 = dataSource;
                    boolean zA = fVar.a(r2, this.g, this.m, dataSource2, z3) | z2;
                    if (fVar instanceof c) {
                        zA |= ((c) fVar).c();
                    }
                    z2 = zA;
                    r = r2;
                    dataSource = dataSource2;
                }
            } else {
                z2 = false;
            }
            R r3 = r;
            DataSource dataSource3 = dataSource;
            e eVar = this.c;
            if (eVar != null) {
                eVar.a(r3, this.g, this.m, dataSource3, z3);
            }
            if (!z2) {
                this.m.d(r3, this.o.a(dataSource3, z3));
            }
        } finally {
            this.A = false;
        }
    }

    @Override // com.bumptech.glide.request.d
    public final void pause() {
        synchronized (this.b) {
            try {
                if (isRunning()) {
                    j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.b) {
            obj = this.g;
            cls = this.h;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
