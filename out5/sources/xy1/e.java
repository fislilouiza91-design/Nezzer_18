package xy1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pl1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e {

    @JvmField
    @NotNull
    public static final e h;

    @NotNull
    public static final Logger i;
    public static final a j = new a();
    public boolean b;
    public long c;

    @NotNull
    public final b g;
    public int a = 10000;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final p f = new p(this);

    public static final class a {
    }

    public static final class b {
        public final ThreadPoolExecutor a;

        public b(@NotNull wy1.c cVar) {
            this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), cVar);
        }

        public final void a(@NotNull p runnable) {
            i.f(runnable, "runnable");
            this.a.execute(runnable);
        }
    }

    static {
        String name = wy1.d.g + " TaskRunner";
        i.f(name, "name");
        h = new e(new b(new wy1.c(name, true)));
        Logger logger = Logger.getLogger(e.class.getName());
        i.e(logger, "Logger.getLogger(TaskRunner::class.java.name)");
        i = logger;
    }

    public e(@NotNull b bVar) {
        this.g = bVar;
    }

    public static final void a(e eVar, xy1.a aVar) {
        eVar.getClass();
        byte[] bArr = wy1.d.a;
        Thread currentThread = Thread.currentThread();
        i.e(currentThread, "currentThread");
        String name = currentThread.getName();
        currentThread.setName(aVar.c);
        try {
            long jA = aVar.a();
            synchronized (eVar) {
                eVar.b(aVar, jA);
                l lVar = l.a;
            }
        } finally {
            synchronized (eVar) {
                eVar.b(aVar, -1L);
                l lVar2 = l.a;
                currentThread.setName(name);
            }
        }
    }

    public final void b(xy1.a aVar, long j2) {
        byte[] bArr = wy1.d.a;
        d dVar = aVar.a;
        i.c(dVar);
        if (dVar.b != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z = dVar.d;
        dVar.d = false;
        dVar.b = null;
        this.d.remove(dVar);
        if (j2 != -1 && !z && !dVar.a) {
            dVar.e(aVar, j2, true);
        }
        if (dVar.c.isEmpty()) {
            return;
        }
        this.e.add(dVar);
    }

    @Nullable
    public final xy1.a c() {
        long j2;
        xy1.a aVar;
        boolean z;
        byte[] bArr = wy1.d.a;
        while (true) {
            ArrayList arrayList = this.e;
            if (arrayList.isEmpty()) {
                return null;
            }
            b bVar = this.g;
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            xy1.a aVar2 = null;
            while (true) {
                if (!it.hasNext()) {
                    j2 = jNanoTime;
                    aVar = null;
                    z = false;
                    break;
                }
                xy1.a aVar3 = (xy1.a) ((d) it.next()).c.get(0);
                j2 = jNanoTime;
                aVar = null;
                long jMax = Math.max(0L, aVar3.b - j2);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar2 != null) {
                        z = true;
                        break;
                    }
                    aVar2 = aVar3;
                }
                jNanoTime = j2;
            }
            ArrayList arrayList2 = this.d;
            if (aVar2 != null) {
                byte[] bArr2 = wy1.d.a;
                aVar2.b = -1L;
                d dVar = aVar2.a;
                i.c(dVar);
                dVar.c.remove(aVar2);
                arrayList.remove(dVar);
                dVar.b = aVar2;
                arrayList2.add(dVar);
                if (z || (!this.b && !arrayList.isEmpty())) {
                    bVar.a(this.f);
                }
                return aVar2;
            }
            if (this.b) {
                if (jMin >= this.c - j2) {
                    return aVar;
                }
                notify();
                return aVar;
            }
            this.b = true;
            this.c = j2 + jMin;
            try {
                try {
                    long j3 = jMin / 1000000;
                    Long.signum(j3);
                    long j4 = jMin - (1000000 * j3);
                    if (j3 > 0 || jMin > 0) {
                        wait(j3, (int) j4);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; size >= 0; size--) {
                        ((d) arrayList2.get(size)).b();
                    }
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        d dVar2 = (d) arrayList.get(size2);
                        dVar2.b();
                        if (dVar2.c.isEmpty()) {
                            arrayList.remove(size2);
                        }
                    }
                }
                this.b = false;
            } catch (Throwable th) {
                this.b = false;
                throw th;
            }
        }
    }

    public final void d(@NotNull d taskQueue) {
        i.f(taskQueue, "taskQueue");
        byte[] bArr = wy1.d.a;
        if (taskQueue.b == null) {
            boolean zIsEmpty = taskQueue.c.isEmpty();
            ArrayList addIfAbsent = this.e;
            if (zIsEmpty) {
                addIfAbsent.remove(taskQueue);
            } else {
                i.f(addIfAbsent, "$this$addIfAbsent");
                if (!addIfAbsent.contains(taskQueue)) {
                    addIfAbsent.add(taskQueue);
                }
            }
        }
        boolean z = this.b;
        b bVar = this.g;
        if (z) {
            notify();
        } else {
            bVar.a(this.f);
        }
    }

    @NotNull
    public final d e() {
        int i2;
        synchronized (this) {
            i2 = this.a;
            this.a = i2 + 1;
        }
        return new d(this, androidx.appcompat.view.menu.c.a(i2, "Q"));
    }
}
