package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import com.alibaba.global.payment.ui.viewmodel.PaymentAutoSubmitActionViewModel;
import com.alibaba.global.payment.ui.viewmodel.PaymentAutoSubmitActionViewModel$submitRunnable$1;
import com.aliexpress.android.aeflash.monitor.page.AndroidPage;
import com.aliexpress.android.aeflash.utils.ExecutorInObject;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.module.imagesearch.irp.IrpActivity;
import com.taobao.tao.log.upload.LogFileUploadManager;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1693b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f1692a = i10;
        this.f1693b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2 = this.f1693b;
        switch (this.f1692a) {
            case 0:
                Activity activity = (Activity) obj2;
                if (!activity.isFinishing()) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 < 28) {
                        Class<?> cls = g.f1712a;
                        boolean z10 = i10 == 26 || i10 == 27;
                        Method method = g.f1717f;
                        if ((!z10 || method != null) && (g.f1716e != null || g.f1715d != null)) {
                            Object obj3 = g.f1714c.get(activity);
                            if (obj3 != null && (obj = g.f1713b.get(activity)) != null) {
                                Application application = activity.getApplication();
                                g.a aVar = new g.a(activity);
                                application.registerActivityLifecycleCallbacks(aVar);
                                Handler handler = g.f1718g;
                                handler.post(new d(aVar, obj3));
                                try {
                                    if (i10 == 26 || i10 == 27) {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj3, null, null, 0, bool, null, null, bool, bool);
                                    } else {
                                        activity.recreate();
                                    }
                                    handler.post(new e(application, aVar));
                                } catch (Throwable th2) {
                                    handler.post(new e(application, aVar));
                                    throw th2;
                                }
                                break;
                            }
                        }
                        activity.recreate();
                    } else {
                        Class<?> cls2 = g.f1712a;
                        activity.recreate();
                    }
                }
                break;
            case 1:
                PaymentAutoSubmitActionViewModel.d1((PaymentAutoSubmitActionViewModel$submitRunnable$1) obj2);
                break;
            case 2:
                ExecutorInObject.a((AndroidPage.onLeave.1) obj2);
                break;
            case 3:
                AISkuPanelFragment.N2((AISkuPanelFragment) obj2);
                break;
            case 4:
                ((IrpActivity.a) obj2).a.getPresenter().g();
                break;
            case 5:
                LogFileUploadManager.a((LogFileUploadManager) obj2);
                break;
            default:
                o61.g0.v((m61.g) obj2);
                break;
        }
    }
}
