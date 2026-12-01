package androidx.appcompat.widget;

import com.aliexpress.android.aeflash.health.HealthWatcher;
import com.aliexpress.module.memory.monitor.MemMonitorStatistic;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f740b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f739a = i10;
        this.f740b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f739a) {
            case 0:
                ((Toolbar) this.f740b).invalidateMenu();
                break;
            case 1:
                com.alibaba.global.verifysdk.password.f.S2((com.alibaba.global.verifysdk.password.f) this.f740b);
                break;
            case 2:
                HealthWatcher.c((String) this.f740b);
                break;
            case 3:
                MemMonitorStatistic.b((Map) this.f740b);
                break;
            default:
                ql.a aVar = (ql.a) this.f740b;
                aVar.b = null;
                aVar.a = null;
                com.aidc.immortal.a.f6248b = null;
                com.aidc.immortal.a.f6249c = null;
                aVar.A((String) null, (String) null, (String) null);
                break;
        }
    }
}
