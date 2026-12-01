package android.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aliexpress.turtle.base.pojo.AopStrategy;
import com.aliexpress.turtle.base.pojo.InstrumentationStrategy;
import java.util.Objects;
import q71.f;
import s71.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class InstrumentationProxy extends Instrumentation {
    private static final String TAG = "InstrumentationProxy";
    private Instrumentation mTarget;
    private boolean DEBUG = false;
    private long applicationInitTime = -1;
    private long applicationAttachContextStartTime = -1;
    private long applicationAttachContextEndTime = -1;
    private Handler mMainHandler = new Handler(Looper.getMainLooper());

    public InstrumentationProxy(Instrumentation instrumentation) {
        this.mTarget = instrumentation;
    }

    private boolean ignoreSysException() {
        InstrumentationStrategy instrumentationStrategy;
        Boolean bool;
        try {
            AopStrategy aopStrategyA = f.f().a();
            if (aopStrategyA == null || !aopStrategyA.isEnabled() || (instrumentationStrategy = aopStrategyA.instrumentationStrategy) == null || !instrumentationStrategy.isEnabled() || (bool = instrumentationStrategy.ignoreSysExcep) == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean needCatch(Activity activity, String str) {
        AopStrategy aopStrategyA;
        InstrumentationStrategy instrumentationStrategy;
        if (activity == null) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (aopStrategyA = f.f().a()) == null || !aopStrategyA.isEnabled() || (instrumentationStrategy = aopStrategyA.instrumentationStrategy) == null || !instrumentationStrategy.isEnabled()) {
                return false;
            }
            if (instrumentationStrategy.isFixAll()) {
                return true;
            }
            InstrumentationStrategy.ActivityItem activityItem = instrumentationStrategy.getActivityItem(activity.getClass().getName());
            if (activityItem != null && activityItem.containMethod(str)) {
                return true;
            }
            InstrumentationStrategy.ActivityItem activityItem2 = instrumentationStrategy.getActivityItem("*");
            return activityItem2 != null && activityItem2.containMethod(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle) {
        b.b().getClass();
        b.f(activity);
        if (needCatch(activity, "callActivityOnCreate")) {
            try {
                super.callActivityOnCreate(activity, bundle);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnCreate(activity, bundle);
        }
        if (this.DEBUG) {
            activity.toString();
        }
        b.b().getClass();
        b.e(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnDestroy(Activity activity) {
        if (needCatch(activity, "callActivityOnDestroy")) {
            try {
                super.callActivityOnDestroy(activity);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnDestroy(activity);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnNewIntent(Activity activity, Intent intent) {
        if (needCatch(activity, "callActivityOnNewIntent")) {
            try {
                super.callActivityOnNewIntent(activity, intent);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnNewIntent(activity, intent);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPause(Activity activity) {
        if (needCatch(activity, "callActivityOnPause")) {
            try {
                super.callActivityOnPause(activity);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnPause(activity);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle) {
        if (needCatch(activity, "callActivityOnPostCreate")) {
            try {
                super.callActivityOnPostCreate(activity, bundle);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnPostCreate(activity, bundle);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestart(Activity activity) {
        if (needCatch(activity, "callActivityOnRestart")) {
            try {
                super.callActivityOnRestart(activity);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnRestart(activity);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle) {
        if (needCatch(activity, "callActivityOnRestoreInstanceState")) {
            try {
                super.callActivityOnRestoreInstanceState(activity, bundle);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnRestoreInstanceState(activity, bundle);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnResume(Activity activity) {
        b.b().getClass();
        b.k(activity);
        if (needCatch(activity, "callActivityOnResume")) {
            try {
                super.callActivityOnResume(activity);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnResume(activity);
        }
        if (this.DEBUG) {
            activity.toString();
        }
        b.b().getClass();
        b.j(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle) {
        if (needCatch(activity, "callActivityOnSaveInstanceState")) {
            try {
                super.callActivityOnSaveInstanceState(activity, bundle);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStart(Activity activity) {
        b.b().getClass();
        b.n(activity);
        if (needCatch(activity, "callActivityOnStart")) {
            try {
                super.callActivityOnStart(activity);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnStart(activity);
        }
        if (this.DEBUG) {
            activity.toString();
        }
        b.b().getClass();
        b.m(activity);
    }

    @Override // android.app.Instrumentation
    public void callActivityOnStop(Activity activity) {
        if (needCatch(activity, "callActivityOnStop")) {
            try {
                super.callActivityOnStop(activity);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnStop(activity);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnUserLeaving(Activity activity) {
        if (needCatch(activity, "callActivityOnUserLeaving")) {
            try {
                super.callActivityOnUserLeaving(activity);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnUserLeaving(activity);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        b bVarB = b.b();
        long jUptimeMillis = SystemClock.uptimeMillis();
        bVarB.getClass();
        b.u(jUptimeMillis);
        super.callApplicationOnCreate(application);
        if (this.DEBUG) {
            Objects.toString(application);
        }
        b bVarB2 = b.b();
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        bVarB2.getClass();
        b.t(jUptimeMillis2);
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(Class<?> cls, Context context, IBinder iBinder, Application application, Intent intent, ActivityInfo activityInfo, CharSequence charSequence, Activity activity, String str, Object obj) throws IllegalAccessException, InstantiationException {
        Activity activityNewActivity = super.newActivity(cls, context, iBinder, application, intent, activityInfo, charSequence, activity, str, obj);
        b.b().getClass();
        b.d(activityNewActivity);
        if (this.DEBUG) {
            activityNewActivity.toString();
        }
        return activityNewActivity;
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.applicationInitTime = jUptimeMillis;
        this.applicationAttachContextStartTime = jUptimeMillis;
        Application applicationNewApplication = super.newApplication(classLoader, str, context);
        this.applicationAttachContextEndTime = SystemClock.uptimeMillis();
        this.mMainHandler.post(new Runnable() { // from class: android.app.InstrumentationProxy.1
            @Override // java.lang.Runnable
            public void run() {
                b bVarB = b.b();
                long j12 = InstrumentationProxy.this.applicationInitTime;
                bVarB.getClass();
                b.s(j12);
                b bVarB2 = b.b();
                long j13 = InstrumentationProxy.this.applicationAttachContextStartTime;
                bVarB2.getClass();
                b.r(j13);
                b bVarB3 = b.b();
                long j14 = InstrumentationProxy.this.applicationAttachContextEndTime;
                bVarB3.getClass();
                b.q(j14);
            }
        });
        if (this.DEBUG) {
            Objects.toString(applicationNewApplication);
        }
        return applicationNewApplication;
    }

    @Override // android.app.Instrumentation
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Instrumentation
    public boolean onException(Object obj, Throwable th2) {
        if (this.DEBUG) {
            Objects.toString(obj);
            th2.toString();
        }
        if (ignoreSysException()) {
            return true;
        }
        return super.onException(obj, th2);
    }

    @Override // android.app.Instrumentation
    public Activity newActivity(ClassLoader classLoader, String str, Intent intent) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Activity activityNewActivity = super.newActivity(classLoader, str, intent);
        b.b().getClass();
        b.d(activityNewActivity);
        if (this.DEBUG) {
            activityNewActivity.toString();
        }
        return activityNewActivity;
    }

    @Override // android.app.Instrumentation
    public void callActivityOnPostCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        if (needCatch(activity, "callActivityOnPostCreate")) {
            try {
                super.callActivityOnPostCreate(activity, bundle, persistableBundle);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnPostCreate(activity, bundle, persistableBundle);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnRestoreInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        if (needCatch(activity, "callActivityOnRestoreInstanceState")) {
            try {
                super.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnRestoreInstanceState(activity, bundle, persistableBundle);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnSaveInstanceState(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        if (needCatch(activity, "callActivityOnSaveInstanceState")) {
            try {
                super.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnSaveInstanceState(activity, bundle, persistableBundle);
        }
        if (this.DEBUG) {
            Objects.toString(activity);
        }
    }

    @Override // android.app.Instrumentation
    public void callActivityOnCreate(Activity activity, Bundle bundle, PersistableBundle persistableBundle) {
        b.b().getClass();
        b.f(activity);
        if (needCatch(activity, "callActivityOnCreate")) {
            try {
                super.callActivityOnCreate(activity, bundle, persistableBundle);
            } catch (Throwable th2) {
                if (this.DEBUG) {
                    th2.toString();
                }
            }
        } else {
            super.callActivityOnCreate(activity, bundle, persistableBundle);
        }
        if (this.DEBUG) {
            activity.toString();
        }
        b.b().getClass();
        b.e(activity);
    }
}
