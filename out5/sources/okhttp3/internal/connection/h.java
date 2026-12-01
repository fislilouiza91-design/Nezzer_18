package okhttp3.internal.connection;

import az1.m;
import az1.o;
import az1.s;
import gz1.e0;
import gz1.x;
import gz1.y;
import io.reactivex.annotations.SchedulerSupport;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.text.p;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.d0;
import okhttp3.g0;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.q;
import okhttp3.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h extends az1.d.b implements okhttp3.i {
    public Socket b;
    public Socket c;
    public Handshake d;
    public Protocol e;
    public az1.d f;
    public y g;
    public x h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    @NotNull
    public final ArrayList o;
    public long p;

    @NotNull
    public final i q;
    public final g0 r;

    public h(@NotNull i connectionPool, @NotNull g0 route) {
        kotlin.jvm.internal.i.f(connectionPool, "connectionPool");
        kotlin.jvm.internal.i.f(route, "route");
        this.q = connectionPool;
        this.r = route;
        this.n = 1;
        this.o = new ArrayList();
        this.p = Long.MAX_VALUE;
    }

    public static void e(@NotNull okhttp3.x client, @NotNull g0 failedRoute, @NotNull IOException failure) {
        kotlin.jvm.internal.i.f(client, "client");
        kotlin.jvm.internal.i.f(failedRoute, "failedRoute");
        kotlin.jvm.internal.i.f(failure, "failure");
        if (failedRoute.b.type() != Proxy.Type.DIRECT) {
            okhttp3.a aVar = failedRoute.a;
            aVar.k.connectFailed(aVar.a.i(), failedRoute.b.address(), failure);
        }
        j jVar = client.B;
        synchronized (jVar) {
            jVar.a.add(failedRoute);
        }
    }

    @Override // okhttp3.i
    @NotNull
    public final Socket a() {
        Socket socket = this.c;
        kotlin.jvm.internal.i.c(socket);
        return socket;
    }

    @Override // az1.d.b
    public final synchronized void b(@NotNull az1.d connection, @NotNull s settings) {
        kotlin.jvm.internal.i.f(connection, "connection");
        kotlin.jvm.internal.i.f(settings, "settings");
        this.n = (settings.a & 16) != 0 ? settings.b[4] : Integer.MAX_VALUE;
    }

    @Override // az1.d.b
    public final void c(@NotNull o oVar) throws IOException {
        oVar.c(ErrorCode.REFUSED_STREAM, null);
    }

    public final void d(int i, int i2, int i3, boolean z, @NotNull okhttp3.f call, @NotNull q eventListener) throws Throwable {
        kotlin.jvm.internal.i.f(call, "call");
        kotlin.jvm.internal.i.f(eventListener, "eventListener");
        if (this.e != null) {
            throw new IllegalStateException("already connected");
        }
        List<okhttp3.k> list = this.r.a.c;
        b bVar = new b(list);
        okhttp3.a aVar = this.r.a;
        if (aVar.f == null) {
            if (!list.contains(okhttp3.k.f)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.r.a.a.e;
            okhttp3.internal.platform.i.c.getClass();
            if (!okhttp3.internal.platform.i.a.h(str)) {
                throw new RouteException(new UnknownServiceException(android.taobao.windvane.extra.uc.i.b("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (aVar.b.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                g0 g0Var = this.r;
                if (g0Var.a.f != null && g0Var.b.type() == Proxy.Type.HTTP) {
                    g(i, i2, i3, call, eventListener);
                    if (this.b != null) {
                        break;
                    } else {
                        break;
                    }
                }
                f(i, i2, call, eventListener);
                h(bVar, call, eventListener);
                g0 g0Var2 = this.r;
                eventListener.d(call, g0Var2.c, g0Var2.b, this.e);
                break;
            } catch (IOException e) {
                Socket socket = this.c;
                if (socket != null) {
                    wy1.d.d(socket);
                }
                Socket socket2 = this.b;
                if (socket2 != null) {
                    wy1.d.d(socket2);
                }
                this.c = null;
                this.b = null;
                this.g = null;
                this.h = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.n = 1;
                g0 g0Var3 = this.r;
                eventListener.e(call, g0Var3.c, g0Var3.b, e);
                if (routeException == null) {
                    routeException = new RouteException(e);
                } else {
                    routeException.addConnectException(e);
                }
                if (!z) {
                    throw routeException;
                }
                bVar.c = true;
                if (!bVar.b) {
                    throw routeException;
                }
                if (e instanceof ProtocolException) {
                    throw routeException;
                }
                if (e instanceof InterruptedIOException) {
                    throw routeException;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw routeException;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw routeException;
                }
                if (!(e instanceof SSLException)) {
                    throw routeException;
                }
            }
        }
        g0 g0Var4 = this.r;
        if (g0Var4.a.f != null && g0Var4.b.type() == Proxy.Type.HTTP && this.b == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.p = System.nanoTime();
    }

    public final void f(int i, int i2, okhttp3.f fVar, q qVar) throws IOException {
        Socket socket;
        int i3;
        g0 g0Var = this.r;
        Proxy proxy = g0Var.b;
        okhttp3.a aVar = g0Var.a;
        Proxy.Type type = proxy.type();
        if (type != null && ((i3 = g.a[type.ordinal()]) == 1 || i3 == 2)) {
            socket = aVar.e.createSocket();
            kotlin.jvm.internal.i.c(socket);
        } else {
            socket = new Socket(proxy);
        }
        this.b = socket;
        qVar.f(fVar, this.r.c, proxy);
        socket.setSoTimeout(i2);
        try {
            okhttp3.internal.platform.i.c.getClass();
            okhttp3.internal.platform.i.a.e(socket, this.r.c, i);
            try {
                this.g = gz1.s.b(gz1.s.e(socket));
                this.h = gz1.s.a(gz1.s.d(socket));
            } catch (NullPointerException e) {
                if (kotlin.jvm.internal.i.a(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.r.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void g(int i, int i2, int i3, okhttp3.f fVar, q qVar) throws IOException {
        okhttp3.y.a aVar = new okhttp3.y.a();
        g0 g0Var = this.r;
        t url = g0Var.a.a;
        kotlin.jvm.internal.i.f(url, "url");
        aVar.a = url;
        aVar.e("CONNECT", null);
        okhttp3.a aVar2 = g0Var.a;
        aVar.c("Host", wy1.d.v(aVar2.a, true));
        aVar.c("Proxy-Connection", "Keep-Alive");
        aVar.c("User-Agent", "okhttp/4.9.0");
        okhttp3.y yVarB = aVar.b();
        d0.a aVar3 = new d0.a();
        aVar3.a = yVarB;
        Protocol protocol = Protocol.HTTP_1_1;
        kotlin.jvm.internal.i.f(protocol, "protocol");
        aVar3.b = protocol;
        aVar3.c = 407;
        aVar3.d = "Preemptive Authenticate";
        aVar3.g = wy1.d.c;
        aVar3.k = -1L;
        aVar3.l = -1L;
        aVar3.f.g("Proxy-Authenticate", "OkHttp-Preemptive");
        aVar3.a();
        aVar2.i.getClass();
        f(i, i2, fVar, qVar);
        String str = "CONNECT " + wy1.d.v(yVarB.b, true) + " HTTP/1.1";
        y yVar = this.g;
        kotlin.jvm.internal.i.c(yVar);
        x xVar = this.h;
        kotlin.jvm.internal.i.c(xVar);
        zy1.b bVar = new zy1.b(null, this, yVar, xVar);
        e0 e0VarD = yVar.c.d();
        long j = i2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        e0VarD.g(j);
        xVar.c.d().g(i3);
        bVar.k(yVarB.d, str);
        bVar.a();
        d0.a aVarG = bVar.g(false);
        kotlin.jvm.internal.i.c(aVarG);
        aVarG.a = yVarB;
        d0 d0VarA = aVarG.a();
        long j2 = wy1.d.j(d0VarA);
        if (j2 != -1) {
            zy1.b.d dVarJ = bVar.j(j2);
            wy1.d.t(dVarJ, Integer.MAX_VALUE);
            dVarJ.close();
        }
        int i4 = d0VarA.e;
        if (i4 != 200) {
            if (i4 != 407) {
                throw new IOException(androidx.appcompat.view.menu.c.a(i4, "Unexpected response code for CONNECT: "));
            }
            aVar2.i.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!yVar.a.z() || !xVar.a.z()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void h(b bVar, okhttp3.f fVar, q qVar) throws Throwable {
        Protocol protocolA;
        okhttp3.a aVar = this.r.a;
        if (aVar.f == null) {
            List<Protocol> list = aVar.b;
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(protocol)) {
                this.c = this.b;
                this.e = Protocol.HTTP_1_1;
                return;
            } else {
                this.c = this.b;
                this.e = protocol;
                n();
                return;
            }
        }
        qVar.t(fVar);
        final okhttp3.a aVar2 = this.r.a;
        SSLSocketFactory sSLSocketFactory = aVar2.f;
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            kotlin.jvm.internal.i.c(sSLSocketFactory);
            Socket socket = this.b;
            t tVar = aVar2.a;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, tVar.e, tVar.f, true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                okhttp3.k kVarA = bVar.a(sSLSocket2);
                if (kVarA.b) {
                    okhttp3.internal.platform.i.c.getClass();
                    okhttp3.internal.platform.i.a.d(sSLSocket2, aVar2.a.e, aVar2.b);
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                Handshake.Companion companion = Handshake.e;
                kotlin.jvm.internal.i.e(sslSocketSession, "sslSocketSession");
                companion.getClass();
                final Handshake handshakeA = Handshake.Companion.a(sslSocketSession);
                HostnameVerifier hostnameVerifier = aVar2.g;
                kotlin.jvm.internal.i.c(hostnameVerifier);
                if (hostnameVerifier.verify(aVar2.a.e, sslSocketSession)) {
                    final CertificatePinner certificatePinner = aVar2.h;
                    kotlin.jvm.internal.i.c(certificatePinner);
                    this.d = new Handshake(handshakeA.b, handshakeA.c, handshakeA.d, new kv1.a<List<? extends Certificate>>() { // from class: okhttp3.internal.connection.RealConnection$connectTls$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kv1.a
                        @NotNull
                        public final List<? extends Certificate> invoke() {
                            ez1.c cVar = certificatePinner.b;
                            kotlin.jvm.internal.i.c(cVar);
                            return cVar.a(aVar2.a.e, handshakeA.a());
                        }
                    });
                    certificatePinner.b(aVar2.a.e, new kv1.a<List<? extends X509Certificate>>() { // from class: okhttp3.internal.connection.RealConnection$connectTls$2
                        {
                            super(0);
                        }

                        @Override // kv1.a
                        @NotNull
                        public final List<? extends X509Certificate> invoke() {
                            Handshake handshake = this.this$0.d;
                            kotlin.jvm.internal.i.c(handshake);
                            List<Certificate> listA = handshake.a();
                            ArrayList arrayList = new ArrayList(kotlin.collections.s.m(listA));
                            for (Certificate certificate : listA) {
                                if (certificate == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                                }
                                arrayList.add((X509Certificate) certificate);
                            }
                            return arrayList;
                        }
                    });
                    if (kVarA.b) {
                        okhttp3.internal.platform.i.c.getClass();
                        strF = okhttp3.internal.platform.i.a.f(sSLSocket2);
                    }
                    this.c = sSLSocket2;
                    this.g = gz1.s.b(gz1.s.e(sSLSocket2));
                    this.h = gz1.s.a(gz1.s.d(sSLSocket2));
                    if (strF != null) {
                        Protocol.INSTANCE.getClass();
                        protocolA = Protocol.Companion.a(strF);
                    } else {
                        protocolA = Protocol.HTTP_1_1;
                    }
                    this.e = protocolA;
                    okhttp3.internal.platform.i.c.getClass();
                    okhttp3.internal.platform.i.a.a(sSLSocket2);
                    qVar.s(fVar, this.d);
                    if (this.e == Protocol.HTTP_2) {
                        n();
                        return;
                    }
                    return;
                }
                List<Certificate> listA = handshakeA.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + aVar2.a.e + " not verified (no certificates)");
                }
                Certificate certificate = listA.get(0);
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) certificate;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(aVar2.a.e);
                sb.append(" not verified:\n              |    certificate: ");
                CertificatePinner.d.getClass();
                sb.append(CertificatePinner.a.a(x509Certificate));
                sb.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                kotlin.jvm.internal.i.e(subjectDN, "cert.subjectDN");
                sb.append(subjectDN.getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(kotlin.collections.y.V(ez1.d.a(x509Certificate, 7), ez1.d.a(x509Certificate, 2)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(p.c(sb.toString()));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    okhttp3.internal.platform.i.c.getClass();
                    okhttp3.internal.platform.i.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    wy1.d.d(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized void i() {
        this.l++;
    }

    public final boolean j(@NotNull okhttp3.a aVar, @Nullable List<g0> list) {
        Handshake handshake;
        byte[] bArr = wy1.d.a;
        if (this.o.size() < this.n && !this.i) {
            g0 g0Var = this.r;
            if (g0Var.a.a(aVar)) {
                t tVar = aVar.a;
                String str = tVar.e;
                okhttp3.a aVar2 = g0Var.a;
                if (kotlin.jvm.internal.i.a(str, aVar2.a.e)) {
                    return true;
                }
                if (this.f != null && list != null) {
                    List<g0> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        for (g0 g0Var2 : list2) {
                            Proxy.Type type = g0Var2.b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && g0Var.b.type() == type2) {
                                if (kotlin.jvm.internal.i.a(g0Var.c, g0Var2.c)) {
                                    if (aVar.g != ez1.d.a) {
                                        break;
                                    }
                                    byte[] bArr2 = wy1.d.a;
                                    t tVar2 = aVar2.a;
                                    if (tVar.f != tVar2.f) {
                                        break;
                                    }
                                    String str2 = tVar2.e;
                                    String str3 = tVar.e;
                                    if (!kotlin.jvm.internal.i.a(str3, str2)) {
                                        if (!this.j && (handshake = this.d) != null) {
                                            List<Certificate> listA = handshake.a();
                                            if (listA.isEmpty()) {
                                                break;
                                            }
                                            Certificate certificate = listA.get(0);
                                            if (certificate == null) {
                                                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                                            }
                                            if (!ez1.d.b((X509Certificate) certificate, str3)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    try {
                                        CertificatePinner certificatePinner = aVar.h;
                                        kotlin.jvm.internal.i.c(certificatePinner);
                                        Handshake handshake2 = this.d;
                                        kotlin.jvm.internal.i.c(handshake2);
                                        certificatePinner.a(str3, handshake2.a());
                                        return true;
                                    } catch (SSLPeerUnverifiedException unused) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean k(boolean z) {
        long j;
        byte[] bArr = wy1.d.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.b;
        kotlin.jvm.internal.i.c(socket);
        Socket socket2 = this.c;
        kotlin.jvm.internal.i.c(socket2);
        y yVar = this.g;
        kotlin.jvm.internal.i.c(yVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        az1.d dVar = this.f;
        if (dVar != null) {
            return dVar.k(jNanoTime);
        }
        synchronized (this) {
            j = jNanoTime - this.p;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !yVar.f();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @NotNull
    public final yy1.d l(@NotNull okhttp3.x client, @NotNull yy1.g gVar) throws SocketException {
        kotlin.jvm.internal.i.f(client, "client");
        Socket socket = this.c;
        kotlin.jvm.internal.i.c(socket);
        y yVar = this.g;
        kotlin.jvm.internal.i.c(yVar);
        x xVar = this.h;
        kotlin.jvm.internal.i.c(xVar);
        az1.d dVar = this.f;
        if (dVar != null) {
            return new m(client, this, gVar, dVar);
        }
        int i = gVar.h;
        socket.setSoTimeout(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        yVar.c.d().g(i);
        xVar.c.d().g(gVar.i);
        return new zy1.b(client, this, yVar, xVar);
    }

    public final synchronized void m() {
        this.i = true;
    }

    public final void n() throws IOException {
        Socket socket = this.c;
        kotlin.jvm.internal.i.c(socket);
        y yVar = this.g;
        kotlin.jvm.internal.i.c(yVar);
        x xVar = this.h;
        kotlin.jvm.internal.i.c(xVar);
        socket.setSoTimeout(0);
        xy1.e eVar = xy1.e.h;
        az1.d.a aVar = new az1.d.a(eVar);
        String peerName = this.r.a.a.e;
        kotlin.jvm.internal.i.f(peerName, "peerName");
        aVar.a = socket;
        aVar.b = wy1.d.g + ' ' + peerName;
        aVar.c = yVar;
        aVar.d = xVar;
        aVar.e = this;
        az1.d dVar = new az1.d(aVar);
        this.f = dVar;
        s sVar = az1.d.z;
        this.n = (sVar.a & 16) != 0 ? sVar.b[4] : Integer.MAX_VALUE;
        az1.p pVar = dVar.w;
        synchronized (pVar) {
            try {
                if (pVar.c) {
                    throw new IOException("closed");
                }
                Logger logger = az1.p.f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(wy1.d.h(">> CONNECTION " + az1.c.a.hex(), new Object[0]));
                }
                pVar.e.d0(az1.c.a);
                pVar.e.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
        dVar.w.y(dVar.p);
        int iA = dVar.p.a();
        if (iA != 65535) {
            dVar.w.z(0, iA - 65535);
        }
        eVar.e().c(new xy1.c(dVar.x, dVar.c), 0L);
    }

    @NotNull
    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Connection{");
        g0 g0Var = this.r;
        sb.append(g0Var.a.a.e);
        sb.append(':');
        sb.append(g0Var.a.a.f);
        sb.append(", proxy=");
        sb.append(g0Var.b);
        sb.append(" hostAddress=");
        sb.append(g0Var.c);
        sb.append(" cipherSuite=");
        Handshake handshake = this.d;
        if (handshake == null || (obj = handshake.c) == null) {
            obj = SchedulerSupport.NONE;
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.e);
        sb.append('}');
        return sb.toString();
    }
}
