package yq1;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.aliexpress.app.AEApp;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static b f;
    public AEApp a;
    public ActivityManager b;
    public volatile g c;
    public final a d = new a();
    public final ComponentCallbacks2C0148b e = new ComponentCallbacks2C0148b();

    public static ActivityManager a(b bVar, AEApp aEApp) {
        try {
            if (bVar.b == null) {
                bVar.b = (ActivityManager) aEApp.getSystemService("activity");
            }
        } catch (Throwable unused) {
        }
        return bVar.b;
    }

    /* JADX INFO: renamed from: yq1.b$b, reason: collision with other inner class name */
    public class ComponentCallbacks2C0148b implements ComponentCallbacks2 {
        public ComponentCallbacks2C0148b() {
        }

        @Override // android.content.ComponentCallbacks2
        @TargetApi(14)
        public final void onTrimMemory(int i) {
            if (i == 20) {
                b bVar = b.this;
                if (b.a(bVar, bVar.a) == null) {
                    return;
                }
                b bVar2 = b.this;
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = b.a(bVar2, bVar2.a).getRunningAppProcesses();
                if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(0);
                    if (runningAppProcessInfo.uid == b.this.a.getApplicationInfo().uid && runningAppProcessInfo.importance == 100) {
                        return;
                    }
                }
                b bVar3 = b.this;
                bVar3.a.registerActivityLifecycleCallbacks(bVar3.d);
                b bVar4 = b.this;
                if (bVar4.c != null) {
                    Iterator it = bVar4.c.a.iterator();
                    while (it.hasNext()) {
                        ((kr1.c) it.next()).e();
                    }
                }
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
        }
    }

    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            b.this.a.unregisterActivityLifecycleCallbacks(this);
            b bVar = b.this;
            if (bVar.c != null) {
                g gVar = bVar.c;
                gVar.getClass();
                f fVar = new f(gVar);
                ar1.a aVar = (ar1.a) kr1.a.a(ar1.a.class);
                if (aVar != null) {
                    aVar.execute(fVar);
                } else {
                    new Thread(new kr1.d(fVar)).start();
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
        public final void onActivityStarted(Activity activity) {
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
}
