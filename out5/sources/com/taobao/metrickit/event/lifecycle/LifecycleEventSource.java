package com.taobao.metrickit.event.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.taobao.metrickit.context.MetricContext;
import com.taobao.metrickit.context.Switcher;
import com.taobao.metrickit.event.EventSource;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LifecycleEventSource extends EventSource implements Application.ActivityLifecycleCallbacks {
    public static final int ON_ACTIVITY_CREATED = 101;
    public static final int ON_ACTIVITY_DESTROYED = 107;
    public static final int ON_ACTIVITY_PAUSED = 104;
    public static final int ON_ACTIVITY_RESUMED = 103;
    public static final int ON_ACTIVITY_SAVE_INSTANCE_STATE = 106;
    public static final int ON_ACTIVITY_STARTED = 102;
    public static final int ON_ACTIVITY_STOPPED = 105;
    public static final int ON_FRAGMENT_DESTROYED = 213;
    public static final int ON_FRAGMENT_PAUSED = 209;
    public static final int ON_FRAGMENT_PRE_ATTACHED = 201;
    public static final int ON_FRAGMENT_RESUMED = 208;
    public static final int ON_FRAGMENT_VIEW_DESTROYED = 212;
    public static final String PARAM_LIFECYCLE = "lifecycleStage";
    public static final String PARAM_PAGE = "page";
    public static final String PARAM_TIME = "time";
    MetricContext metricContext;

    public LifecycleEventSource(@NonNull Handler handler) {
        super(handler);
        this.metricContext = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyLifecycle(Object obj, int i) {
        HashMap map = new HashMap();
        map.put("page", obj);
        map.put(PARAM_LIFECYCLE, Integer.valueOf(i));
        map.put("time", Long.valueOf(SystemClock.uptimeMillis()));
        dispatchEvent(4, map);
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public int[] dispatchTypes() {
        return new int[]{4};
    }

    @Override // com.taobao.metrickit.event.EventSource
    @NonNull
    public String geTag() {
        return Switcher.SWITCH_LIFECYCLE_EVENT;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        notifyLifecycle(activity, 101);
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).getSupportFragmentManager().U(new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.taobao.metrickit.event.lifecycle.LifecycleEventSource.1
                public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
                    super.onFragmentDestroyed(fragmentManager, fragment);
                    LifecycleEventSource.this.notifyLifecycle(fragment, LifecycleEventSource.ON_FRAGMENT_DESTROYED);
                }

                public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
                    super.onFragmentPaused(fragmentManager, fragment);
                    LifecycleEventSource.this.notifyLifecycle(fragment, LifecycleEventSource.ON_FRAGMENT_PAUSED);
                }

                public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
                    super.onFragmentPreAttached(fragmentManager, fragment, context);
                    LifecycleEventSource.this.notifyLifecycle(fragment, 201);
                }

                public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
                    super.onFragmentResumed(fragmentManager, fragment);
                    LifecycleEventSource.this.notifyLifecycle(fragment, LifecycleEventSource.ON_FRAGMENT_RESUMED);
                }

                public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
                    super.onFragmentViewDestroyed(fragmentManager, fragment);
                    LifecycleEventSource.this.notifyLifecycle(fragment, LifecycleEventSource.ON_FRAGMENT_VIEW_DESTROYED);
                }
            }, true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        notifyLifecycle(activity, 107);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        notifyLifecycle(activity, 104);
        MetricContext metricContext = this.metricContext;
        if (metricContext != null) {
            metricContext.updateCurrPage(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        notifyLifecycle(activity, 103);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        notifyLifecycle(activity, 106);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        notifyLifecycle(activity, 102);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        notifyLifecycle(activity, 105);
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStart(MetricContext metricContext) {
        this.metricContext = metricContext;
        metricContext.getApplication().registerActivityLifecycleCallbacks(this);
    }

    @Override // com.taobao.metrickit.event.EventSource
    public void onStop() {
        MetricContext metricContext = this.metricContext;
        if (metricContext != null) {
            metricContext.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }
}
