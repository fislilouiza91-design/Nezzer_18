package g7;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.gms.cloudmessaging.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f53567c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f53569b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i12 = this.f53568a + 1;
        this.f53568a = i12;
        if (1 == i12) {
            c cVar = c.e.f53564a;
            if (cVar.f53534c != null) {
                cVar.f53534c.b(cVar.f53534c.f54443s);
            }
            b bVar = this.f53569b;
            if (b.c()) {
                return;
            }
            l7.b.f60595b.postDelayed(new j(bVar, 1), 5000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i12 = this.f53568a - 1;
        this.f53568a = i12;
        if (i12 == 0) {
            c cVar = c.e.f53564a;
            if (cVar.f53534c != null) {
                cVar.f53534c.b(0L);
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
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
