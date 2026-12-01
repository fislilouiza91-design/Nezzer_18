package cz1;

import androidx.lifecycle.r0;
import javax.net.ssl.SSLSocket;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements k.a {
    @Override // cz1.k.a
    public final boolean a(@NotNull SSLSocket sSLSocket) {
        return t.t(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // cz1.k.a
    @NotNull
    public final l b(@NotNull SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError(r0.a(cls, "No OpenSSLSocketImpl superclass of socket of type "));
            }
        }
        return new g(superclass);
    }
}
