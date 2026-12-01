package cd0;

import com.aliexpress.app.init.tasks.InitHomeFlowTask;
import com.aliexpress.component.monitor.PLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ e(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                PLogger.g();
                break;
            default:
                InitHomeFlowTask.onExcute$lambda$2();
                break;
        }
    }
}
