package com.aliexpress.app.init.tasks;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.app.BaseApplication;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitDownloadFontTask;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "application", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitDownloadFontTask extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitDownloadFontTask";

    public static final class b implements Application.ActivityLifecycleCallbacks {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Application a;
        public final /* synthetic */ Handler b;

        public b(Application application, Handler handler) {
            this.a = application;
            this.b = handler;
        }

        public static void a(Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1103192655")) {
                iSurgeon.surgeon$dispatch("-1103192655", new Object[]{application});
            } else {
                v7.a.c.getClass();
                v7.a.a.a(application);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "808212477")) {
                iSurgeon.surgeon$dispatch("808212477", new Object[]{this, activity, bundle});
                return;
            }
            kotlin.jvm.internal.i.f(activity, "activity");
            Application application = this.a;
            application.unregisterActivityLifecycleCallbacks(this);
            this.b.postDelayed(new com.alibaba.aliexpresshd.home.ui.h(application, 1), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1897910118")) {
                iSurgeon.surgeon$dispatch("1897910118", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1087146049")) {
                iSurgeon.surgeon$dispatch("1087146049", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1046712472")) {
                iSurgeon.surgeon$dispatch("-1046712472", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "578926356")) {
                iSurgeon.surgeon$dispatch("578926356", new Object[]{this, activity, bundle});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
                kotlin.jvm.internal.i.f(bundle, "outState");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1860968450")) {
                iSurgeon.surgeon$dispatch("-1860968450", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2069799886")) {
                iSurgeon.surgeon$dispatch("-2069799886", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }
    }

    public InitDownloadFontTask() {
        super(TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$0(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329248915")) {
            iSurgeon.surgeon$dispatch("-1329248915", new Object[]{application});
        } else {
            v7.a.c.getClass();
            v7.a.a.a(application);
        }
    }

    public void onExcute(@Nullable Application application, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-884103275")) {
            iSurgeon.surgeon$dispatch("-884103275", new Object[]{this, application, params});
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        if (BaseApplication.hasOpenActivity()) {
            handler.postDelayed(new com.alibaba.aliexpresshd.home.ui.g(application, 1), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
        } else if (application != null) {
            application.registerActivityLifecycleCallbacks(new b(application, handler));
        }
    }
}
