package com.alibaba.motu.tbrest;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import fl.e;
import fl.g;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BackgroundLauncher implements Serializable {
    private static volatile boolean init = false;

    public static class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14792a;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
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
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            this.f14792a++;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            int i12 = this.f14792a - 1;
            this.f14792a = i12;
            if (i12 == 0) {
                fl.a aVar = g.f52884a;
                aVar.getClass();
                fl.a.f52863g.execute(new e(aVar));
            }
        }
    }

    public void init(Application application, HashMap<String, Object> map) {
        if (init) {
            return;
        }
        init = true;
        a aVar = new a();
        aVar.f14792a = 0;
        application.registerActivityLifecycleCallbacks(aVar);
    }
}
