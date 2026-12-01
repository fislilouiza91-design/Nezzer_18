package cz1;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements l {
    public l a;
    public final a b;

    public interface a {
        boolean a(@NotNull SSLSocket sSLSocket);

        @NotNull
        l b(@NotNull SSLSocket sSLSocket);
    }

    public k(@NotNull a aVar) {
        this.b = aVar;
    }

    @Override // cz1.l
    public final boolean a(@NotNull SSLSocket sSLSocket) {
        return this.b.a(sSLSocket);
    }

    @Override // cz1.l
    public final boolean b() {
        return true;
    }

    @Override // cz1.l
    @Nullable
    public final String c(@NotNull SSLSocket sSLSocket) {
        l lVarG = g(sSLSocket);
        if (lVarG != null) {
            return lVarG.c(sSLSocket);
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
        l lVarG = g(sSLSocket);
        if (lVarG != null) {
            lVarG.f(sSLSocket, str, protocols);
        }
    }

    public final synchronized l g(SSLSocket sSLSocket) {
        try {
            if (this.a == null && this.b.a(sSLSocket)) {
                this.a = this.b.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}
