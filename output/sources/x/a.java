package x;

import com.facebook.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f72611b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f72612a;

    public static a b() {
        if (f72611b == null) {
            synchronized (a.class) {
                try {
                    if (f72611b == null) {
                        f72611b = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f72611b;
    }

    public final u a() {
        if (this.f72612a == null) {
            this.f72612a = new u(3);
        }
        return this.f72612a;
    }
}
