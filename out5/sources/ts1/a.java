package ts1;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.aliexpress.android.globalhouyiadapter.i;
import java.util.Calendar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ e a;

    public a(e eVar) {
        this.a = eVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        f fVar = this.a.a;
        com.twitter.sdk.android.core.h hVarB = fVar.c.b();
        fVar.b.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (hVarB != null) {
            f.a aVar = fVar.a;
            synchronized (aVar) {
                long j = aVar.b;
                boolean z = false;
                boolean z2 = jCurrentTimeMillis - j > 21600000;
                Calendar calendar = aVar.c;
                calendar.setTimeInMillis(jCurrentTimeMillis);
                int i = calendar.get(6);
                int i2 = calendar.get(1);
                calendar.setTimeInMillis(j);
                int i3 = calendar.get(6);
                int i4 = calendar.get(1);
                if (i == i3 && i2 == i4) {
                    z = true;
                }
                if (aVar.a || (!z2 && z)) {
                    return;
                }
                aVar.a = true;
                fVar.d.submit((Runnable) new i(fVar, 6));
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
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
