package androidx.appcompat.widget;

import com.aliexpress.android.aeflash.health.HealthWatcher;
import com.aliexpress.module.memory.monitor.MemMonitorStatistic;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1268b;

    public /* synthetic */ m(Object obj, int i12) {
        this.f1267a = i12;
        this.f1268b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1267a) {
            case 0:
                ((Toolbar) this.f1268b).invalidateMenu();
                break;
            case 1:
                com.alibaba.global.verifysdk.password.f.S2((com.alibaba.global.verifysdk.password.f) this.f1268b);
                break;
            case 2:
                HealthWatcher.c((String) this.f1268b);
                break;
            case 3:
                MemMonitorStatistic.b((Map) this.f1268b);
                break;
            default:
                ql.a aVar = (ql.a) this.f1268b;
                aVar.f66585b = null;
                aVar.f66584a = null;
                com.aidc.immortal.a.f8352b = null;
                com.aidc.immortal.a.f8353c = null;
                aVar.A(null, null, null);
                break;
        }
    }
}
