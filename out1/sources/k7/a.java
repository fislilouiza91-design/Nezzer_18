package k7;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.ViewGroup;
import k7.b.C0150b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f14368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f14369b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.f14368a < 2) {
            b bVar = this.f14369b;
            if (bVar.f14376g == null) {
                if (!bVar.f14386q) {
                    if (activity != null) {
                        try {
                            ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
                            bVar.f14383n = viewGroup;
                            if (viewGroup != null) {
                                b.a aVar = new b.a(activity);
                                aVar.setEGLConfigChooser(8, 8, 8, 8, 0, 0);
                                aVar.setRenderer(bVar.new C0150b());
                                bVar.f14384o = aVar;
                                aVar.setAlpha(0.0f);
                                bVar.f14383n.addView(bVar.f14384o, new ViewGroup.LayoutParams(1, 1));
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                }
                this.f14368a = (short) (this.f14368a + 1);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (this.f14368a == 2) {
            b bVar = this.f14369b;
            if (bVar.f14384o != null) {
                bVar.f14384o = null;
                bVar.f14383n = null;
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
