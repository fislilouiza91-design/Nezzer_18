package oh;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedBlockingQueue f64291b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f64292c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f64293a;

    static {
        o oVar = new o();
        oVar.f64293a = false;
        f64292c = oVar;
    }

    public static void a(String str) {
        LinkedBlockingQueue linkedBlockingQueue = f64291b;
        if (linkedBlockingQueue.contains(str)) {
            ph.e.f("", "queueCache contains", str);
            return;
        }
        try {
            linkedBlockingQueue.put(str);
            ph.e.f("", "queueCache put", str, "queueCache size", Integer.valueOf(linkedBlockingQueue.size()));
        } catch (Exception e12) {
            ph.e.f("", e12);
        }
    }

    public final synchronized void b() {
        if (!this.f64293a) {
            this.f64293a = true;
            ph.o oVarB = ph.o.b();
            o oVar = f64292c;
            oVarB.getClass();
            ph.o.c(null, oVar, 0L);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (this.f64293a) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = f64291b;
                String str = (String) linkedBlockingQueue.take();
                ph.e.f("", "take queueCache size", Integer.valueOf(linkedBlockingQueue.size()));
                if ("i".equals(str)) {
                    com.alibaba.analytics.core.sync.b bVarC = com.alibaba.analytics.core.sync.b.c();
                    bVarC.getClass();
                    try {
                        if (fh.c.E.i()) {
                            ph.e.m("UploadLogFromDB", "isAllServiceClosed");
                        } else {
                            bVarC.e();
                        }
                    } catch (Throwable th2) {
                        ph.e.h("UploadLogFromDB", th2, new Object[0]);
                    }
                    try {
                        f fVar = bVarC.f11085b;
                        if (fVar != null) {
                            fVar.a();
                        }
                    } catch (Throwable th3) {
                        ph.e.h("UploadLogFromDB", th3, new Object[0]);
                    }
                } else if ("r".equals(str)) {
                    com.alibaba.analytics.core.sync.a aVarD = com.alibaba.analytics.core.sync.a.d();
                    aVarD.getClass();
                    ph.e.d();
                    try {
                        com.alibaba.analytics.core.config.o.d().getClass();
                        if (!com.alibaba.analytics.core.config.o.f()) {
                            aVarD.g();
                        }
                    } catch (Throwable th4) {
                        ph.e.h(null, th4, new Object[0]);
                    }
                }
            } catch (Throwable th5) {
                ph.e.f("", th5);
            }
        }
    }
}
