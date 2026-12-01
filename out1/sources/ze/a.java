package ze;

import android.os.Process;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f17442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f17443b;

    public a(b bVar, i iVar) {
        this.f17443b = bVar;
        this.f17442a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042530990")) {
            iSurgeon.surgeon$dispatch("-1042530990", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ph0.a.a aVarA = ph0.a.b().a(true);
        aVarA.j(jCurrentTimeMillis);
        try {
            this.f17442a.getDiskCache();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        aVarA.i(System.currentTimeMillis());
        this.f17443b.e("preLoad initDiskCache processID: " + Process.myPid() + ", isMainCache: false, preLoad duration: " + aVarA.d() + "ms", null);
    }
}
