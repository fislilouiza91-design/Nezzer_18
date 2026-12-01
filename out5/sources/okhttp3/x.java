package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements Cloneable, f.a {

    @NotNull
    public static final List<Protocol> C = wy1.d.k(Protocol.HTTP_2, Protocol.HTTP_1_1);

    @NotNull
    public static final List<k> D = wy1.d.k(k.e, k.f);
    public final long A;

    @NotNull
    public final okhttp3.internal.connection.j B;

    @NotNull
    public final n a;

    @NotNull
    public final j b;

    @NotNull
    public final List<u> c;

    @NotNull
    public final List<u> d;

    @NotNull
    public final wy1.b e;
    public final boolean f;

    @NotNull
    public final c g;
    public final boolean h;
    public final boolean i;

    @NotNull
    public final m j;

    @Nullable
    public final d k;

    @NotNull
    public final p l;

    @Nullable
    public final Proxy m;

    @NotNull
    public final ProxySelector n;

    @NotNull
    public final b o;

    @NotNull
    public final SocketFactory p;
    public final SSLSocketFactory q;

    @Nullable
    public final X509TrustManager r;

    @NotNull
    public final List<k> s;

    @NotNull
    public final List<Protocol> t;

    @NotNull
    public final HostnameVerifier u;

    @NotNull
    public final CertificatePinner v;

    @Nullable
    public final ez1.c w;
    public final int x;
    public final int y;
    public final int z;

    public static final class a {
        public long A;

        @Nullable
        public okhttp3.internal.connection.j B;

        @NotNull
        public n a = new n();

        @NotNull
        public j b = new j(5, 5, TimeUnit.MINUTES);

        @NotNull
        public final ArrayList c = new ArrayList();

        @NotNull
        public final ArrayList d = new ArrayList();

        @NotNull
        public wy1.b e;
        public boolean f;

        @NotNull
        public c g;
        public boolean h;
        public boolean i;

        @NotNull
        public m j;

        @Nullable
        public d k;

        @NotNull
        public p l;

        @Nullable
        public Proxy m;

        @Nullable
        public ProxySelector n;

        @NotNull
        public b o;

        @NotNull
        public SocketFactory p;

        @Nullable
        public SSLSocketFactory q;

        @Nullable
        public X509TrustManager r;

        @NotNull
        public List<k> s;

        @NotNull
        public List<? extends Protocol> t;

        @NotNull
        public HostnameVerifier u;

        @NotNull
        public CertificatePinner v;

        @Nullable
        public ez1.c w;
        public int x;
        public int y;
        public int z;

        public a() {
            q.a asFactory = q.a;
            kotlin.jvm.internal.i.f(asFactory, "$this$asFactory");
            this.e = new wy1.b(asFactory);
            this.f = true;
            b bVar = c.a;
            this.g = bVar;
            this.h = true;
            this.i = true;
            this.j = m.a;
            this.l = p.a;
            this.o = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            kotlin.jvm.internal.i.e(socketFactory, "SocketFactory.getDefault()");
            this.p = socketFactory;
            this.s = x.D;
            this.t = x.C;
            this.u = ez1.d.a;
            this.v = CertificatePinner.c;
            this.x = 10000;
            this.y = 10000;
            this.z = 10000;
            this.A = 1024L;
        }

        @NotNull
        public final void a(@NotNull u interceptor) {
            kotlin.jvm.internal.i.f(interceptor, "interceptor");
            this.c.add(interceptor);
        }

        @NotNull
        public final void b(long j, @NotNull TimeUnit unit) {
            kotlin.jvm.internal.i.f(unit, "unit");
            this.x = wy1.d.b(j, unit);
        }

        @NotNull
        public final void c(@NotNull p pVar) {
            if (!pVar.equals(this.l)) {
                this.B = null;
            }
            this.l = pVar;
        }

        @NotNull
        public final void d(@NotNull HostnameVerifier hostnameVerifier) {
            if (!hostnameVerifier.equals(this.u)) {
                this.B = null;
            }
            this.u = hostnameVerifier;
        }

        @NotNull
        public final void e(@NotNull List protocols) {
            kotlin.jvm.internal.i.f(protocols, "protocols");
            ArrayList arrayListJ0 = kotlin.collections.y.j0(protocols);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!arrayListJ0.contains(protocol) && !arrayListJ0.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + arrayListJ0).toString());
            }
            if (arrayListJ0.contains(protocol) && arrayListJ0.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayListJ0).toString());
            }
            if (arrayListJ0.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + arrayListJ0).toString());
            }
            if (arrayListJ0.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayListJ0.remove(Protocol.SPDY_3);
            if (!arrayListJ0.equals(this.t)) {
                this.B = null;
            }
            List<? extends Protocol> listUnmodifiableList = Collections.unmodifiableList(arrayListJ0);
            kotlin.jvm.internal.i.e(listUnmodifiableList, "Collections.unmodifiableList(protocolsCopy)");
            this.t = listUnmodifiableList;
        }

        @NotNull
        public final void f(long j, @NotNull TimeUnit unit) {
            kotlin.jvm.internal.i.f(unit, "unit");
            this.y = wy1.d.b(j, unit);
        }

        @NotNull
        public final void g(@NotNull SSLSocketFactory sslSocketFactory, @NotNull X509TrustManager x509TrustManager) {
            kotlin.jvm.internal.i.f(sslSocketFactory, "sslSocketFactory");
            if (!sslSocketFactory.equals(this.q) || !x509TrustManager.equals(this.r)) {
                this.B = null;
            }
            this.q = sslSocketFactory;
            okhttp3.internal.platform.i.c.getClass();
            this.w = okhttp3.internal.platform.i.a.b(x509TrustManager);
            this.r = x509TrustManager;
        }

        @NotNull
        public final void h(long j, @NotNull TimeUnit unit) {
            kotlin.jvm.internal.i.f(unit, "unit");
            this.z = wy1.d.b(j, unit);
        }
    }

    public x(@NotNull a aVar) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = wy1.d.w(aVar.c);
        this.d = wy1.d.w(aVar.d);
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
        Proxy proxy = aVar.m;
        this.m = proxy;
        if (proxy != null) {
            proxySelector = dz1.a.a;
        } else {
            proxySelector = aVar.n;
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = dz1.a.a;
            }
        }
        this.n = proxySelector;
        this.o = aVar.o;
        this.p = aVar.p;
        List<k> list = aVar.s;
        this.s = list;
        this.t = aVar.t;
        this.u = aVar.u;
        this.x = aVar.x;
        this.y = aVar.y;
        this.z = aVar.z;
        this.A = aVar.A;
        okhttp3.internal.connection.j jVar = aVar.B;
        this.B = jVar == null ? new okhttp3.internal.connection.j() : jVar;
        List<k> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.q = null;
                    this.w = null;
                    this.r = null;
                    this.v = CertificatePinner.c;
                    break;
                }
                if (((k) it.next()).a) {
                    SSLSocketFactory sSLSocketFactory = aVar.q;
                    if (sSLSocketFactory == null) {
                        okhttp3.internal.platform.i.a aVar2 = okhttp3.internal.platform.i.c;
                        aVar2.getClass();
                        X509TrustManager x509TrustManagerN = okhttp3.internal.platform.i.a.n();
                        this.r = x509TrustManagerN;
                        this.q = okhttp3.internal.platform.i.a.m(x509TrustManagerN);
                        aVar2.getClass();
                        ez1.c cVarB = okhttp3.internal.platform.i.a.b(x509TrustManagerN);
                        this.w = cVarB;
                        CertificatePinner certificatePinner = aVar.v;
                        certificatePinner.getClass();
                        this.v = kotlin.jvm.internal.i.a(certificatePinner.b, cVarB) ? certificatePinner : new CertificatePinner(certificatePinner.a, cVarB);
                        break;
                    }
                    this.q = sSLSocketFactory;
                    ez1.c cVar = aVar.w;
                    kotlin.jvm.internal.i.c(cVar);
                    this.w = cVar;
                    X509TrustManager x509TrustManager = aVar.r;
                    kotlin.jvm.internal.i.c(x509TrustManager);
                    this.r = x509TrustManager;
                    CertificatePinner certificatePinner2 = aVar.v;
                    certificatePinner2.getClass();
                    this.v = kotlin.jvm.internal.i.a(certificatePinner2.b, cVar) ? certificatePinner2 : new CertificatePinner(certificatePinner2.a, cVar);
                    break;
                }
            }
        } else {
            this.q = null;
            this.w = null;
            this.r = null;
            this.v = CertificatePinner.c;
            break;
        }
        List<u> list3 = this.c;
        if (list3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (list3.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + list3).toString());
        }
        List<u> list4 = this.d;
        if (list4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (list4.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + list4).toString());
        }
        List<k> list5 = this.s;
        boolean z = list5 instanceof Collection;
        X509TrustManager x509TrustManager2 = this.r;
        ez1.c cVar2 = this.w;
        SSLSocketFactory sSLSocketFactory2 = this.q;
        if (!z || !list5.isEmpty()) {
            Iterator<T> it2 = list5.iterator();
            while (it2.hasNext()) {
                if (((k) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (cVar2 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (x509TrustManager2 == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (!(sSLSocketFactory2 == null)) {
            throw new IllegalStateException("Check failed.");
        }
        if (cVar2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (x509TrustManager2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!kotlin.jvm.internal.i.a(this.v, CertificatePinner.c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @Override // okhttp3.f.a
    @NotNull
    public final okhttp3.internal.connection.e a(@NotNull y request) {
        kotlin.jvm.internal.i.f(request, "request");
        return new okhttp3.internal.connection.e(this, request);
    }

    @NotNull
    public final a b() {
        a aVar = new a();
        aVar.a = this.a;
        aVar.b = this.b;
        kotlin.collections.v.q(aVar.c, this.c);
        kotlin.collections.v.q(aVar.d, this.d);
        aVar.e = this.e;
        aVar.f = this.f;
        aVar.g = this.g;
        aVar.h = this.h;
        aVar.i = this.i;
        aVar.j = this.j;
        aVar.k = this.k;
        aVar.l = this.l;
        aVar.m = this.m;
        aVar.n = this.n;
        aVar.o = this.o;
        aVar.p = this.p;
        aVar.q = this.q;
        aVar.r = this.r;
        aVar.s = this.s;
        aVar.t = this.t;
        aVar.u = this.u;
        aVar.v = this.v;
        aVar.w = this.w;
        aVar.x = this.x;
        aVar.y = this.y;
        aVar.z = this.z;
        aVar.A = this.A;
        aVar.B = this.B;
        return aVar;
    }

    @NotNull
    public final Object clone() {
        return super.clone();
    }

    public x() {
        this(new a());
    }
}
