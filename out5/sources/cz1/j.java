package cz1;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import org.conscrypt.Conscrypt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements l {

    @NotNull
    public static final a a = new a();

    public static final class a implements k.a {
        @Override // cz1.k.a
        public final boolean a(@NotNull SSLSocket sSLSocket) {
            okhttp3.internal.platform.d.f.getClass();
            return okhttp3.internal.platform.d.e && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // cz1.k.a
        @NotNull
        public final l b(@NotNull SSLSocket sSLSocket) {
            return new j();
        }
    }

    @Override // cz1.l
    public final boolean a(@NotNull SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // cz1.l
    public final boolean b() {
        okhttp3.internal.platform.d.f.getClass();
        return okhttp3.internal.platform.d.e;
    }

    @Override // cz1.l
    @Nullable
    public final String c(@NotNull SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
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
    public final void f(@NotNull SSLSocket sSLSocket, @Nullable String str, @NotNull List<? extends Protocol> protocols) {
        kotlin.jvm.internal.i.f(protocols, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            okhttp3.internal.platform.i.c.getClass();
            Object[] array = okhttp3.internal.platform.i.a.a(protocols).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
        }
    }
}
