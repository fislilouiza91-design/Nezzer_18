package mc;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile b f61760c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f61761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f61762b;

    public b() {
        HandlerThread handlerThread = new HandlerThread("gdm-stream-async-thread");
        handlerThread.setPriority(10);
        handlerThread.start();
        this.f61762b = handlerThread;
        this.f61761a = new Handler(handlerThread.getLooper());
    }

    public static b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1393989071")) {
            return (b) iSurgeon.surgeon$dispatch("1393989071", new Object[0]);
        }
        if (f61760c == null) {
            synchronized (b.class) {
                try {
                    if (f61760c == null) {
                        f61760c = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f61760c;
    }

    public final Handler b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2072038109") ? (Handler) iSurgeon.surgeon$dispatch("2072038109", new Object[]{this}) : this.f61761a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1705548790")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1705548790", new Object[]{this})).booleanValue();
        }
        HandlerThread handlerThread = this.f61762b;
        return (handlerThread == null || !handlerThread.isAlive() || handlerThread.getLooper() == null) ? false : true;
    }
}
