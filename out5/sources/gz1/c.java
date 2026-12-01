package gz1;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class c extends e0 {
    public static final long h;
    public static final long i;
    public static c j;
    public boolean e;
    public c f;
    public long g;

    public static final class a {
        @Nullable
        public static c a() throws InterruptedException {
            c cVar = c.j;
            kotlin.jvm.internal.i.c(cVar);
            c cVar2 = cVar.f;
            if (cVar2 == null) {
                long jNanoTime = System.nanoTime();
                c.class.wait(c.h);
                c cVar3 = c.j;
                kotlin.jvm.internal.i.c(cVar3);
                if (cVar3.f != null || System.nanoTime() - jNanoTime < c.i) {
                    return null;
                }
                return c.j;
            }
            long jNanoTime2 = cVar2.g - System.nanoTime();
            if (jNanoTime2 > 0) {
                long j = jNanoTime2 / 1000000;
                c.class.wait(j, (int) (jNanoTime2 - (1000000 * j)));
                return null;
            }
            c cVar4 = c.j;
            kotlin.jvm.internal.i.c(cVar4);
            cVar4.f = cVar2.f;
            cVar2.f = null;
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
                        c cVar = c.j;
                        cVarA = a.a();
                        if (cVarA == c.j) {
                            c.j = null;
                            return;
                        }
                        kotlin.l lVar = kotlin.l.a;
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
        h = millis;
        i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void h() {
        c cVar;
        if (this.e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long j2 = this.c;
        boolean z = this.a;
        if (j2 != 0 || z) {
            this.e = true;
            synchronized (c.class) {
                try {
                    if (j == null) {
                        j = new c();
                        b bVar = new b("Okio Watchdog");
                        bVar.setDaemon(true);
                        bVar.start();
                    }
                    long jNanoTime = System.nanoTime();
                    if (j2 != 0 && z) {
                        this.g = Math.min(j2, c() - jNanoTime) + jNanoTime;
                    } else if (j2 != 0) {
                        this.g = j2 + jNanoTime;
                    } else {
                        if (!z) {
                            throw new AssertionError();
                        }
                        this.g = c();
                    }
                    long j3 = this.g - jNanoTime;
                    c cVar2 = j;
                    kotlin.jvm.internal.i.c(cVar2);
                    while (true) {
                        cVar = cVar2.f;
                        if (cVar == null || j3 < cVar.g - jNanoTime) {
                            break;
                            break;
                        }
                        cVar2 = cVar;
                    }
                    this.f = cVar;
                    cVar2.f = this;
                    if (cVar2 == j) {
                        c.class.notify();
                    }
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean i() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        synchronized (c.class) {
            c cVar = j;
            while (cVar != null) {
                c cVar2 = cVar.f;
                if (cVar2 == this) {
                    cVar.f = this.f;
                    this.f = null;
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
