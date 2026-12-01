package d3;

import anet.channel.util.ALog;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements u3.d.InterfaceC0205d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f12719a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = f.this.f12719a;
            iVar.getClass();
            ALog.e("anet.HorseRaceDetector", "network detect thread start", null, new Object[0]);
            while (true) {
                synchronized (iVar.f12729a) {
                    try {
                        if (!anet.channel.b.n0()) {
                            iVar.f12729a.clear();
                            return;
                        }
                        Map.Entry<String, anet.channel.strategy.q.f> entryPollFirstEntry = iVar.f12729a.pollFirstEntry();
                        if (entryPollFirstEntry == null) {
                            return;
                        }
                        try {
                            iVar.b(entryPollFirstEntry.getValue());
                        } catch (Exception e10) {
                            ALog.d("anet.HorseRaceDetector", "start hr task failed", null, e10, new Object[0]);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public f(i iVar) {
        this.f12719a = iVar;
    }

    @Override // u3.d.InterfaceC0205d
    public final void background() {
        ALog.f("anet.HorseRaceDetector", "background", null, new Object[0]);
        if (anet.channel.b.n0()) {
            t3.b.f16076h.submit(new a());
        }
    }

    @Override // u3.d.InterfaceC0205d
    public final void forground() {
    }
}
