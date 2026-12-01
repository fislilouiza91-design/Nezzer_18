package az1;

import gz1.b0;
import gz1.d0;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.t;
import okhttp3.x;
import okhttp3.y;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements yy1.d {
    public static final List<String> g = wy1.d.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List<String> h = wy1.d.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public volatile o a;
    public final Protocol b;
    public volatile boolean c;

    @NotNull
    public final okhttp3.internal.connection.h d;
    public final yy1.g e;
    public final d f;

    public m(@NotNull x client, @NotNull okhttp3.internal.connection.h connection, @NotNull yy1.g gVar, @NotNull d http2Connection) {
        kotlin.jvm.internal.i.f(client, "client");
        kotlin.jvm.internal.i.f(connection, "connection");
        kotlin.jvm.internal.i.f(http2Connection, "http2Connection");
        this.d = connection;
        this.e = gVar;
        this.f = http2Connection;
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.b = client.t.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // yy1.d
    public final void a() throws IOException {
        o oVar = this.a;
        kotlin.jvm.internal.i.c(oVar);
        oVar.g().close();
    }

    @Override // yy1.d
    @NotNull
    public final d0 b(@NotNull okhttp3.d0 d0Var) {
        o oVar = this.a;
        kotlin.jvm.internal.i.c(oVar);
        return oVar.g;
    }

    @Override // yy1.d
    @NotNull
    public final okhttp3.internal.connection.h c() {
        return this.d;
    }

    @Override // yy1.d
    public final void cancel() {
        this.c = true;
        o oVar = this.a;
        if (oVar != null) {
            oVar.e(ErrorCode.CANCEL);
        }
    }

    @Override // yy1.d
    public final long d(@NotNull okhttp3.d0 d0Var) {
        if (yy1.e.a(d0Var)) {
            return wy1.d.j(d0Var);
        }
        return 0L;
    }

    @Override // yy1.d
    @NotNull
    public final b0 e(@NotNull y request, long j) {
        kotlin.jvm.internal.i.f(request, "request");
        o oVar = this.a;
        kotlin.jvm.internal.i.c(oVar);
        return oVar.g();
    }

    @Override // yy1.d
    public final void f(@NotNull y request) throws IOException {
        int i;
        o oVar;
        boolean z = true;
        kotlin.jvm.internal.i.f(request, "request");
        if (this.a != null) {
            return;
        }
        boolean z2 = request.e != null;
        okhttp3.s sVar = request.d;
        ArrayList arrayList = new ArrayList(sVar.size() + 4);
        arrayList.add(new a(request.c, a.f));
        ByteString byteString = a.g;
        t url = request.b;
        kotlin.jvm.internal.i.f(url, "url");
        String strB = url.b();
        String strD = url.d();
        if (strD != null) {
            strB = ah1.e.a('?', strB, strD);
        }
        arrayList.add(new a(strB, byteString));
        String strA = request.d.a("Host");
        if (strA != null) {
            arrayList.add(new a(strA, a.i));
        }
        arrayList.add(new a(url.b, a.h));
        int size = sVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strC = sVar.c(i2);
            Locale locale = Locale.US;
            kotlin.jvm.internal.i.e(locale, "Locale.US");
            if (strC == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strC.toLowerCase(locale);
            kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && kotlin.jvm.internal.i.a(sVar.j(i2), "trailers"))) {
                arrayList.add(new a(lowerCase, sVar.j(i2)));
            }
        }
        d dVar = this.f;
        dVar.getClass();
        boolean z3 = !z2;
        synchronized (dVar.w) {
            synchronized (dVar) {
                try {
                    if (dVar.e > 1073741823) {
                        dVar.r(ErrorCode.REFUSED_STREAM);
                    }
                    if (dVar.f) {
                        throw new ConnectionShutdownException();
                    }
                    i = dVar.e;
                    dVar.e = i + 2;
                    oVar = new o(i, dVar, z3, false, null);
                    if (z2 && dVar.t < dVar.u && oVar.c < oVar.d) {
                        z = false;
                    }
                    if (oVar.i()) {
                        dVar.b.put(Integer.valueOf(i), oVar);
                    }
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            dVar.w.n(i, arrayList, z3);
        }
        if (z) {
            dVar.w.flush();
        }
        this.a = oVar;
        if (this.c) {
            o oVar2 = this.a;
            kotlin.jvm.internal.i.c(oVar2);
            oVar2.e(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        o oVar3 = this.a;
        kotlin.jvm.internal.i.c(oVar3);
        o.c cVar = oVar3.i;
        long j = this.e.h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cVar.g(j);
        o oVar4 = this.a;
        kotlin.jvm.internal.i.c(oVar4);
        oVar4.j.g(this.e.i);
    }

    @Override // yy1.d
    @Nullable
    public final okhttp3.d0.a g(boolean z) throws IOException {
        okhttp3.s sVar;
        o oVar = this.a;
        kotlin.jvm.internal.i.c(oVar);
        synchronized (oVar) {
            oVar.i.h();
            while (oVar.e.isEmpty() && oVar.k == null) {
                try {
                    oVar.l();
                } catch (Throwable th) {
                    oVar.i.k();
                    throw th;
                }
            }
            oVar.i.k();
            if (oVar.e.isEmpty()) {
                IOException iOException = oVar.l;
                if (iOException != null) {
                    throw iOException;
                }
                ErrorCode errorCode = oVar.k;
                kotlin.jvm.internal.i.c(errorCode);
                throw new StreamResetException(errorCode);
            }
            okhttp3.s sVarRemoveFirst = oVar.e.removeFirst();
            kotlin.jvm.internal.i.e(sVarRemoveFirst, "headersQueue.removeFirst()");
            sVar = sVarRemoveFirst;
        }
        Protocol protocol = this.b;
        kotlin.jvm.internal.i.f(protocol, "protocol");
        okhttp3.s.a aVar = new okhttp3.s.a();
        int size = sVar.size();
        yy1.j jVarA = null;
        for (int i = 0; i < size; i++) {
            String strC = sVar.c(i);
            String strJ = sVar.j(i);
            if (kotlin.jvm.internal.i.a(strC, ":status")) {
                jVarA = yy1.j.a.a("HTTP/1.1 " + strJ);
            } else if (!h.contains(strC)) {
                aVar.c(strC, strJ);
            }
        }
        if (jVarA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        okhttp3.d0.a aVar2 = new okhttp3.d0.a();
        aVar2.b = protocol;
        aVar2.c = jVarA.b;
        aVar2.d = jVarA.c;
        aVar2.c(aVar.d());
        if (z && aVar2.c == 100) {
            return null;
        }
        return aVar2;
    }

    @Override // yy1.d
    public final void h() throws IOException {
        this.f.flush();
    }
}
