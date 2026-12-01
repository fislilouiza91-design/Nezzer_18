package okhttp3;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f64448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final y f64449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Protocol f64450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f64451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f64452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Handshake f64453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final s f64454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final e0 f64455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final d0 f64456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final d0 f64457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final d0 f64458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f64459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f64460m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final okhttp3.internal.connection.c f64461n;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public y f64462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Protocol f64463b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public String f64465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public Handshake f64466e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public e0 f64468g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public d0 f64469h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public d0 f64470i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public d0 f64471j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f64472k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f64473l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        public okhttp3.internal.connection.c f64474m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f64464c = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public s.a f64467f = new s.a();

        public static void b(String str, d0 d0Var) {
            if (d0Var != null) {
                if (d0Var.f64455h != null) {
                    throw new IllegalArgumentException(str.concat(".body != null").toString());
                }
                if (d0Var.f64456i != null) {
                    throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
                }
                if (d0Var.f64457j != null) {
                    throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
                }
                if (d0Var.f64458k != null) {
                    throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
                }
            }
        }

        @NotNull
        public final d0 a() {
            int i12 = this.f64464c;
            if (i12 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f64464c).toString());
            }
            y yVar = this.f64462a;
            if (yVar == null) {
                throw new IllegalStateException("request == null");
            }
            Protocol protocol = this.f64463b;
            if (protocol == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f64465d;
            if (str != null) {
                return new d0(yVar, protocol, str, i12, this.f64466e, this.f64467f.d(), this.f64468g, this.f64469h, this.f64470i, this.f64471j, this.f64472k, this.f64473l, this.f64474m);
            }
            throw new IllegalStateException("message == null");
        }

        @NotNull
        public final void c(@NotNull s headers) {
            kotlin.jvm.internal.i.f(headers, "headers");
            this.f64467f = headers.e();
        }
    }

    public d0(@NotNull y request, @NotNull Protocol protocol, @NotNull String message, int i12, @Nullable Handshake handshake, @NotNull s sVar, @Nullable e0 e0Var, @Nullable d0 d0Var, @Nullable d0 d0Var2, @Nullable d0 d0Var3, long j12, long j13, @Nullable okhttp3.internal.connection.c cVar) {
        kotlin.jvm.internal.i.f(request, "request");
        kotlin.jvm.internal.i.f(protocol, "protocol");
        kotlin.jvm.internal.i.f(message, "message");
        this.f64449b = request;
        this.f64450c = protocol;
        this.f64451d = message;
        this.f64452e = i12;
        this.f64453f = handshake;
        this.f64454g = sVar;
        this.f64455h = e0Var;
        this.f64456i = d0Var;
        this.f64457j = d0Var2;
        this.f64458k = d0Var3;
        this.f64459l = j12;
        this.f64460m = j13;
        this.f64461n = cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        e0 e0Var = this.f64455h;
        if (e0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        e0Var.close();
    }

    @JvmName(name = "cacheControl")
    @NotNull
    public final e f() {
        e eVar = this.f64448a;
        if (eVar != null) {
            return eVar;
        }
        e.b bVar = e.f64475n;
        s sVar = this.f64454g;
        bVar.getClass();
        e eVarA = e.b.a(sVar);
        this.f64448a = eVarA;
        return eVarA;
    }

    public final boolean h() {
        int i12 = this.f64452e;
        return 200 <= i12 && 299 >= i12;
    }

    @NotNull
    public final a i() {
        a aVar = new a();
        aVar.f64462a = this.f64449b;
        aVar.f64463b = this.f64450c;
        aVar.f64464c = this.f64452e;
        aVar.f64465d = this.f64451d;
        aVar.f64466e = this.f64453f;
        aVar.f64467f = this.f64454g.e();
        aVar.f64468g = this.f64455h;
        aVar.f64469h = this.f64456i;
        aVar.f64470i = this.f64457j;
        aVar.f64471j = this.f64458k;
        aVar.f64472k = this.f64459l;
        aVar.f64473l = this.f64460m;
        aVar.f64474m = this.f64461n;
        return aVar;
    }

    @NotNull
    public final void k(long j12) throws IOException {
        e0 e0Var = this.f64455h;
        kotlin.jvm.internal.i.c(e0Var);
        gz1.y yVarPeek = e0Var.n().peek();
        gz1.g gVar = new gz1.g();
        yVarPeek.request(j12);
        long jMin = Math.min(j12, yVarPeek.f54260a.f54220b);
        while (jMin > 0) {
            long jV = yVarPeek.v(gVar, jMin);
            if (jV == -1) {
                throw new EOFException();
            }
            jMin -= jV;
        }
        e0.b bVar = e0.f64493b;
        v vVarI = e0Var.i();
        long j13 = gVar.f54220b;
        bVar.getClass();
        new f0(gVar, vVarI, j13);
    }

    @NotNull
    public final String toString() {
        return "Response{protocol=" + this.f64450c + ", code=" + this.f64452e + ", message=" + this.f64451d + ", url=" + this.f64449b.f64840b + '}';
    }
}
