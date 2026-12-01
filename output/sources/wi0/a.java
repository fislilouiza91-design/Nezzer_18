package wi0;

import android.os.Looper;
import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.TimeTracer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f72102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f72103b = new Object();

    /* JADX INFO: renamed from: wi0.a$a, reason: collision with other inner class name */
    public static final class RunnableC1041a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-803488279")) {
                iSurgeon.surgeon$dispatch("-803488279", new Object[]{this});
                return;
            }
            Process.setThreadPriority(-8);
            TimeTracer.TimeRecord timeRecordA = TimeTracer.a("AppConfigCache");
            rg0.a.b();
            TimeTracer.b(timeRecordA);
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508982291")) {
            iSurgeon.surgeon$dispatch("508982291", new Object[0]);
            return;
        }
        if (f72102a) {
            return;
        }
        synchronized (f72103b) {
            try {
                if (!f72102a) {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        Thread thread = new Thread(new RunnableC1041a());
                        thread.setName("thread_wcm");
                        thread.setPriority(10);
                        thread.start();
                    } else {
                        rg0.a.b();
                    }
                    f72102a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
