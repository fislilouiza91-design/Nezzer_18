package a5;

import android.app.Activity;
import com.aliexpress.module.launcher.biz.task.InitUserGrowthLifeCycleListener;
import com.facebook.login.DeviceAuthDialog;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f26a = i10;
        this.f27b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26a) {
            case 0:
                d.b((d) this.f27b);
                break;
            case 1:
                ((b30.a) this.f27b).i();
                break;
            case 2:
                ((da.a) this.f27b).b();
                break;
            case 3:
                InitUserGrowthLifeCycleListener.b.e((Activity) this.f27b);
                break;
            case 4:
                DeviceAuthDialog deviceAuthDialog = (DeviceAuthDialog) this.f27b;
                i.f(deviceAuthDialog, "this$0");
                deviceAuthDialog.J2();
                break;
            default:
                rw.d.a((rw.d) this.f27b);
                break;
        }
    }
}
