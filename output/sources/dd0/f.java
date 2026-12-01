package dd0;

import com.aliexpress.component.monitor.blockcanary.LooperMonitor;
import com.facebook.appevents.ml.ModelManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51217a;

    public /* synthetic */ f(int i12) {
        this.f51217a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f51217a) {
            case 0:
                LooperMonitor.a();
                break;
            default:
                if (!dh1.a.b(ModelManager.class)) {
                    try {
                        wg1.e.a();
                    } catch (Throwable th2) {
                        dh1.a.a(ModelManager.class, th2);
                    }
                    break;
                }
                break;
        }
    }
}
