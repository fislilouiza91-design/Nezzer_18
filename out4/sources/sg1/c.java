package sg1;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.alibaba.aliexpresshd.push.automaticallyopen.AutomaticallyOpenManager;
import com.facebook.p;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        kotlin.jvm.internal.i.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        kotlin.jvm.internal.i.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        kotlin.jvm.internal.i.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        kotlin.jvm.internal.i.f(activity, "activity");
        try {
            p.d().execute(new com.aliexpress.module.launcher.biz.task.g(2));
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        kotlin.jvm.internal.i.f(activity, "activity");
        kotlin.jvm.internal.i.f(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        kotlin.jvm.internal.i.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        kotlin.jvm.internal.i.f(activity, "activity");
        try {
            if (kotlin.jvm.internal.i.a(d.d, Boolean.TRUE) && kotlin.jvm.internal.i.a(activity.getLocalClassName(), "com.android.billingclient.api.ProxyBillingActivity")) {
                final int i = 0;
                p.d().execute(new Runnable() { // from class: sg1.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        g gVar;
                        Class<?> clsB;
                        switch (i) {
                            case 0:
                                Context contextA = p.a();
                                g gVar2 = g.a;
                                ArrayList<String> arrayListF = g.f(contextA, d.h);
                                if (arrayListF.isEmpty()) {
                                    Object obj = d.h;
                                    if (dh1.a.b(g.class)) {
                                        arrayListF = null;
                                    } else {
                                        try {
                                            arrayListF = (obj != null && (clsB = (gVar = g.a).b(contextA, "com.android.vending.billing.IInAppBillingService")) != null && gVar.c(clsB, "getPurchaseHistory") != null) ? gVar.a(gVar.d(contextA, obj)) : new ArrayList<>();
                                        } catch (Throwable th) {
                                            dh1.a.a(g.class, th);
                                            arrayListF = null;
                                        }
                                    }
                                }
                                d.a(d.a, contextA, arrayListF, false);
                                break;
                            default:
                                AutomaticallyOpenManager.d();
                                break;
                        }
                    }
                });
            }
        } catch (Exception unused) {
        }
    }
}
