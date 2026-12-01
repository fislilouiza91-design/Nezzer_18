package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f64502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Proxy f64503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InetSocketAddress f64504c;

    public g0(@NotNull a aVar, @NotNull Proxy proxy, @NotNull InetSocketAddress socketAddress) {
        kotlin.jvm.internal.i.f(socketAddress, "socketAddress");
        this.f64502a = aVar;
        this.f64503b = proxy;
        this.f64504c = socketAddress;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return kotlin.jvm.internal.i.a(g0Var.f64502a, this.f64502a) && kotlin.jvm.internal.i.a(g0Var.f64503b, this.f64503b) && kotlin.jvm.internal.i.a(g0Var.f64504c, this.f64504c);
    }

    public final int hashCode() {
        return this.f64504c.hashCode() + ((this.f64503b.hashCode() + ((this.f64502a.hashCode() + 527) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "Route{" + this.f64504c + '}';
    }
}
