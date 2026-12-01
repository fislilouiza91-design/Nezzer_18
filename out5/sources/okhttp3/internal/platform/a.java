package okhttp3.internal.platform;

import android.annotation.SuppressLint;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import com.aliexpress.module.cart.widget.p;
import cz1.j;
import cz1.k;
import cz1.l;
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
public final class a extends i {
    public static final boolean e;
    public static final C0137a f = new C0137a();
    public final ArrayList d;

    /* JADX INFO: renamed from: okhttp3.internal.platform.a$a, reason: collision with other inner class name */
    public static final class C0137a {
    }

    static {
        i.c.getClass();
        e = "Dalvik".equals(System.getProperty("java.vm.name")) && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        cz1.b.a.getClass();
        i.c.getClass();
        ArrayList arrayListL = o.l(new l[]{(!"Dalvik".equals(System.getProperty("java.vm.name")) || Build.VERSION.SDK_INT < 29) ? null : new cz1.b(), new k(cz1.g.f), new k(j.a), new k(cz1.h.a)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListL) {
            if (((l) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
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
    public final void d(@NotNull SSLSocket sSLSocket, @Nullable String str, @NotNull List<? extends Protocol> protocols) {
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
    @SuppressLint({"NewApi"})
    public final boolean h(@NotNull String hostname) {
        kotlin.jvm.internal.i.f(hostname, "hostname");
        return p.a().isCleartextTrafficPermitted(hostname);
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
