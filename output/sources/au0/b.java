package au0;

import android.app.Application;
import com.aliexpress.android.aesearch.recommend.module.home.HomeCategoryTabBarView;
import com.aliexpress.module.navigation.newtraffic.TrafficLandingActivity;
import com.aliexpress.module.push.service.INotificationService;
import com.taobao.tao.log.interceptor.RealTimeLogMessageManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5189b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f5188a = i12;
        this.f5189b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5188a) {
            case 0:
                TrafficLandingActivity.n((TrafficLandingActivity) this.f5189b);
                break;
            case 1:
                HomeCategoryTabBarView.a((HomeCategoryTabBarView) this.f5189b);
                break;
            case 2:
                RealTimeLogMessageManager.lambda$onReceiveMessage$0((byte[]) this.f5189b);
                break;
            default:
                INotificationService iNotificationService = (INotificationService) com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class);
                if (iNotificationService != null) {
                    iNotificationService.updatePushPermissionStatus((Application) this.f5189b);
                }
                break;
        }
    }
}
