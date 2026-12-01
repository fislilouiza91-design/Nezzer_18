package com.taobao.android.tcrash.extra;

import android.app.Activity;
import android.app.Application;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.log.Logger;
import com.taobao.android.tcrash.utils.Md5Utils;
import com.taobao.android.tcrash.utils.ObjectInvoker;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ActivityResExtra implements JvmUncaughtCrashListener {
    private final AppLife appLife;

    public static class AppLife implements Application.ActivityLifecycleCallbacks {
        private WeakReference<Activity> topActivity;

        private AppLife() {
            this.topActivity = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            this.topActivity = new WeakReference<>(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
        }
    }

    public ActivityResExtra(TCrashEnv tCrashEnv) {
        AppLife appLife = new AppLife();
        this.appLife = appLife;
        tCrashEnv.context().registerActivityLifecycleCallbacks(appLife);
    }

    private String getAssetPaths(AssetManager assetManager) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Object obj : (Object[]) ObjectInvoker.wrap(assetManager).invoke("getApkAssets", new Object[0]).toObject()) {
                if (obj != null) {
                    String str = (String) ObjectInvoker.wrap(obj).invoke("getAssetPath", new Object[0]).toObject();
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            sb.append(str);
                            sb.append("=");
                            sb.append(Md5Utils.md5(new File(str)));
                            sb.append(" ");
                        } catch (Throwable th) {
                            Logger.printThrowable(th);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            Logger.printThrowable(th2);
        }
        return sb.toString();
    }

    private String getCookieNames(AssetManager assetManager) {
        StringBuilder sb = new StringBuilder();
        try {
            ObjectInvoker objectInvokerWrap = ObjectInvoker.wrap(assetManager);
            int iIntValue = ((Integer) objectInvokerWrap.invoke("getStringBlockCount", new Object[0]).toObject()).intValue();
            int i = 0;
            while (i < iIntValue) {
                i++;
                String str = (String) objectInvokerWrap.invoke("getCookieName", Integer.valueOf(i)).toObject();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        sb.append(str);
                        sb.append("=");
                        sb.append(Md5Utils.md5(new File(str)));
                        sb.append(" ");
                    } catch (Throwable th) {
                        Logger.printThrowable(th);
                    }
                }
            }
        } catch (Throwable th2) {
            Logger.printThrowable(th2);
        }
        return sb.toString();
    }

    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    @Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th) {
        WeakReference weakReference;
        Activity activity;
        if (!(th instanceof Resources.NotFoundException) || (weakReference = this.appLife.topActivity) == null || (activity = (Activity) weakReference.get()) == null) {
            return null;
        }
        Resources resources = activity.getResources();
        int i = Build.VERSION.SDK_INT;
        ObjectInvoker objectInvokerWrap = ObjectInvoker.wrap(resources);
        if (i >= 24) {
            objectInvokerWrap = objectInvokerWrap.get("mResourcesImpl");
        }
        AssetManager assetManager = (AssetManager) objectInvokerWrap.get("mAssets").toObject();
        HashMap mapB = k.b("act_res", i > 27 ? getAssetPaths(assetManager) : getCookieNames(assetManager));
        mapB.put("act_name", activity.getClass().getName());
        return mapB;
    }
}
