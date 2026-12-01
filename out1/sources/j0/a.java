package j0;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HandlerThread f14080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Handler f14081b;

    static {
        HandlerThread handlerThread = new HandlerThread("prefetch_event_handler");
        f14080a = handlerThread;
        f14081b = null;
        try {
            handlerThread.start();
        } catch (Throwable unused) {
        }
    }

    public static Handler a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551410091")) {
            return (Handler) iSurgeon.surgeon$dispatch("551410091", new Object[0]);
        }
        Handler handler = f14081b;
        if (handler != null) {
            return handler;
        }
        try {
            HandlerThread handlerThread = f14080a;
            if (handlerThread.getLooper() == null) {
                return null;
            }
            Handler handler2 = new Handler(handlerThread.getLooper());
            f14081b = handler2;
            return handler2;
        } catch (Throwable unused) {
            return null;
        }
    }
}
