package az1;

import aq0.a0;
import gz1.b0;
import gz1.d0;
import gz1.e0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o {
    public long a;
    public long b;
    public long c;
    public long d;
    public final ArrayDeque<okhttp3.s> e;
    public boolean f;

    @NotNull
    public final b g;

    @NotNull
    public final a h;

    @NotNull
    public final c i;

    @NotNull
    public final c j;

    @Nullable
    public ErrorCode k;

    @Nullable
    public IOException l;
    public final int m;

    @NotNull
    public final d n;

    public final class a implements b0 {
        public final gz1.g a = new gz1.g();
        public boolean b;
        public final boolean c;

        public a(boolean z) {
            this.c = z;
        }

        @Override // gz1.b0
        public final void a0(@NotNull gz1.g source, long j) throws IOException {
            kotlin.jvm.internal.i.f(source, "source");
            byte[] bArr = wy1.d.a;
            gz1.g gVar = this.a;
            gVar.a0(source, j);
            while (gVar.b >= 16384) {
                f(false);
            }
        }

        @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            o oVar = o.this;
            byte[] bArr = wy1.d.a;
            synchronized (oVar) {
                if (this.b) {
                    return;
                }
                boolean z = o.this.f() == null;
                kotlin.l lVar = kotlin.l.a;
                o oVar2 = o.this;
                if (!oVar2.h.c) {
                    if (this.a.b > 0) {
                        while (this.a.b > 0) {
                            f(true);
                        }
                    } else if (z) {
                        oVar2.n.y(oVar2.m, true, null, 0L);
                    }
                }
                synchronized (o.this) {
                    this.b = true;
                    kotlin.l lVar2 = kotlin.l.a;
                }
                o.this.n.flush();
                o.this.a();
            }
        }

        @Override // gz1.b0
        @NotNull
        public final e0 d() {
            return o.this.j;
        }

        public final void f(boolean z) throws IOException {
            long jMin;
            boolean z2;
            synchronized (o.this) {
                try {
                    o.this.j.h();
                    while (true) {
                        try {
                            o oVar = o.this;
                            if (oVar.c < oVar.d || this.c || this.b || oVar.f() != null) {
                                break;
                            } else {
                                o.this.l();
                            }
                        } catch (Throwable th) {
                            o.this.j.k();
                            throw th;
                        }
                    }
                    o.this.j.k();
                    o.this.b();
                    o oVar2 = o.this;
                    jMin = Math.min(oVar2.d - oVar2.c, this.a.b);
                    o oVar3 = o.this;
                    oVar3.c += jMin;
                    z2 = z && jMin == this.a.b && oVar3.f() == null;
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            o.this.j.h();
            try {
                o oVar4 = o.this;
                oVar4.n.y(oVar4.m, z2, this.a, jMin);
            } finally {
                o.this.j.k();
            }
        }

        @Override // gz1.b0, java.io.Flushable
        public final void flush() throws IOException {
            o oVar = o.this;
            byte[] bArr = wy1.d.a;
            synchronized (oVar) {
                o.this.b();
                kotlin.l lVar = kotlin.l.a;
            }
            while (this.a.b > 0) {
                f(false);
                o.this.n.flush();
            }
        }
    }

    public final class b implements d0 {

        @NotNull
        public final gz1.g a = new gz1.g();

        @NotNull
        public final gz1.g b = new gz1.g();
        public boolean c;
        public final long d;
        public boolean e;

        public b(long j, boolean z) {
            this.d = j;
            this.e = z;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            long j;
            synchronized (o.this) {
                this.c = true;
                gz1.g gVar = this.b;
                j = gVar.b;
                gVar.f();
                o oVar = o.this;
                if (oVar == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                oVar.notifyAll();
                kotlin.l lVar = kotlin.l.a;
            }
            if (j > 0) {
                f(j);
            }
            o.this.a();
        }

        @Override // gz1.d0
        @NotNull
        public final e0 d() {
            return o.this.i;
        }

        public final void f(long j) {
            byte[] bArr = wy1.d.a;
            o.this.n.s(j);
        }

        @Override // gz1.d0
        public final long v(@NotNull gz1.g sink, long j) throws Throwable {
            Throwable streamResetException;
            boolean z;
            long jV;
            kotlin.jvm.internal.i.f(sink, "sink");
            long j2 = 0;
            if (j < 0) {
                throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
            }
            while (true) {
                synchronized (o.this) {
                    o.this.i.h();
                    try {
                        if (o.this.f() != null) {
                            streamResetException = o.this.l;
                            if (streamResetException == null) {
                                ErrorCode errorCodeF = o.this.f();
                                kotlin.jvm.internal.i.c(errorCodeF);
                                streamResetException = new StreamResetException(errorCodeF);
                            }
                        } else {
                            streamResetException = null;
                        }
                        if (this.c) {
                            throw new IOException("stream closed");
                        }
                        gz1.g gVar = this.b;
                        long j3 = gVar.b;
                        z = false;
                        if (j3 > j2) {
                            jV = gVar.v(sink, Math.min(j, j3));
                            o oVar = o.this;
                            long j4 = oVar.a + jV;
                            oVar.a = j4;
                            long j5 = j4 - oVar.b;
                            if (streamResetException == null && j5 >= oVar.n.p.a() / 2) {
                                o oVar2 = o.this;
                                oVar2.n.A(oVar2.m, j5);
                                o oVar3 = o.this;
                                oVar3.b = oVar3.a;
                            }
                        } else {
                            if (!this.e && streamResetException == null) {
                                o.this.l();
                                z = true;
                            }
                            jV = -1;
                        }
                        o.this.i.k();
                        kotlin.l lVar = kotlin.l.a;
                    } catch (Throwable th) {
                        o.this.i.k();
                        throw th;
                    }
                }
                if (!z) {
                    if (jV != -1) {
                        f(jV);
                        return jV;
                    }
                    if (streamResetException == null) {
                        return -1L;
                    }
                    throw streamResetException;
                }
                j2 = 0;
            }
        }
    }

    public final class c extends gz1.c {
        public c() {
        }

        @Override // gz1.c
        public final void j() {
            o.this.e(ErrorCode.CANCEL);
            d dVar = o.this.n;
            synchronized (dVar) {
                long j = dVar.n;
                long j2 = dVar.m;
                if (j < j2) {
                    return;
                }
                dVar.m = j2 + 1;
                dVar.o = System.nanoTime() + ((long) 1000000000);
                kotlin.l lVar = kotlin.l.a;
                dVar.h.c(new l(a0.b(new StringBuilder(), dVar.c, " ping"), dVar), 0L);
            }
        }

        public final void k() throws IOException {
            if (i()) {
                throw new SocketTimeoutException("timeout");
            }
        }
    }

    public o(int i, @NotNull d connection, boolean z, boolean z2, @Nullable okhttp3.s sVar) {
        kotlin.jvm.internal.i.f(connection, "connection");
        this.m = i;
        this.n = connection;
        this.d = connection.q.a();
        ArrayDeque<okhttp3.s> arrayDeque = new ArrayDeque<>();
        this.e = arrayDeque;
        this.g = new b(connection.p.a(), z2);
        this.h = new a(z);
        this.i = new c();
        this.j = new c();
        if (sVar == null) {
            if (!h()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (h()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(sVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    public final void a() throws IOException {
        boolean z;
        boolean zI;
        byte[] bArr = wy1.d.a;
        synchronized (this) {
            try {
                b bVar = this.g;
                if (bVar.e || !bVar.c) {
                    z = false;
                } else {
                    a aVar = this.h;
                    if (aVar.c || aVar.b) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zI = i();
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(ErrorCode.CANCEL, null);
        } else {
            if (zI) {
                return;
            }
            this.n.n(this.m);
        }
    }

    public final void b() throws IOException {
        a aVar = this.h;
        if (aVar.b) {
            throw new IOException("stream closed");
        }
        if (aVar.c) {
            throw new IOException("stream finished");
        }
        if (this.k != null) {
            IOException iOException = this.l;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.k;
            kotlin.jvm.internal.i.c(errorCode);
            throw new StreamResetException(errorCode);
        }
    }

    public final void c(@NotNull ErrorCode rstStatusCode, @Nullable IOException iOException) throws IOException {
        kotlin.jvm.internal.i.f(rstStatusCode, "rstStatusCode");
        if (d(rstStatusCode, iOException)) {
            d dVar = this.n;
            dVar.getClass();
            dVar.w.s(this.m, rstStatusCode);
        }
    }

    public final boolean d(ErrorCode errorCode, IOException iOException) {
        byte[] bArr = wy1.d.a;
        synchronized (this) {
            if (this.k != null) {
                return false;
            }
            if (this.g.e && this.h.c) {
                return false;
            }
            this.k = errorCode;
            this.l = iOException;
            notifyAll();
            kotlin.l lVar = kotlin.l.a;
            this.n.n(this.m);
            return true;
        }
    }

    public final void e(@NotNull ErrorCode errorCode) {
        kotlin.jvm.internal.i.f(errorCode, "errorCode");
        if (d(errorCode, null)) {
            this.n.z(this.m, errorCode);
        }
    }

    @Nullable
    public final synchronized ErrorCode f() {
        return this.k;
    }

    @NotNull
    public final a g() {
        synchronized (this) {
            try {
                if (!this.f && !h()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.h;
    }

    public final boolean h() {
        boolean z = (this.m & 1) == 1;
        this.n.getClass();
        return true == z;
    }

    public final synchronized boolean i() {
        if (this.k != null) {
            return false;
        }
        b bVar = this.g;
        if (bVar.e || bVar.c) {
            a aVar = this.h;
            if ((aVar.c || aVar.b) && this.f) {
                return false;
            }
        }
        return true;
    }

    public final void j(@NotNull okhttp3.s headers, boolean z) {
        boolean zI;
        kotlin.jvm.internal.i.f(headers, "headers");
        byte[] bArr = wy1.d.a;
        synchronized (this) {
            try {
                if (this.f && z) {
                    this.g.getClass();
                } else {
                    this.f = true;
                    this.e.add(headers);
                }
                if (z) {
                    this.g.e = true;
                }
                zI = i();
                notifyAll();
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zI) {
            return;
        }
        this.n.n(this.m);
    }

    public final synchronized void k(@NotNull ErrorCode errorCode) {
        kotlin.jvm.internal.i.f(errorCode, "errorCode");
        if (this.k == null) {
            this.k = errorCode;
            notifyAll();
        }
    }

    public final void l() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
