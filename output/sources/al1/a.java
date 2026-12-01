package al1;

import androidx.annotation.GuardedBy;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import xk1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f632d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f633e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public long f635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public int f636c;

    public a() {
        if (bl1.a.f5974a == null) {
            Pattern pattern = j.f73210c;
            bl1.a.f5974a = new bl1.a();
        }
        bl1.a aVar = bl1.a.f5974a;
        if (j.f73211d == null) {
            j.f73211d = new j(aVar);
        }
        this.f634a = j.f73211d;
    }

    public final synchronized long a(int i12) {
        try {
            if (!(i12 == 429 || (i12 >= 500 && i12 < 600))) {
                return f632d;
            }
            double dPow = Math.pow(2.0d, this.f636c);
            this.f634a.getClass();
            return (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), f633e);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    public final synchronized boolean b() {
        boolean z12;
        if (this.f636c != 0) {
            this.f634a.f73212a.getClass();
            if (System.currentTimeMillis() > this.f635b) {
                z12 = true;
            } else {
                z12 = false;
            }
        } else {
            z12 = true;
        }
        return z12;
    }

    public final synchronized void c() {
        this.f636c = 0;
    }

    public final synchronized void d(int i12) {
        try {
            if ((i12 >= 200 && i12 < 300) || i12 == 401 || i12 == 404) {
                c();
                return;
            }
            this.f636c++;
            long jA = a(i12);
            this.f634a.f73212a.getClass();
            this.f635b = System.currentTimeMillis() + jA;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
