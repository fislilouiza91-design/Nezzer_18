package a5;

import android.app.Activity;
import com.aliexpress.module.launcher.biz.task.InitUserGrowthLifeCycleListener;
import com.facebook.login.DeviceAuthDialog;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f107b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f106a = i12;
        this.f107b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f106a) {
            case 0:
                d.b((d) this.f107b);
                break;
            case 1:
                ((b30.a) this.f107b).i();
                break;
            case 2:
                ((da.a) this.f107b).b();
                break;
            case 3:
                InitUserGrowthLifeCycleListener.b.e((Activity) this.f107b);
                break;
            case 4:
                DeviceAuthDialog this$0 = (DeviceAuthDialog) this.f107b;
                i.f(this$0, "this$0");
                this$0.J2();
                break;
            default:
                rw.d.a((rw.d) this.f107b);
                break;
        }
    }
}
