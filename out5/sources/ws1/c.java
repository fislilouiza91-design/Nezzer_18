package ws1;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.uc.crashsdk.JNIBridge;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    public boolean a;
    public boolean b;

    public final void a(int i) {
        if (e.u0()) {
            l7.a.d("[LifeCycle] ignore state change while crashing");
            return;
        }
        boolean z = true;
        boolean z2 = 1 == i;
        if (!z2) {
            Iterator<Map.Entry<Activity, Integer>> it = b.c0.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = z2;
                    break;
                }
                Integer value = it.next().getValue();
                if (value != null && value.intValue() == 1) {
                    break;
                }
            }
        } else {
            z = z2;
            break;
        }
        if (this.a != z) {
            b.u(z);
            this.a = z;
        }
        boolean zIsEmpty = b.c0.isEmpty();
        if (this.b != zIsEmpty) {
            if (zIsEmpty) {
                b.B();
            }
            this.b = zIsEmpty;
        }
    }

    public final void b(int i, Activity activity) {
        String str;
        if (1 == i) {
            b.d0 = activity.getComponentName().flattenToShortString();
        } else {
            b.d0 = "";
        }
        if (b.s && (str = b.d0) != null) {
            JNIBridge.set(129, str);
        }
        if (g.a.mAutoDetectLifeCycle) {
            WeakHashMap<Activity, Integer> weakHashMap = b.c0;
            synchronized (weakHashMap) {
                weakHashMap.put(activity, Integer.valueOf(i));
                a(i);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        b(2, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (g.a.mAutoDetectLifeCycle) {
            WeakHashMap<Activity, Integer> weakHashMap = b.c0;
            synchronized (weakHashMap) {
                weakHashMap.remove(activity);
                a(2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        b(2, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        b(1, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(1, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        b(2, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
