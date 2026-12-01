package zy1;

import gz1.b0;
import gz1.d0;
import gz1.e0;
import gz1.g;
import gz1.n;
import gz1.y;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.i;
import okhttp3.Protocol;
import okhttp3.internal.connection.h;
import okhttp3.s;
import okhttp3.t;
import okhttp3.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yy1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements yy1.d {
    public int a;
    public final zy1.a b;
    public s c;
    public final x d;

    @NotNull
    public final h e;
    public final y f;
    public final gz1.x g;

    public abstract class a implements d0 {

        @NotNull
        public final n a;
        public boolean b;

        public a() {
            this.a = new n(b.this.f.c.d());
        }

        @Override // gz1.d0
        @NotNull
        public final e0 d() {
            return this.a;
        }

        public final void f() {
            b bVar = b.this;
            int i = bVar.a;
            if (i == 6) {
                return;
            }
            if (i == 5) {
                b.i(bVar, this.a);
                bVar.a = 6;
            } else {
                throw new IllegalStateException("state: " + bVar.a);
            }
        }

        @Override // gz1.d0
        public long v(@NotNull g sink, long j) throws IOException {
            b bVar = b.this;
            i.f(sink, "sink");
            try {
                return bVar.f.v(sink, j);
            } catch (IOException e) {
                bVar.e.m();
                f();
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: zy1.b$b, reason: collision with other inner class name */
    public final class C0166b implements b0 {
        public final n a;
        public boolean b;

        public C0166b() {
            this.a = new n(b.this.g.c.d());
        }

        @Override // gz1.b0
        public final void a0(@NotNull g source, long j) throws IOException {
            i.f(source, "source");
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            b bVar = b.this;
            gz1.x xVar = bVar.g;
            if (xVar.b) {
                throw new IllegalStateException("closed");
            }
            xVar.a.s0(j);
            xVar.f();
            gz1.x xVar2 = bVar.g;
            xVar2.u("\r\n");
            xVar2.a0(source, j);
            xVar2.u("\r\n");
        }

        @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            b.this.g.u("0\r\n\r\n");
            b.i(b.this, this.a);
            b.this.a = 3;
        }

        @Override // gz1.b0
        @NotNull
        public final e0 d() {
            return this.a;
        }

        @Override // gz1.b0, java.io.Flushable
        public final synchronized void flush() {
            if (this.b) {
                return;
            }
            b.this.g.flush();
        }
    }

    public final class c extends a {
        public long d;
        public boolean e;
        public final t f;
        public final /* synthetic */ b g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull b bVar, t url) {
            super();
            i.f(url, "url");
            this.g = bVar;
            this.f = url;
            this.d = -1L;
            this.e = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            if (this.e) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!wy1.d.g(this)) {
                    this.g.e.m();
                    f();
                }
            }
            this.b = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
        
            if (r10.e == false) goto L34;
         */
        @Override // zy1.b.a, gz1.d0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final long v(@org.jetbrains.annotations.NotNull gz1.g r11, long r12) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 279
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: zy1.b.c.v(gz1.g, long):long");
        }
    }

    public final class d extends a {
        public long d;

        public d(long j) {
            super();
            this.d = j;
            if (j == 0) {
                f();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            if (this.d != 0) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!wy1.d.g(this)) {
                    b.this.e.m();
                    f();
                }
            }
            this.b = true;
        }

        @Override // zy1.b.a, gz1.d0
        public final long v(@NotNull g sink, long j) throws IOException {
            i.f(sink, "sink");
            if (j < 0) {
                throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.d;
            if (j2 == 0) {
                return -1L;
            }
            long jV = super.v(sink, Math.min(j2, j));
            if (jV == -1) {
                b.this.e.m();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                f();
                throw protocolException;
            }
            long j3 = this.d - jV;
            this.d = j3;
            if (j3 == 0) {
                f();
            }
            return jV;
        }
    }

    public final class e implements b0 {
        public final n a;
        public boolean b;

        public e() {
            this.a = new n(b.this.g.c.d());
        }

        @Override // gz1.b0
        public final void a0(@NotNull g source, long j) throws IOException {
            i.f(source, "source");
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            long j2 = source.b;
            byte[] bArr = wy1.d.a;
            if (j < 0 || 0 > j2 || j2 < j) {
                throw new ArrayIndexOutOfBoundsException();
            }
            b.this.g.a0(source, j);
        }

        @Override // gz1.b0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            this.b = true;
            b bVar = b.this;
            b.i(bVar, this.a);
            bVar.a = 3;
        }

        @Override // gz1.b0
        @NotNull
        public final e0 d() {
            return this.a;
        }

        @Override // gz1.b0, java.io.Flushable
        public final void flush() throws IOException {
            if (this.b) {
                return;
            }
            b.this.g.flush();
        }
    }

    public final class f extends a {
        public boolean d;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.b) {
                return;
            }
            if (!this.d) {
                f();
            }
            this.b = true;
        }

        @Override // zy1.b.a, gz1.d0
        public final long v(@NotNull g sink, long j) throws IOException {
            i.f(sink, "sink");
            if (j < 0) {
                throw new IllegalArgumentException(androidx.credentials.e.b(j, "byteCount < 0: ").toString());
            }
            if (this.b) {
                throw new IllegalStateException("closed");
            }
            if (this.d) {
                return -1L;
            }
            long jV = super.v(sink, j);
            if (jV != -1) {
                return jV;
            }
            this.d = true;
            f();
            return -1L;
        }
    }

    public b(@Nullable x xVar, @NotNull h connection, @NotNull y source, @NotNull gz1.x sink) {
        i.f(connection, "connection");
        i.f(source, "source");
        i.f(sink, "sink");
        this.d = xVar;
        this.e = connection;
        this.f = source;
        this.g = sink;
        this.b = new zy1.a(source);
    }

    public static final void i(b bVar, n nVar) {
        bVar.getClass();
        e0 e0Var = nVar.e;
        e0.a delegate = e0.d;
        i.f(delegate, "delegate");
        nVar.e = delegate;
        e0Var.a();
        e0Var.b();
    }

    @Override // yy1.d
    public final void a() {
        this.g.flush();
    }

    @Override // yy1.d
    @NotNull
    public final d0 b(@NotNull okhttp3.d0 d0Var) {
        if (!yy1.e.a(d0Var)) {
            return j(0L);
        }
        String strA = d0Var.g.a("Transfer-Encoding");
        if (strA == null) {
            strA = null;
        }
        if ("chunked".equalsIgnoreCase(strA)) {
            t tVar = d0Var.b.b;
            if (this.a == 4) {
                this.a = 5;
                return new c(this, tVar);
            }
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        long j = wy1.d.j(d0Var);
        if (j != -1) {
            return j(j);
        }
        if (this.a == 4) {
            this.a = 5;
            this.e.m();
            return new f();
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    @Override // yy1.d
    @NotNull
    public final h c() {
        return this.e;
    }

    @Override // yy1.d
    public final void cancel() {
        Socket socket = this.e.b;
        if (socket != null) {
            wy1.d.d(socket);
        }
    }

    @Override // yy1.d
    public final long d(@NotNull okhttp3.d0 d0Var) {
        if (!yy1.e.a(d0Var)) {
            return 0L;
        }
        String strA = d0Var.g.a("Transfer-Encoding");
        if (strA == null) {
            strA = null;
        }
        if ("chunked".equalsIgnoreCase(strA)) {
            return -1L;
        }
        return wy1.d.j(d0Var);
    }

    @Override // yy1.d
    @NotNull
    public final b0 e(@NotNull okhttp3.y request, long j) {
        i.f(request, "request");
        if ("chunked".equalsIgnoreCase(request.d.a("Transfer-Encoding"))) {
            if (this.a == 1) {
                this.a = 2;
                return new C0166b();
            }
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.a == 1) {
            this.a = 2;
            return new e();
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    @Override // yy1.d
    public final void f(@NotNull okhttp3.y request) {
        i.f(request, "request");
        Proxy.Type type = this.e.r.b.type();
        i.e(type, "connection.route().proxy.type()");
        StringBuilder sb = new StringBuilder();
        sb.append(request.c);
        sb.append(' ');
        t tVar = request.b;
        if (tVar.a || type != Proxy.Type.HTTP) {
            String strB = tVar.b();
            String strD = tVar.d();
            if (strD != null) {
                strB = ah1.e.a('?', strB, strD);
            }
            sb.append(strB);
        } else {
            sb.append(tVar);
        }
        k(request.d, gk.b.a(sb, " HTTP/1.1", "StringBuilder().apply(builderAction).toString()"));
    }

    @Override // yy1.d
    @Nullable
    public final okhttp3.d0.a g(boolean z) {
        zy1.a aVar = this.b;
        int i = this.a;
        if (i != 1 && i != 3) {
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        try {
            String strB = aVar.b.B(aVar.a);
            aVar.a -= (long) strB.length();
            j jVarA = j.a.a(strB);
            int i2 = jVarA.b;
            okhttp3.d0.a aVar2 = new okhttp3.d0.a();
            Protocol protocol = jVarA.a;
            i.f(protocol, "protocol");
            aVar2.b = protocol;
            aVar2.c = i2;
            aVar2.d = jVarA.c;
            s.a aVar3 = new s.a();
            while (true) {
                String strB2 = aVar.b.B(aVar.a);
                aVar.a -= (long) strB2.length();
                if (strB2.length() == 0) {
                    break;
                }
                aVar3.b(strB2);
            }
            aVar2.c(aVar3.d());
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.a = 3;
                return aVar2;
            }
            this.a = 4;
            return aVar2;
        } catch (EOFException e2) {
            throw new IOException("unexpected end of stream on ".concat(this.e.r.a.a.h()), e2);
        }
    }

    @Override // yy1.d
    public final void h() throws IOException {
        this.g.flush();
    }

    public final d j(long j) {
        if (this.a == 4) {
            this.a = 5;
            return new d(j);
        }
        throw new IllegalStateException(("state: " + this.a).toString());
    }

    public final void k(@NotNull s sVar, @NotNull String requestLine) {
        i.f(requestLine, "requestLine");
        if (this.a != 0) {
            throw new IllegalStateException(("state: " + this.a).toString());
        }
        gz1.x xVar = this.g;
        xVar.u(requestLine);
        xVar.u("\r\n");
        int size = sVar.size();
        for (int i = 0; i < size; i++) {
            xVar.u(sVar.c(i));
            xVar.u(": ");
            xVar.u(sVar.j(i));
            xVar.u("\r\n");
        }
        xVar.u("\r\n");
        this.a = 1;
    }
}
