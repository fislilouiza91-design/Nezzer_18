package oh;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedBlockingQueue f15156b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f15157c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15158a;

    static {
        o oVar = new o();
        oVar.f15158a = false;
        f15157c = oVar;
    }

    public static void a(String str) {
        LinkedBlockingQueue linkedBlockingQueue = f15156b;
        if (linkedBlockingQueue.contains(str)) {
            ph.e.f(CodeInputView.EMPTY_TEXT, "queueCache contains", str);
            return;
        }
        try {
            linkedBlockingQueue.put(str);
            ph.e.f(CodeInputView.EMPTY_TEXT, "queueCache put", str, "queueCache size", Integer.valueOf(linkedBlockingQueue.size()));
        } catch (Exception e10) {
            ph.e.f(CodeInputView.EMPTY_TEXT, e10);
        }
    }

    public final synchronized void b() {
        if (!this.f15158a) {
            this.f15158a = true;
            ph.o oVarB = ph.o.b();
            o oVar = f15157c;
            oVarB.getClass();
            ph.o.c(null, oVar, 0L);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (this.f15158a) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = f15156b;
                String str = (String) linkedBlockingQueue.take();
                ph.e.f(CodeInputView.EMPTY_TEXT, "take queueCache size", Integer.valueOf(linkedBlockingQueue.size()));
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
                        f fVar = bVarC.f8978b;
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
                ph.e.f(CodeInputView.EMPTY_TEXT, th5);
            }
        }
    }
}
