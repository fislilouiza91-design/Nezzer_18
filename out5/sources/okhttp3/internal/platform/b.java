package okhttp3.internal.platform;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import com.aliexpress.android.aeflash.health.u;
import com.aliexpress.module.cart.widget.p;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import cz1.j;
import cz1.k;
import cz1.l;
import cz1.m;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.o;
import okhttp3.Protocol;
import okhttp3.internal.SuppressSignatureCheck;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SuppressSignatureCheck
public final class b extends i {
    public static final boolean f;
    public static final a g = new a();
    public final ArrayList d;
    public final cz1.i e;

    public static final class a {
    }

    /* JADX INFO: renamed from: okhttp3.internal.platform.b$b, reason: collision with other inner class name */
    public static final class C0138b implements ez1.e {
        public final X509TrustManager a;
        public final Method b;

        public C0138b(@NotNull X509TrustManager trustManager, @NotNull Method method) {
            kotlin.jvm.internal.i.f(trustManager, "trustManager");
            this.a = trustManager;
            this.b = method;
        }

        @Override // ez1.e
        @Nullable
        public final X509Certificate a(@NotNull X509Certificate x509Certificate) {
            try {
                Object objInvoke = this.b.invoke(this.a, x509Certificate);
                if (objInvoke != null) {
                    return ((TrustAnchor) objInvoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0138b)) {
                return false;
            }
            C0138b c0138b = (C0138b) obj;
            return kotlin.jvm.internal.i.a(this.a, c0138b.a) && kotlin.jvm.internal.i.a(this.b, c0138b.b);
        }

        public final int hashCode() {
            X509TrustManager x509TrustManager = this.a;
            int iHashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.b;
            return iHashCode + (method != null ? method.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.a + ", findByIssuerAndSignatureMethod=" + this.b + ")";
        }
    }

    static {
        i.c.getClass();
        boolean z = false;
        if ("Dalvik".equals(System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        f = z;
    }

    public b() throws NoSuchMethodException {
        m mVar;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            mVar = new m(Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl")), Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl")), Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl")));
        } catch (Exception e) {
            i.c.getClass();
            i.a.getClass();
            i.i("unable to load android socket classes", 5, e);
            mVar = null;
        }
        ArrayList arrayListL = o.l(new l[]{mVar, new k(cz1.g.f), new k(j.a), new k(cz1.h.a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListL) {
            if (((l) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
        try {
            Class<?> cls = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls.getMethod(MtopConnection.REQ_MODE_GET, new Class[0]);
            method = cls.getMethod("open", String.class);
            method2 = cls.getMethod("warnIfOpen", new Class[0]);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.e = new cz1.i(method3, method, method2);
    }

    @Override // okhttp3.internal.platform.i
    @NotNull
    public final ez1.c b(@NotNull X509TrustManager trustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        kotlin.jvm.internal.i.f(trustManager, "trustManager");
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(trustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        cz1.c cVar = x509TrustManagerExtensions != null ? new cz1.c(trustManager, x509TrustManagerExtensions) : null;
        return cVar != null ? cVar : super.b(trustManager);
    }

    @Override // okhttp3.internal.platform.i
    @NotNull
    public final ez1.e c(@NotNull X509TrustManager trustManager) {
        kotlin.jvm.internal.i.f(trustManager, "trustManager");
        try {
            Method method = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            kotlin.jvm.internal.i.e(method, "method");
            method.setAccessible(true);
            return new C0138b(trustManager, method);
        } catch (NoSuchMethodException unused) {
            return super.c(trustManager);
        }
    }

    @Override // okhttp3.internal.platform.i
    public final void d(@NotNull SSLSocket sSLSocket, @Nullable String str, @NotNull List<Protocol> protocols) {
        Object next;
        kotlin.jvm.internal.i.f(protocols, "protocols");
        Iterator it = this.d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((l) next).a(sSLSocket));
        l lVar = (l) next;
        if (lVar != null) {
            lVar.f(sSLSocket, str, protocols);
        }
    }

    @Override // okhttp3.internal.platform.i
    public final void e(@NotNull Socket socket, @NotNull InetSocketAddress address, int i) throws IOException {
        kotlin.jvm.internal.i.f(address, "address");
        try {
            socket.connect(address, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
    }

    @Override // okhttp3.internal.platform.i
    @Nullable
    public final String f(@NotNull SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((l) next).a(sSLSocket));
        l lVar = (l) next;
        if (lVar != null) {
            return lVar.c(sSLSocket);
        }
        return null;
    }

    @Override // okhttp3.internal.platform.i
    @Nullable
    public final Object g() {
        cz1.i iVar = this.e;
        iVar.getClass();
        Method method = iVar.a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, new Object[0]);
                Method method2 = iVar.b;
                kotlin.jvm.internal.i.c(method2);
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // okhttp3.internal.platform.i
    public final boolean h(@NotNull String hostname) {
        kotlin.jvm.internal.i.f(hostname, "hostname");
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return p.a().isCleartextTrafficPermitted(hostname);
        }
        if (i < 23) {
            return true;
        }
        NetworkSecurityPolicy networkSecurityPolicyA = p.a();
        kotlin.jvm.internal.i.e(networkSecurityPolicyA, "NetworkSecurityPolicy.getInstance()");
        return u.d(networkSecurityPolicyA);
    }

    @Override // okhttp3.internal.platform.i
    public final void k(@Nullable Object obj, @NotNull String message) {
        kotlin.jvm.internal.i.f(message, "message");
        cz1.i iVar = this.e;
        iVar.getClass();
        if (obj != null) {
            try {
                Method method = iVar.c;
                kotlin.jvm.internal.i.c(method);
                method.invoke(obj, new Object[0]);
                return;
            } catch (Exception unused) {
            }
        }
        i.j(this, message, 4);
    }

    @Override // okhttp3.internal.platform.i
    @Nullable
    public final X509TrustManager o(@NotNull SSLSocketFactory sSLSocketFactory) {
        Object next;
        Iterator it = this.d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((l) next).e(sSLSocketFactory));
        l lVar = (l) next;
        if (lVar != null) {
            return lVar.d(sSLSocketFactory);
        }
        return null;
    }
}
