package s5;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import o5.f;
import o5.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f15782c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HandlerThread f15786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f15787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f15788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f15789j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f15780a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f15781b = new f(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f15783d = new f(5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f15784e = new ScheduledThreadPoolExecutor(1, new a());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f15785f = new Handler(a0.b("monitor_thread").getLooper());

    public class a implements ThreadFactory {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1843661598") ? (Thread) iSurgeon.surgeon$dispatch("1843661598", new Object[]{this, runnable}) : new Thread(runnable, "scheduled-thread");
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f15790a = new c();
    }

    public c() {
        HandlerThread handlerThread = new HandlerThread("render_thread");
        this.f15786g = handlerThread;
        handlerThread.start();
        this.f15787h = new f(1);
        this.f15789j = new f(1);
        this.f15788i = new f(2);
        this.f15782c = new f(2);
    }

    public static void a(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "197539916")) {
            iSurgeon.surgeon$dispatch("197539916", new Object[]{runnable});
        } else {
            d().f15780a.removeCallbacks(runnable);
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1202725761")) {
            iSurgeon.surgeon$dispatch("-1202725761", new Object[0]);
        } else {
            d().f15787h.f();
            d().f15788i.f();
        }
    }

    public static HandlerThread c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1432732273") ? (HandlerThread) iSurgeon.surgeon$dispatch("-1432732273", new Object[0]) : d().f15786g;
    }

    public static c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "820464419") ? (c) iSurgeon.surgeon$dispatch("820464419", new Object[0]) : b.f15790a;
    }

    public static boolean e(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1901604182") ? ((Boolean) iSurgeon.surgeon$dispatch("1901604182", new Object[]{runnable})).booleanValue() : d().f15780a.post(runnable);
    }

    public static void f(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229887384")) {
            iSurgeon.surgeon$dispatch("-1229887384", new Object[]{gVar});
        } else {
            d().f15787h.execute(gVar);
        }
    }

    public static void g(s5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "979106037")) {
            iSurgeon.surgeon$dispatch("979106037", new Object[]{aVar});
        } else {
            d().f15783d.execute(aVar);
        }
    }

    public static void h(s5.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1657595183")) {
            iSurgeon.surgeon$dispatch("1657595183", new Object[]{bVar});
        } else {
            d().f15785f.post(bVar);
        }
    }

    public static void i(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790859745")) {
            iSurgeon.surgeon$dispatch("790859745", new Object[]{gVar});
        } else {
            d().f15789j.execute(gVar);
        }
    }

    public static void j(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514276545")) {
            iSurgeon.surgeon$dispatch("1514276545", new Object[]{gVar});
        } else {
            d().f15787h.execute(gVar);
        }
    }

    public static void k(g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848862353")) {
            iSurgeon.surgeon$dispatch("-848862353", new Object[]{gVar});
        } else {
            d().f15788i.execute(gVar);
        }
    }

    public static void l(long j10, Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "943068806")) {
            iSurgeon.surgeon$dispatch("943068806", new Object[]{runnable, Long.valueOf(j10)});
        } else {
            d().f15780a.postDelayed(runnable, j10);
        }
    }

    public static void m(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446062590")) {
            iSurgeon.surgeon$dispatch("446062590", new Object[]{runnable});
        } else {
            d().f15780a.post(runnable);
        }
    }

    public static void n(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769154754")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-769154754", new Object[]{runnable})).getClass();
        } else {
            d().f15780a.postAtFrontOfQueue(runnable);
        }
    }

    public static void o(Runnable runnable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386404929")) {
            iSurgeon.surgeon$dispatch("386404929", new Object[]{runnable});
        } else {
            d().f15781b.execute(runnable);
        }
    }

    public static <Params, Progress, Result> void p(AsyncTask<Params, Progress, Result> asyncTask, Params... paramsArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742870134")) {
            iSurgeon.surgeon$dispatch("-742870134", new Object[]{asyncTask, paramsArr});
        } else {
            asyncTask.executeOnExecutor(d().f15781b, paramsArr);
        }
    }

    public static ScheduledExecutorService q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-255240623") ? (ScheduledExecutorService) iSurgeon.surgeon$dispatch("-255240623", new Object[0]) : d().f15784e;
    }
}
