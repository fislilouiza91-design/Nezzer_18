package g7;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.google.android.gms.cloudmessaging.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f13580c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f13582b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i10 = this.f13581a + 1;
        this.f13581a = i10;
        if (1 == i10) {
            c cVar = c.e.f13577a;
            if (cVar.f13547c != null) {
                cVar.f13547c.b(cVar.f13547c.f13707s);
            }
            b bVar = this.f13582b;
            if (b.c()) {
                return;
            }
            l7.b.f14582b.postDelayed(new j(bVar, 1), 5000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i10 = this.f13581a - 1;
        this.f13581a = i10;
        if (i10 == 0) {
            c cVar = c.e.f13577a;
            if (cVar.f13547c != null) {
                cVar.f13547c.b(0L);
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
