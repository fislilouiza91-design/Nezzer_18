package com.aliexpress.app.init.tasks;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.module_shipping_address_service.IShippingAddressService;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J/\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitAddressPreload;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Lkotlin/l;", "checkShipToConsistency", "Landroid/app/Application;", "app", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitAddressPreload extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitAddressPreload";

    public static final class b implements Application.ActivityLifecycleCallbacks {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-493606477")) {
                iSurgeon.surgeon$dispatch("-493606477", new Object[]{this, activity, bundle});
                return;
            }
            kotlin.jvm.internal.i.f(activity, "activity");
            if (j61.a.b().k()) {
                String name = activity.getClass().getName();
                if ((activity instanceof FragmentActivity) && name.equals(AIProductDetailActivity.class.getName())) {
                    k40.b.a.b((FragmentActivity) activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1208990992")) {
                iSurgeon.surgeon$dispatch("-1208990992", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1444294409")) {
                iSurgeon.surgeon$dispatch("-1444294409", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2083011954")) {
                iSurgeon.surgeon$dispatch("2083011954", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-793813686")) {
                iSurgeon.surgeon$dispatch("-793813686", new Object[]{this, activity, bundle});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
                kotlin.jvm.internal.i.f(bundle, "outState");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1268755976")) {
                iSurgeon.surgeon$dispatch("1268755976", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1059924540")) {
                iSurgeon.surgeon$dispatch("1059924540", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }
    }

    public InitAddressPreload() {
        super(TAG);
    }

    private final void checkShipToConsistency() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1280264356")) {
            iSurgeon.surgeon$dispatch("1280264356", new Object[]{this});
            return;
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        kotlin.jvm.internal.i.d(baseInitApplication, "null cannot be cast to non-null type com.aliexpress.service.app.BaseApplication");
        baseInitApplication.registerActivityLifecycleCallbacks(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448684597")) {
            iSurgeon.surgeon$dispatch("-448684597", new Object[0]);
            return;
        }
        IShippingAddressService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShippingAddressService.class);
        if (serviceInstance != null) {
            serviceInstance.initFormSwitchSolution();
        }
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1557678300")) {
            iSurgeon.surgeon$dispatch("1557678300", new Object[]{this, app, params});
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new ca0.a(i), 5000L);
            checkShipToConsistency();
        }
    }
}
