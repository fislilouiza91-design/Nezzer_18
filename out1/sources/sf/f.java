package sf;

import aj1.j;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.h0;
import androidx.p004work.WorkRequest;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.util.sensitivity.PermissionInfoCollector;
import com.alibaba.aliexpresshd.util.sensitivity.UserActionCollector;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.push.service.INotificationService;
import java.util.HashMap;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Application.ActivityLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f15812a;

    public f(Application application) {
        this.f15812a = application;
    }

    public static void a(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-104640819")) {
            iSurgeon.surgeon$dispatch("-104640819", new Object[]{application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "$context");
        INotificationService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class);
        if (serviceInstance == null) {
            return;
        }
        serviceInstance.updatePushPermissionStatus(application);
    }

    public static void b(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967029672")) {
            iSurgeon.surgeon$dispatch("-1967029672", new Object[]{application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "$context");
        INotificationService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(INotificationService.class);
        if (serviceInstance == null) {
            return;
        }
        serviceInstance.updatePushPermissionStatus(application);
    }

    public static Result c(d61.f.e eVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681816921")) {
            return (Result) iSurgeon.surgeon$dispatch("-1681816921", new Object[]{eVar});
        }
        try {
            b.a();
            i iVar = i.f15815a;
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            kotlin.jvm.internal.i.e(aEApp, "getContext()");
            i.c(aEApp);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        return Result.box-impl(obj);
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758347004")) {
            iSurgeon.surgeon$dispatch("758347004", new Object[0]);
        } else {
            d61.e.b().b(new e());
        }
    }

    public static Result e(d61.f.e eVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412125")) {
            return (Result) iSurgeon.surgeon$dispatch("-412125", new Object[]{eVar});
        }
        try {
            obj = Result.constructor-impl(PermissionInfoCollector.f8833e.a().a());
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, th3.getMessage());
            j.d("Page_Push", "collectAliExpressPermissionInfo_Error", map);
        }
        return Result.box-impl(obj);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165635830")) {
            iSurgeon.surgeon$dispatch("165635830", new Object[]{this, activity, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        com.aliexpress.service.utils.l.a("PushInitManager", kotlin.jvm.internal.i.l(activity.getClass().getName(), "onActivityCreated,activity:"), new Object[0]);
        if (activity.getClass().getName().equals("com.alibaba.aliexpresshd.push.NotificationSettingActivity")) {
            UserActionCollector.f8841a.a().c();
        }
        if (i.f15816b) {
            i.f15816b = false;
            i.f15817c.postDelayed(new com.aliexpress.android.aeflash.utils.f(this.f15812a, 6), 2000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030673587")) {
            iSurgeon.surgeon$dispatch("-1030673587", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        com.aliexpress.service.utils.l.a("PushInitManager", kotlin.jvm.internal.i.l(activity.getClass().getName(), "onActivityDestroyed,activity:"), new Object[0]);
        if (activity.getClass().getName().equals("com.alibaba.aliexpresshd.push.NotificationSettingActivity")) {
            d61.e.b().b(new h0());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-366473798")) {
            iSurgeon.surgeon$dispatch("-366473798", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1135712527")) {
            iSurgeon.surgeon$dispatch("1135712527", new Object[]{this, activity});
            return;
        }
        kotlin.jvm.internal.i.f(activity, "activity");
        com.aliexpress.service.utils.l.a("PushInitManager", kotlin.jvm.internal.i.l(activity.getClass().getName(), "onActivityResumed,activity:"), new Object[0]);
        Handler handler = i.f15817c;
        handler.postDelayed(new d(), WorkRequest.MIN_BACKOFF_MILLIS);
        if (i.f15816b) {
            i.f15816b = false;
            handler.postDelayed(new com.alibaba.global.payment.ui.viewmodel.l(this.f15812a, 6), 2000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212673229")) {
            iSurgeon.surgeon$dispatch("212673229", new Object[]{this, activity, bundle});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
            kotlin.jvm.internal.i.f(bundle, "outState");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321456549")) {
            iSurgeon.surgeon$dispatch("321456549", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "112625113")) {
            iSurgeon.surgeon$dispatch("112625113", new Object[]{this, activity});
        } else {
            kotlin.jvm.internal.i.f(activity, "activity");
        }
    }
}
