package t51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.network.networkspeed.ConnectionQuality;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AtomicReference<ConnectionQuality> f68936d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68938f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f68933a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f68934b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<ConnectionQuality> f68935c = new AtomicReference<>(ConnectionQuality.UNKNOWN);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<InterfaceC0951b> f68937e = new ArrayList<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f68939a = new b();
    }

    /* JADX INFO: renamed from: t51.b$b, reason: collision with other inner class name */
    public interface InterfaceC0951b {
        void a(ConnectionQuality connectionQuality);
    }

    public static b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "826182328") ? (b) iSurgeon.surgeon$dispatch("826182328", new Object[0]) : a.f68939a;
    }

    public final synchronized void a(long j12, long j13) {
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1505242597")) {
                iSurgeon.surgeon$dispatch("-1505242597", new Object[]{this, Long.valueOf(j12), Long.valueOf(j13)});
                return;
            }
            if (j13 != 0) {
                double d12 = ((j12 * 1.0d) / j13) * 8.0d;
                if (d12 >= 10.0d) {
                    this.f68933a.a(d12);
                    if (!this.f68934b) {
                        if (this.f68935c.get() != b()) {
                            this.f68934b = true;
                            this.f68936d = new AtomicReference<>(b());
                        }
                        return;
                    }
                    this.f68938f++;
                    if (b() != this.f68936d.get()) {
                        this.f68934b = false;
                        this.f68938f = 1;
                    }
                    if (this.f68938f >= 5.0d) {
                        this.f68934b = false;
                        this.f68938f = 1;
                        this.f68935c.set(this.f68936d.get());
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1955170551")) {
                            iSurgeon2.surgeon$dispatch("-1955170551", new Object[]{this});
                        } else {
                            ArrayList<InterfaceC0951b> arrayList = this.f68937e;
                            int size = arrayList.size();
                            for (int i12 = 0; i12 < size; i12++) {
                                arrayList.get(i12).a(this.f68935c.get());
                            }
                        }
                    }
                }
            }
        }
    }

    public final synchronized ConnectionQuality b() {
        ConnectionQuality connectionQuality;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362201200")) {
            return (ConnectionQuality) iSurgeon.surgeon$dispatch("1362201200", new Object[]{this});
        }
        d dVar = this.f68933a;
        if (dVar == null) {
            return ConnectionQuality.UNKNOWN;
        }
        double dB = dVar.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1775519039")) {
            connectionQuality = (ConnectionQuality) iSurgeon2.surgeon$dispatch("1775519039", new Object[]{this, Double.valueOf(dB)});
        } else if (dB < 0.0d) {
            connectionQuality = ConnectionQuality.UNKNOWN;
        } else if (dB < 150.0d) {
            connectionQuality = ConnectionQuality.POOR;
        } else if (dB < 550.0d) {
            connectionQuality = ConnectionQuality.MODERATE;
        } else {
            connectionQuality = dB < 2000.0d ? ConnectionQuality.GOOD : ConnectionQuality.EXCELLENT;
        }
        return connectionQuality;
    }

    public final void d(com.aliexpress.module.settings.a.C0314a c0314a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251676233")) {
        } else {
            this.f68937e.add(c0314a);
            this.f68935c.get();
        }
    }
}
