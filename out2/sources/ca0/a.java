package ca0;

import com.aliexpress.app.init.tasks.InitAddressPreload;
import com.aliexpress.app.optimize.startup.tasks.InitGlobalABTest;
import com.aliexpress.module.launcher.biz.task.InitUserGrowthLifeCycleListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ a(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                InitGlobalABTest.onExcute$lambda$0();
                break;
            case 1:
                InitAddressPreload.onExcute$lambda$0();
                break;
            default:
                InitUserGrowthLifeCycleListener.b.a();
                break;
        }
    }
}
