package cz1;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m extends g {
    public final Class<? super SSLSocketFactory> g;
    public final Class<?> h;

    public m(@NotNull Class<? super SSLSocket> cls, @NotNull Class<? super SSLSocketFactory> cls2, @NotNull Class<?> cls3) {
        super(cls);
        this.g = cls2;
        this.h = cls3;
    }

    @Override // cz1.g, cz1.l
    @Nullable
    public final X509TrustManager d(@NotNull SSLSocketFactory sSLSocketFactory) throws IllegalAccessException {
        Object objR = wy1.d.r(this.h, sSLSocketFactory, "sslParameters");
        kotlin.jvm.internal.i.c(objR);
        X509TrustManager x509TrustManager = (X509TrustManager) wy1.d.r(X509TrustManager.class, objR, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) wy1.d.r(X509TrustManager.class, objR, "trustManager");
    }

    @Override // cz1.g, cz1.l
    public final boolean e(@NotNull SSLSocketFactory sSLSocketFactory) {
        return this.g.isInstance(sSLSocketFactory);
    }
}
