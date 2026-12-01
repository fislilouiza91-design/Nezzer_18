package com.aliexpress.app.init.tasks;

import aa0.w0;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.c0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.module.share.service.IShareService;
import com.aliexpress.module.traffic.service.DeepLink;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\n\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitUserGrowthLifeCycleListener;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "application", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "Lkotlin/l;", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", InitSecurityBridge.BLANK_STRING, "needRecordInitCost", "()Z", "hasHandleGdpr", "Z", "hasRequestNewDDL", "launchTaskTrack", InitSecurityBridge.BLANK_STRING, "activityCount", "I", "isFirstActivity", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitUserGrowthLifeCycleListener extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitUserGrowthLifeCycleListener";
    private int activityCount;
    private boolean hasHandleGdpr;
    private boolean hasRequestNewDDL;
    private boolean isFirstActivity;
    private boolean launchTaskTrack;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final List<String> ugLaunchTask = kotlin.collections.r.g(new String[]{"InitUserGrowthLifeCycleListenerCost", "SkyCost", "PoplayerCost", "InitSkyAfterBootCost"});

    /* JADX INFO: renamed from: com.aliexpress.app.init.tasks.InitUserGrowthLifeCycleListener$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-564332737") ? (List) iSurgeon.surgeon$dispatch("-564332737", new Object[]{this}) : InitUserGrowthLifeCycleListener.ugLaunchTask;
        }
    }

    public static final class b implements Application.ActivityLifecycleCallbacks {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public static void a(String str, String str2, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-756740516")) {
                iSurgeon.surgeon$dispatch("-756740516", new Object[]{str, Boolean.valueOf(z), str2});
                return;
            }
            IShareService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShareService.class);
            if (serviceInstance == null) {
                return;
            }
            serviceInstance.navShareCopyUrl(str, z, str2);
        }

        public static kotlin.l b(d61.f.e eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1272046968")) {
                return (kotlin.l) iSurgeon.surgeon$dispatch("-1272046968", new Object[]{eVar});
            }
            Iterator it = new ArrayList(dh0.q.b.a().keySet()).iterator();
            kotlin.jvm.internal.i.e(it, "iterator(...)");
            while (it.hasNext()) {
                String str = (String) it.next();
                if (InitUserGrowthLifeCycleListener.INSTANCE.a().contains(str)) {
                    HashMap map = new HashMap();
                    map.put(PhotoPickerActivity.BIZ_CODE, "launchTask");
                    map.put("sceneCode", str);
                    ke.i.u("AEUGBizTriggerEvent", map);
                }
            }
            return kotlin.l.a;
        }

        public static void c(InitUserGrowthLifeCycleListener initUserGrowthLifeCycleListener) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1701670238")) {
                iSurgeon.surgeon$dispatch("-1701670238", new Object[]{initUserGrowthLifeCycleListener});
            } else {
                vg0.d.i().w();
                initUserGrowthLifeCycleListener.hasHandleGdpr = true;
            }
        }

        public static void d(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1062968578")) {
                iSurgeon.surgeon$dispatch("-1062968578", new Object[]{activity});
            } else {
                com.aliexpress.module.traffic.b.c().g(activity, false, DeepLink.DdlRequestType.NewDDL);
            }
        }

        public static void e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "892394858")) {
                iSurgeon.surgeon$dispatch("892394858", new Object[0]);
            } else {
                d61.e.b().b(new w0(2));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            String stringExtra;
            Uri data;
            Looper looperMyLooper;
            InitUserGrowthLifeCycleListener initUserGrowthLifeCycleListener = InitUserGrowthLifeCycleListener.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-937155843")) {
                iSurgeon.surgeon$dispatch("-937155843", new Object[]{this, activity, bundle});
                return;
            }
            kotlin.jvm.internal.i.f(activity, "activity");
            try {
                if (!initUserGrowthLifeCycleListener.hasHandleGdpr && (looperMyLooper = Looper.myLooper()) != null) {
                    new Handler(looperMyLooper).postDelayed(new c0(initUserGrowthLifeCycleListener, 1), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
                }
                AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
                com.aliexpress.module.launcher.monitor.d.a.a.getClass();
                boolean z = activity instanceof MainActivity;
                if (!android.taobao.windvane.connect.b.b && !initUserGrowthLifeCycleListener.hasRequestNewDDL) {
                    initUserGrowthLifeCycleListener.hasRequestNewDDL = true;
                    AeTaggedTask.Companion.a().postDelayed(new com.alibaba.aliexpress.featuremanager.l(activity, 3), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
                }
                Intent intent = activity.getIntent();
                if (intent == null || (data = intent.getData()) == null || (stringExtra = data.toString()) == null) {
                    Intent intent2 = activity.getIntent();
                    stringExtra = intent2 != null ? intent2.getStringExtra(DialogData.ActionBtn.ACTION_URL) : null;
                }
                if (!TextUtils.isEmpty(stringExtra)) {
                    com.aliexpress.module.navigation.l.q().A(activity, activity.getIntent());
                }
                eu0.h.a(activity, System.currentTimeMillis(), z);
                if (initUserGrowthLifeCycleListener.launchTaskTrack) {
                    initUserGrowthLifeCycleListener.launchTaskTrack = false;
                    new Handler(Looper.getMainLooper()).postDelayed(new x(0), 10000L);
                }
            } catch (Throwable th) {
                HashMap map = new HashMap();
                map.put("errorMsg", String.valueOf(th.getMessage()));
                ke.i.u("init_dispatch_tracker_error", map);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-406018970")) {
                iSurgeon.surgeon$dispatch("-406018970", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1012388673")) {
                iSurgeon.surgeon$dispatch("1012388673", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            String stringExtra;
            InitUserGrowthLifeCycleListener initUserGrowthLifeCycleListener = InitUserGrowthLifeCycleListener.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "930776168")) {
                iSurgeon.surgeon$dispatch("930776168", new Object[]{this, activity});
                return;
            }
            kotlin.jvm.internal.i.f(activity, "activity");
            try {
                if (initUserGrowthLifeCycleListener.activityCount == 1) {
                    long j = initUserGrowthLifeCycleListener.isFirstActivity ? 2000L : 1000L;
                    String simpleName = activity.getClass().getSimpleName();
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        return;
                    }
                    boolean booleanExtra = intent.getBooleanExtra("fromTraffic", false);
                    Uri data = intent.getData();
                    if (data == null || (stringExtra = data.toString()) == null) {
                        stringExtra = intent.getStringExtra(DialogData.ActionBtn.ACTION_URL);
                    }
                    new Handler(Looper.getMainLooper()).postDelayed(new com.aliexpress.android.aesearch.srp.share.viewmodel.d(simpleName, booleanExtra, stringExtra), j);
                    initUserGrowthLifeCycleListener.isFirstActivity = false;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-881343980")) {
                iSurgeon.surgeon$dispatch("-881343980", new Object[]{this, activity, bundle});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
                kotlin.jvm.internal.i.f(bundle, "outState");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "116520190")) {
                iSurgeon.surgeon$dispatch("116520190", new Object[]{this, activity});
                return;
            }
            kotlin.jvm.internal.i.f(activity, "activity");
            InitUserGrowthLifeCycleListener.this.activityCount++;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-92311246")) {
                iSurgeon.surgeon$dispatch("-92311246", new Object[]{this, activity});
                return;
            }
            kotlin.jvm.internal.i.f(activity, "activity");
            InitUserGrowthLifeCycleListener.this.activityCount--;
        }
    }

    public InitUserGrowthLifeCycleListener() {
        super(TAG);
        this.launchTaskTrack = true;
        this.isFirstActivity = true;
    }

    public boolean needRecordInitCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885669846")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-885669846", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onExcute(@Nullable Application application, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1805862921")) {
            iSurgeon.surgeon$dispatch("1805862921", new Object[]{this, application, params});
        } else if (application != null) {
            application.registerActivityLifecycleCallbacks(new b());
        }
    }
}
