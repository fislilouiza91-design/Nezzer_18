package x;

import com.facebook.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f16835b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f16836a;

    public static a b() {
        if (f16835b == null) {
            synchronized (a.class) {
                try {
                    if (f16835b == null) {
                        f16835b = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f16835b;
    }

    public final u a() {
        if (this.f16836a == null) {
            this.f16836a = new u(3);
        }
        return this.f16836a;
    }
}
