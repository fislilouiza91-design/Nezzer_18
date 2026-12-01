package cd0;

import com.aliexpress.app.init.tasks.InitHomeFlowTask;
import com.aliexpress.component.monitor.PLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6652a;

    public /* synthetic */ e(int i12) {
        this.f6652a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6652a) {
            case 0:
                PLogger.g();
                break;
            default:
                InitHomeFlowTask.onExcute$lambda$2();
                break;
        }
    }
}
