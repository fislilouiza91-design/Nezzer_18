package cz1;

import android.annotation.SuppressLint;
import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import okhttp3.internal.SuppressSignatureCheck;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SuppressSignatureCheck
@SuppressLint({"NewApi"})
public final class b implements l {
    public static final a a = new a();

    @SuppressSignatureCheck
    public static final class a {
    }

    @Override // cz1.l
    public final boolean a(@NotNull SSLSocket sSLSocket) {
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // cz1.l
    public final boolean b() {
        a.getClass();
        okhttp3.internal.platform.i.c.getClass();
        return "Dalvik".equals(System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT >= 29;
    }

    @Override // cz1.l
    @SuppressLint({"NewApi"})
    @Nullable
    public final String c(@NotNull SSLSocket sSLSocket) {
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // cz1.l
    @Nullable
    public final X509TrustManager d(@NotNull SSLSocketFactory sSLSocketFactory) {
        return null;
    }

    @Override // cz1.l
    public final boolean e(@NotNull SSLSocketFactory sSLSocketFactory) {
        return false;
    }

    @Override // cz1.l
    @SuppressLint({"NewApi"})
    public final void f(@NotNull SSLSocket sSLSocket, @Nullable String str, @NotNull List<? extends Protocol> protocols) throws IOException {
        kotlin.jvm.internal.i.f(protocols, "protocols");
        try {
            com.huawei.hms.framework.common.j.b(sSLSocket);
            SSLParameters sslParameters = sSLSocket.getSSLParameters();
            kotlin.jvm.internal.i.e(sslParameters, "sslParameters");
            okhttp3.internal.platform.i.c.getClass();
            Object[] array = okhttp3.internal.platform.i.a.a(protocols).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            sslParameters.setApplicationProtocols((String[]) array);
            sSLSocket.setSSLParameters(sslParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }
}
