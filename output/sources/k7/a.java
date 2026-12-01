package k7;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.ViewGroup;
import k7.b.C0676b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f57566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f57567b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.f57566a < 2) {
            b bVar = this.f57567b;
            if (bVar.f57574g == null) {
                if (!bVar.f57584q) {
                    if (activity != null) {
                        try {
                            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
                            bVar.f57581n = viewGroup;
                            if (viewGroup != null) {
                                b.a aVar = new b.a(activity);
                                aVar.setEGLConfigChooser(8, 8, 8, 8, 0, 0);
                                aVar.setRenderer(bVar.new C0676b());
                                bVar.f57582o = aVar;
                                aVar.setAlpha(0.0f);
                                bVar.f57581n.addView(bVar.f57582o, new ViewGroup.LayoutParams(1, 1));
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                }
                this.f57566a = (short) (this.f57566a + 1);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (this.f57566a == 2) {
            b bVar = this.f57567b;
            if (bVar.f57582o != null) {
                bVar.f57582o = null;
                bVar.f57581n = null;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
