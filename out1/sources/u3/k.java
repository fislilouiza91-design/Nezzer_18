package u3;

import java.net.Inet6Address;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Inet6Address f16376b;

    public k(Inet6Address inet6Address, int i10) {
        this.f16375a = i10;
        this.f16376b = inet6Address;
    }

    public final String toString() {
        return this.f16376b.getHostAddress() + "/" + this.f16375a;
    }
}
