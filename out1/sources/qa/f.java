package qa;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d8.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerThread f15440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f15441b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f15442a = new f();
    }

    public f() {
        HandlerThread handlerThread = new HandlerThread("SuggestTaskManager-" + hashCode());
        this.f15440a = handlerThread;
        handlerThread.start();
        this.f15441b = new Handler(handlerThread.getLooper());
    }

    public static f a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1238185498") ? (f) iSurgeon.surgeon$dispatch("-1238185498", new Object[0]) : a.f15442a;
    }

    public final void b(Runnable runnable) {
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229236901")) {
            iSurgeon.surgeon$dispatch("-229236901", new Object[]{this, runnable});
            return;
        }
        HandlerThread handlerThread = this.f15440a;
        if (handlerThread == null || !handlerThread.isAlive() || (handler = this.f15441b) == null) {
            return;
        }
        handler.post(runnable);
    }

    public final void c(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1248760673")) {
            iSurgeon.surgeon$dispatch("-1248760673", new Object[]{this, kVar});
        } else if (kVar != null) {
            this.f15441b.removeCallbacks(kVar);
        }
    }
}
