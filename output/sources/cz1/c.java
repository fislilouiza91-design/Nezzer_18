package cz1;

import android.net.http.X509TrustManagerExtensions;
import com.taobao.android.tlog.protocol.utils.RSAUtils;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.SuppressSignatureCheck;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends ez1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X509TrustManager f50621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X509TrustManagerExtensions f50622b;

    public c(@NotNull X509TrustManager trustManager, @NotNull X509TrustManagerExtensions x509TrustManagerExtensions) {
        kotlin.jvm.internal.i.f(trustManager, "trustManager");
        this.f50621a = trustManager;
        this.f50622b = x509TrustManagerExtensions;
    }

    @Override // ez1.c
    @SuppressSignatureCheck
    @NotNull
    public final List a(@NotNull String hostname, @NotNull List chain) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.i.f(chain, "chain");
        kotlin.jvm.internal.i.f(hostname, "hostname");
        Object[] array = chain.toArray(new X509Certificate[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        try {
            List<X509Certificate> listCheckServerTrusted = this.f50622b.checkServerTrusted((X509Certificate[]) array, RSAUtils.KEY_ALGORITHM, hostname);
            kotlin.jvm.internal.i.e(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e12) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e12.getMessage());
            sSLPeerUnverifiedException.initCause(e12);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof c) && ((c) obj).f50621a == this.f50621a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f50621a);
    }
}
