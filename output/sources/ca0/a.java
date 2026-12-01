package ca0;

import com.aliexpress.app.init.tasks.InitAddressPreload;
import com.aliexpress.app.optimize.startup.tasks.InitGlobalABTest;
import com.aliexpress.module.launcher.biz.task.InitUserGrowthLifeCycleListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6584a;

    public /* synthetic */ a(int i12) {
        this.f6584a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6584a) {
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
