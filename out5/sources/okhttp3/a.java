package okhttp3;

import androidx.credentials.d1;
import com.taobao.orange.OConstant;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    @NotNull
    public final t a;

    @NotNull
    public final List<Protocol> b;

    @NotNull
    public final List<k> c;

    @NotNull
    public final p d;

    @NotNull
    public final SocketFactory e;

    @Nullable
    public final SSLSocketFactory f;

    @Nullable
    public final HostnameVerifier g;

    @Nullable
    public final CertificatePinner h;

    @NotNull
    public final b i;

    @Nullable
    public final Proxy j;

    @NotNull
    public final ProxySelector k;

    public a(@NotNull String uriHost, int i, @NotNull p dns, @NotNull SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable CertificatePinner certificatePinner, @NotNull b proxyAuthenticator, @Nullable Proxy proxy, @NotNull List protocols, @NotNull List connectionSpecs, @NotNull ProxySelector proxySelector) {
        kotlin.jvm.internal.i.f(uriHost, "uriHost");
        kotlin.jvm.internal.i.f(dns, "dns");
        kotlin.jvm.internal.i.f(socketFactory, "socketFactory");
        kotlin.jvm.internal.i.f(proxyAuthenticator, "proxyAuthenticator");
        kotlin.jvm.internal.i.f(protocols, "protocols");
        kotlin.jvm.internal.i.f(connectionSpecs, "connectionSpecs");
        kotlin.jvm.internal.i.f(proxySelector, "proxySelector");
        this.d = dns;
        this.e = socketFactory;
        this.f = sSLSocketFactory;
        this.g = hostnameVerifier;
        this.h = certificatePinner;
        this.i = proxyAuthenticator;
        this.j = proxy;
        this.k = proxySelector;
        t.a aVar = new t.a();
        String str = sSLSocketFactory != null ? OConstant.HTTPS : OConstant.HTTP;
        if (str.equalsIgnoreCase(OConstant.HTTP)) {
            aVar.a = OConstant.HTTP;
        } else {
            if (!str.equalsIgnoreCase(OConstant.HTTPS)) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            aVar.a = OConstant.HTTPS;
        }
        String strB = wy1.a.b(t.b.d(t.l, uriHost, 0, 0, 7));
        if (strB == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(uriHost));
        }
        aVar.d = strB;
        if (1 > i || 65535 < i) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "unexpected port: ").toString());
        }
        aVar.e = i;
        this.a = aVar.b();
        this.b = wy1.d.w(protocols);
        this.c = wy1.d.w(connectionSpecs);
    }

    public final boolean a(@NotNull a that) {
        kotlin.jvm.internal.i.f(that, "that");
        return kotlin.jvm.internal.i.a(this.d, that.d) && kotlin.jvm.internal.i.a(this.i, that.i) && kotlin.jvm.internal.i.a(this.b, that.b) && kotlin.jvm.internal.i.a(this.c, that.c) && kotlin.jvm.internal.i.a(this.k, that.k) && kotlin.jvm.internal.i.a(this.j, that.j) && kotlin.jvm.internal.i.a(this.f, that.f) && kotlin.jvm.internal.i.a(this.g, that.g) && kotlin.jvm.internal.i.a(this.h, that.h) && this.a.f == that.a.f;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.i.a(this.a, aVar.a) && a(aVar);
    }

    public final int hashCode() {
        return Objects.hashCode(this.h) + ((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + ((Objects.hashCode(this.j) + ((this.k.hashCode() + android.taobao.windvane.embed.a.b(android.taobao.windvane.embed.a.b((this.i.hashCode() + ((this.d.hashCode() + d1.a(527, 31, this.a.j)) * 31)) * 31, 31, this.b), 31, this.c)) * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        t tVar = this.a;
        sb.append(tVar.e);
        sb.append(':');
        sb.append(tVar.f);
        sb.append(", ");
        Proxy proxy = this.j;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.k;
        }
        return aq0.a0.b(sb, str, "}");
    }
}
