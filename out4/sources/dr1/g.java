package dr1;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {
    public static g d;
    public boolean b;
    public final PriorityBlockingQueue a = new PriorityBlockingQueue(5);
    public final ir1.a c = ir1.b.d(g.class);

    public class a implements o.a {
        public a() {
        }

        @Override // dr1.o.a
        public final void a(String str) {
            g.this.c.a("Apk update:" + str);
        }

        @Override // dr1.o.a
        public final void b() {
            g.this.a.clear();
        }
    }

    public class b implements o.a {
        public b() {
        }

        @Override // dr1.o.a
        public final void a(String str) {
            g.this.c.a("dynamic feature update:" + str);
        }

        @Override // dr1.o.a
        public final void b() {
            g gVar = g.this;
            gVar.b = true;
            gVar.a.clear();
        }
    }

    public static g b() {
        if (d == null) {
            synchronized (g.class) {
                try {
                    if (d == null) {
                        d = new g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public final void a(d dVar) {
        boolean z = this.b;
        ir1.a aVar = this.c;
        if (z) {
            i.h.a("update_center_all", z ? "update_dynamic_success" : "update_dexpatch_success", "");
            if (dVar.b.getPriority() == 4) {
                String str = dVar.d;
                String str2 = h.a;
                if (str.equals("scan")) {
                    new Handler(Looper.getMainLooper()).post(new f());
                    return;
                }
                aVar.a("dynamic update has finished " + this.b);
                return;
            }
        }
        PriorityBlockingQueue priorityBlockingQueue = this.a;
        if (!priorityBlockingQueue.contains(dVar)) {
            priorityBlockingQueue.add(dVar);
        } else if (dVar.c) {
            aVar.a("update is in progress....");
        }
    }

    public final void c() throws InterruptedException {
        while (true) {
            e eVar = (e) this.a.poll(1000L, TimeUnit.MILLISECONDS);
            if (eVar == null) {
                return;
            }
            if (eVar instanceof d) {
                d dVar = (d) eVar;
                int priority = dVar.b.getPriority();
                c cVar = dVar.e;
                d.a aVar = dVar.a;
                if (priority != 0 && priority != 1) {
                    if (priority == 2) {
                        o oVar = cVar.a;
                        if (oVar != null) {
                            oVar.c(new a());
                        }
                        Thread threadNewThread = aVar.newThread(dVar.e);
                        threadNewThread.start();
                        try {
                            threadNewThread.join();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    } else if (priority == 3) {
                        i.h.a("update_center_all", "update_dispatch_dynamic", "");
                        o oVar2 = cVar.a;
                        if (oVar2 != null) {
                            oVar2.c(new b());
                        }
                        Thread threadNewThread2 = aVar.newThread(dVar.e);
                        threadNewThread2.start();
                        try {
                            threadNewThread2.join();
                        } catch (InterruptedException e2) {
                            e2.printStackTrace();
                        }
                    } else if (priority == 4 || priority == 5) {
                    }
                }
                aVar.newThread(cVar).start();
            }
        }
    }
}
