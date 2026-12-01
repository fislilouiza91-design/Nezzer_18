package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.v;
import kotlin.l;
import okhttp3.d0;
import okhttp3.n;
import okhttp3.q;
import okhttp3.x;
import okhttp3.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements okhttp3.f {
    public final i a;

    @NotNull
    public final q b;
    public final f c;
    public final AtomicBoolean d;
    public Object e;
    public d f;

    @Nullable
    public h g;

    @Nullable
    public c h;
    public boolean i;
    public boolean j;
    public boolean k;
    public volatile boolean l;
    public volatile c m;

    @Nullable
    public volatile h n;

    @NotNull
    public final x o;

    @NotNull
    public final y p;

    public final class a implements Runnable {

        @NotNull
        public volatile AtomicInteger a = new AtomicInteger(0);
        public final okhttp3.g b;

        public a(okhttp3.g gVar) {
            this.b = gVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n nVar;
            String strConcat = "OkHttp ".concat(e.this.p.b.h());
            Thread currentThread = Thread.currentThread();
            kotlin.jvm.internal.i.e(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName(strConcat);
            try {
                e.this.c.h();
                boolean z = false;
                try {
                    try {
                        try {
                            this.b.b(e.this, e.this.d());
                            nVar = e.this.o.a;
                        } catch (IOException e) {
                            e = e;
                            z = true;
                            if (z) {
                                okhttp3.internal.platform.i.c.getClass();
                                okhttp3.internal.platform.i iVar = okhttp3.internal.platform.i.a;
                                StringBuilder sb = new StringBuilder("Callback failure for ");
                                e eVar = e.this;
                                StringBuilder sb2 = new StringBuilder();
                                ah0.a.a(eVar.l ? "canceled " : "", "call", " to ", sb2);
                                sb2.append(eVar.p.b.h());
                                sb.append(sb2.toString());
                                String string = sb.toString();
                                iVar.getClass();
                                okhttp3.internal.platform.i.i(string, 4, e);
                            } else {
                                this.b.a(e.this, e);
                            }
                            nVar = e.this.o.a;
                        } catch (Throwable th) {
                            th = th;
                            z = true;
                            e.this.cancel();
                            if (!z) {
                                IOException iOException = new IOException("canceled due to " + th);
                                kotlin.b.a(iOException, th);
                                this.b.a(e.this, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        e.this.o.a.c(this);
                        throw th2;
                    }
                } catch (IOException e2) {
                    e = e2;
                } catch (Throwable th3) {
                    th = th3;
                }
                nVar.c(this);
                currentThread.setName(name);
            } catch (Throwable th4) {
                currentThread.setName(name);
                throw th4;
            }
        }
    }

    public static final class b extends WeakReference<e> {

        @Nullable
        public final Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull e referent, @Nullable Object obj) {
            super(referent);
            kotlin.jvm.internal.i.f(referent, "referent");
            this.a = obj;
        }
    }

    public e(@NotNull x client, @NotNull y originalRequest) {
        kotlin.jvm.internal.i.f(client, "client");
        kotlin.jvm.internal.i.f(originalRequest, "originalRequest");
        this.o = client;
        this.p = originalRequest;
        this.a = client.b.a;
        this.b = client.e.a;
        f fVar = new f(this);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        fVar.g(0);
        l lVar = l.a;
        this.c = fVar;
        this.d = new AtomicBoolean();
        this.k = true;
    }

    @Override // okhttp3.f
    public final void C(@NotNull okhttp3.g gVar) {
        a next;
        if (!this.d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        okhttp3.internal.platform.i.c.getClass();
        this.e = okhttp3.internal.platform.i.a.g();
        this.b.c(this);
        n nVar = this.o.a;
        a aVar = new a(gVar);
        nVar.getClass();
        synchronized (nVar) {
            nVar.b.add(aVar);
            String str = this.p.b.e;
            Iterator<a> it = nVar.c.iterator();
            do {
                if (!it.hasNext()) {
                    Iterator<a> it2 = nVar.b.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!kotlin.jvm.internal.i.a(e.this.p.b.e, str));
                } else {
                    next = it.next();
                }
            } while (!kotlin.jvm.internal.i.a(e.this.p.b.e, str));
            if (next != null) {
                aVar.a = next.a;
            }
            l lVar = l.a;
        }
        nVar.d();
    }

    public final void a(@NotNull h hVar) {
        byte[] bArr = wy1.d.a;
        if (this.g != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.g = hVar;
        hVar.o.add(new b(this, this.e));
    }

    public final <E extends IOException> E b(E e) {
        E interruptedIOException;
        Socket socketG;
        byte[] bArr = wy1.d.a;
        h hVar = this.g;
        if (hVar != null) {
            synchronized (hVar) {
                socketG = g();
            }
            if (this.g == null) {
                if (socketG != null) {
                    wy1.d.d(socketG);
                }
                this.b.h(this, hVar);
            } else if (socketG != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (this.c.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (e != null) {
                interruptedIOException.initCause(e);
            }
        } else {
            interruptedIOException = e;
        }
        if (e == null) {
            this.b.a(this);
            return interruptedIOException;
        }
        q qVar = this.b;
        kotlin.jvm.internal.i.c(interruptedIOException);
        qVar.b(this, interruptedIOException);
        return interruptedIOException;
    }

    public final void c(boolean z) {
        c cVar;
        synchronized (this) {
            if (!this.k) {
                throw new IllegalStateException("released");
            }
            l lVar = l.a;
        }
        if (z && (cVar = this.m) != null) {
            cVar.e.cancel();
            cVar.b.e(cVar, true, true, null);
        }
        this.h = null;
    }

    @Override // okhttp3.f
    public final void cancel() {
        Socket socket;
        if (this.l) {
            return;
        }
        this.l = true;
        c cVar = this.m;
        if (cVar != null) {
            cVar.e.cancel();
        }
        h hVar = this.n;
        if (hVar != null && (socket = hVar.b) != null) {
            wy1.d.d(socket);
        }
        this.b.getClass();
    }

    public final Object clone() {
        return new e(this.o, this.p);
    }

    @NotNull
    public final d0 d() throws IOException {
        ArrayList arrayList = new ArrayList();
        v.q(arrayList, this.o.c);
        arrayList.add(new yy1.i(this.o));
        arrayList.add(new yy1.a(this.o.j));
        arrayList.add(new okhttp3.internal.cache.a(this.o.k));
        arrayList.add(okhttp3.internal.connection.a.a);
        v.q(arrayList, this.o.d);
        arrayList.add(new yy1.b());
        y yVar = this.p;
        x xVar = this.o;
        try {
            try {
                d0 d0VarC = new yy1.g(this, arrayList, 0, null, yVar, xVar.x, xVar.y, xVar.z).c(this.p);
                if (this.l) {
                    wy1.d.c(d0VarC);
                    throw new IOException("Canceled");
                }
                f(null);
                return d0VarC;
            } catch (IOException e) {
                IOException iOExceptionF = f(e);
                if (iOExceptionF == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw iOExceptionF;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                f(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:46:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final <E extends IOException> E e(@NotNull c exchange, boolean z, boolean z2, E e) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        kotlin.jvm.internal.i.f(exchange, "exchange");
        if (exchange.equals(this.m)) {
            synchronized (this) {
                z3 = false;
                if (z) {
                    try {
                        if (this.i) {
                            if (z) {
                                this.i = false;
                            }
                            if (z2) {
                                this.j = false;
                            }
                            z5 = this.i;
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (!z5) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        } else if (z2 || !this.j) {
                            z4 = false;
                        } else {
                            if (z) {
                                this.i = false;
                            }
                            if (z2) {
                                this.j = false;
                            }
                            z5 = this.i;
                            if (z5 || this.j) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!z5 && !this.j && !this.k) {
                                z3 = true;
                            }
                            z4 = z3;
                            z3 = z6;
                        }
                        l lVar = l.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z2) {
                    }
                    z4 = false;
                    l lVar2 = l.a;
                }
            }
            if (z3) {
                this.m = null;
                h hVar = this.g;
                if (hVar != null) {
                    hVar.i();
                }
            }
            if (z4) {
                return (E) b(e);
            }
        }
        return e;
    }

    @Override // okhttp3.f
    @NotNull
    public final d0 execute() {
        if (!this.d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.c.h();
        okhttp3.internal.platform.i.c.getClass();
        this.e = okhttp3.internal.platform.i.a.g();
        this.b.c(this);
        try {
            n nVar = this.o.a;
            synchronized (nVar) {
                nVar.d.add(this);
            }
            d0 d0VarD = d();
            n nVar2 = this.o.a;
            nVar2.b(nVar2.d, this);
            return d0VarD;
        } catch (Throwable th) {
            n nVar3 = this.o.a;
            nVar3.b(nVar3.d, this);
            throw th;
        }
    }

    @Nullable
    public final IOException f(@Nullable IOException iOException) {
        boolean z;
        synchronized (this) {
            try {
                z = false;
                if (this.k) {
                    this.k = false;
                    if (!this.i && !this.j) {
                        z = true;
                    }
                }
                l lVar = l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z ? b(iOException) : iOException;
    }

    @Nullable
    public final Socket g() {
        h hVar = this.g;
        kotlin.jvm.internal.i.c(hVar);
        byte[] bArr = wy1.d.a;
        ArrayList arrayList = hVar.o;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (kotlin.jvm.internal.i.a((e) ((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i);
        this.g = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        hVar.p = System.nanoTime();
        i iVar = this.a;
        iVar.getClass();
        byte[] bArr2 = wy1.d.a;
        boolean z = hVar.i;
        xy1.d dVar = iVar.b;
        if (!z && iVar.e != 0) {
            dVar.c(iVar.c, 0L);
            return null;
        }
        hVar.i = true;
        ConcurrentLinkedQueue<h> concurrentLinkedQueue = iVar.d;
        concurrentLinkedQueue.remove(hVar);
        if (concurrentLinkedQueue.isEmpty()) {
            dVar.a();
        }
        Socket socket = hVar.c;
        kotlin.jvm.internal.i.c(socket);
        return socket;
    }

    @Override // okhttp3.f
    @NotNull
    public final y h() {
        return this.p;
    }

    @Override // okhttp3.f
    public final boolean isCanceled() {
        return this.l;
    }
}
