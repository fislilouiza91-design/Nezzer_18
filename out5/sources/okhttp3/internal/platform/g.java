package okhttp3.internal.platform;

import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.text.s;
import okhttp3.Protocol;
import okhttp3.internal.SuppressSignatureCheck;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g extends i {
    public static final boolean d;
    public static final a e = new a();

    public static final class a {
    }

    static {
        String property = System.getProperty("java.specification.version");
        Integer numH = property != null ? s.h(property) : null;
        boolean z = true;
        if (numH == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);
            } catch (NoSuchMethodException unused) {
                z = false;
            }
        } else if (numH.intValue() < 9) {
            z = false;
        }
        d = z;
    }

    @Override // okhttp3.internal.platform.i
    @SuppressSignatureCheck
    public final void d(@NotNull SSLSocket sSLSocket, @Nullable String str, @NotNull List<Protocol> protocols) {
        kotlin.jvm.internal.i.f(protocols, "protocols");
        SSLParameters sslParameters = sSLSocket.getSSLParameters();
        i.c.getClass();
        ArrayList arrayListA = i.a.a(protocols);
        kotlin.jvm.internal.i.e(sslParameters, "sslParameters");
        Object[] array = arrayListA.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        sslParameters.setApplicationProtocols((String[]) array);
        sSLSocket.setSSLParameters(sslParameters);
    }

    @Override // okhttp3.internal.platform.i
    @SuppressSignatureCheck
    @Nullable
    public final String f(@NotNull SSLSocket sSLSocket) {
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null) {
                return null;
            }
            if (applicationProtocol.hashCode() == 0 && applicationProtocol.equals("")) {
                return null;
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    @Override // okhttp3.internal.platform.i
    @Nullable
    public final X509TrustManager o(@NotNull SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }
}
