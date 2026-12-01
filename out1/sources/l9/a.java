package l9;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerThread f14592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f14593b;

    /* JADX INFO: renamed from: l9.a$a, reason: collision with other inner class name */
    public static class C0155a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f14594a = new a();
    }

    public a() {
        HandlerThread handlerThread = new HandlerThread("RcmdExposureThread-" + hashCode());
        this.f14592a = handlerThread;
        handlerThread.start();
        this.f14593b = new Handler(handlerThread.getLooper());
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "272105677") ? (a) iSurgeon.surgeon$dispatch("272105677", new Object[0]) : C0155a.f14594a;
    }

    public final void b(n9.a aVar) {
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2019264643")) {
            iSurgeon.surgeon$dispatch("2019264643", new Object[]{this, aVar});
            return;
        }
        HandlerThread handlerThread = this.f14592a;
        if (handlerThread == null || !handlerThread.isAlive() || (handler = this.f14593b) == null) {
            return;
        }
        handler.post(aVar);
    }
}
