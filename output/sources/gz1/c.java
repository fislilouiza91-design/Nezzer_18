package gz1;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class c extends e0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f54204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f54205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static c f54206j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f54207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f54208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f54209g;

    public static final class a {
        @Nullable
        public static c a() throws InterruptedException {
            c cVar = c.f54206j;
            kotlin.jvm.internal.i.c(cVar);
            c cVar2 = cVar.f54208f;
            if (cVar2 == null) {
                long jNanoTime = System.nanoTime();
                c.class.wait(c.f54204h);
                c cVar3 = c.f54206j;
                kotlin.jvm.internal.i.c(cVar3);
                if (cVar3.f54208f != null || System.nanoTime() - jNanoTime < c.f54205i) {
                    return null;
                }
                return c.f54206j;
            }
            long jNanoTime2 = cVar2.f54209g - System.nanoTime();
            if (jNanoTime2 > 0) {
                long j12 = jNanoTime2 / 1000000;
                c.class.wait(j12, (int) (jNanoTime2 - (1000000 * j12)));
                return null;
            }
            c cVar4 = c.f54206j;
            kotlin.jvm.internal.i.c(cVar4);
            cVar4.f54208f = cVar2.f54208f;
            cVar2.f54208f = null;
            return cVar2;
        }
    }

    public static final class b extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            c cVarA;
            while (true) {
                try {
                    synchronized (c.class) {
                        c cVar = c.f54206j;
                        cVarA = a.a();
                        if (cVarA == c.f54206j) {
                            c.f54206j = null;
                            return;
                        }
                        kotlin.l lVar = kotlin.l.f58020a;
                    }
                    if (cVarA != null) {
                        cVarA.j();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f54204h = millis;
        f54205i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void h() {
        c cVar;
        if (this.f54207e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long j12 = this.f54218c;
        boolean z12 = this.f54216a;
        if (j12 != 0 || z12) {
            this.f54207e = true;
            synchronized (c.class) {
                try {
                    if (f54206j == null) {
                        f54206j = new c();
                        b bVar = new b("Okio Watchdog");
                        bVar.setDaemon(true);
                        bVar.start();
                    }
                    long jNanoTime = System.nanoTime();
                    if (j12 != 0 && z12) {
                        this.f54209g = Math.min(j12, c() - jNanoTime) + jNanoTime;
                    } else if (j12 != 0) {
                        this.f54209g = j12 + jNanoTime;
                    } else {
                        if (!z12) {
                            throw new AssertionError();
                        }
                        this.f54209g = c();
                    }
                    long j13 = this.f54209g - jNanoTime;
                    c cVar2 = f54206j;
                    kotlin.jvm.internal.i.c(cVar2);
                    while (true) {
                        cVar = cVar2.f54208f;
                        if (cVar == null || j13 < cVar.f54209g - jNanoTime) {
                            break;
                            break;
                        }
                        cVar2 = cVar;
                    }
                    this.f54208f = cVar;
                    cVar2.f54208f = this;
                    if (cVar2 == f54206j) {
                        c.class.notify();
                    }
                    kotlin.l lVar = kotlin.l.f58020a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final boolean i() {
        if (!this.f54207e) {
            return false;
        }
        this.f54207e = false;
        synchronized (c.class) {
            c cVar = f54206j;
            while (cVar != null) {
                c cVar2 = cVar.f54208f;
                if (cVar2 == this) {
                    cVar.f54208f = this.f54208f;
                    this.f54208f = null;
                    return false;
                }
                cVar = cVar2;
            }
            return true;
        }
    }

    public void j() {
    }
}
