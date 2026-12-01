package com.aliexpress.app.init.tasks;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.app.BaseApplication;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJA\u0010\u0017\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042&\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012j\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u0001`\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitDaiTask;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "application", "Lkotlin/l;", "initDAI", "(Landroid/app/Application;)V", "initWithAB", "initAIModuleAsync", "Landroid/content/Context;", "newContext", "loadLibrary", "(Landroid/app/Application;Landroid/content/Context;)V", "loadLibraryImpl", "(Landroid/content/Context;)V", "runInitAIModule", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInitDaiTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitDaiTask.kt\ncom/aliexpress/app/init/tasks/InitDaiTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,249:1\n1#2:250\n*E\n"})
public final class InitDaiTask extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitDaiTask";

    public static final class b implements Application.ActivityLifecycleCallbacks {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Application a;
        public final /* synthetic */ Handler b;
        public final /* synthetic */ InitDaiTask c;

        public b(Application application, Handler handler, InitDaiTask initDaiTask) {
            this.a = application;
            this.b = handler;
            this.c = initDaiTask;
        }

        public static void a(InitDaiTask initDaiTask, Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "303354491")) {
                iSurgeon.surgeon$dispatch("303354491", new Object[]{initDaiTask, application});
            } else {
                initDaiTask.initDAI(application);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1611590866")) {
                iSurgeon.surgeon$dispatch("-1611590866", new Object[]{this, activity, bundle});
                return;
            }
            kotlin.jvm.internal.i.f(activity, "activity");
            Application application = this.a;
            application.unregisterActivityLifecycleCallbacks(this);
            this.b.postDelayed(new com.aliexpress.app.init.tasks.b(this.c, application, i), 5000L);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-373315563")) {
                iSurgeon.surgeon$dispatch("-373315563", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2054161906")) {
                iSurgeon.surgeon$dispatch("2054161906", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1133991977")) {
                iSurgeon.surgeon$dispatch("-1133991977", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1000270085")) {
                iSurgeon.surgeon$dispatch("1000270085", new Object[]{this, activity, bundle});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
                kotlin.jvm.internal.i.f(bundle, "outState");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1948247955")) {
                iSurgeon.surgeon$dispatch("-1948247955", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2137887905")) {
                iSurgeon.surgeon$dispatch("2137887905", new Object[]{this, activity});
            } else {
                kotlin.jvm.internal.i.f(activity, "activity");
            }
        }
    }

    public InitDaiTask() {
        super(TAG);
    }

    private final void initAIModuleAsync(Application application) {
        Object obj;
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "26952946")) {
            iSurgeon.surgeon$dispatch("26952946", new Object[]{this, application});
            return;
        }
        System.out.println((Object) "InitDaiTask, initAIModuleAsync");
        if (!dh0.a.a()) {
            runInitAIModule(application);
            return;
        }
        try {
            obj = Result.constructor-impl(application.createPackageContext(application.getPackageName(), 0));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Context context = (Context) obj;
        if (context != null) {
            ((com.alibaba.arch.e) hh0.a.d.a()).b.execute(new com.aliexpress.adc.cache.k(i, this, application, context));
        } else {
            System.err.println("InitDaiTask, initAIModuleAsync, newContext is null, do nothing");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initAIModuleAsync$lambda$3(InitDaiTask initDaiTask, Application application, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-173188631")) {
            iSurgeon.surgeon$dispatch("-173188631", new Object[]{initDaiTask, application, context});
        } else {
            initDaiTask.loadLibrary(application, context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initDAI(final Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1040230454")) {
            iSurgeon.surgeon$dispatch("1040230454", new Object[]{this, application});
            return;
        }
        System.out.println((Object) "InitDaiTask, initDAI running");
        try {
            yt.b.e(application);
            new Handler(Looper.getMainLooper()).postDelayed(new a(), 11000L);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (StartupAB.G().b() && a41.a.b.a() == 2) {
            System.out.println((Object) "InitDaiTask, initDAI running, disable_low_device_ai true, just return");
            return;
        }
        System.out.println((Object) "InitDaiTask, initDAI running, try init AIModule");
        if (!du.c.b.b()) {
            System.out.println((Object) "InitDaiTask, isAIModuleInstalled false, wait broadcast");
            l2.a.b(application).c(new BroadcastReceiver() { // from class: com.aliexpress.app.init.tasks.InitDaiTask.initDAI.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1599567075")) {
                        iSurgeon2.surgeon$dispatch("-1599567075", new Object[]{this, context, intent});
                        return;
                    }
                    kotlin.jvm.internal.i.f(context, "context");
                    kotlin.jvm.internal.i.f(intent, "intent");
                    if ("aiFoundation".equals(intent.getStringExtra("featureName"))) {
                        l2.a.b(context).e(this);
                        System.out.println((Object) "InitDaiTask, onReceive broadcast, aiFoundation installed, init it when next time opened");
                    }
                }
            }, new IntentFilter("FeatureManager_ACTION_ON_FEATURE_INSTALLED"));
        } else if (!dh0.a.a() || com.alibaba.aliexpress.featuremanager.p.n.a(application).i()) {
            System.out.println((Object) "InitDaiTask, isAIModuleInstalled true, isAllModuleInstalled, will init it");
            initWithAB(application);
        } else {
            System.out.println((Object) "InitDaiTask, isAIModuleInstalled true, wait all module installed broadcast");
            l2.a.b(application).c(new BroadcastReceiver() { // from class: com.aliexpress.app.init.tasks.InitDaiTask.initDAI.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "575113022")) {
                        iSurgeon2.surgeon$dispatch("575113022", new Object[]{this, context, intent});
                        return;
                    }
                    kotlin.jvm.internal.i.f(context, "context");
                    kotlin.jvm.internal.i.f(intent, "intent");
                    l2.a.b(context).e(this);
                    System.out.println((Object) "InitDaiTask, onReceive ACTION_ON_ALL_FEATURE_INSTALLED, initAIModule");
                    InitDaiTask.this.initWithAB(application);
                }
            }, new IntentFilter("FeatureManager_ACTION_ON_ALL_FEATURE_INSTALLED"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initDAI$lambda$1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1109887209")) {
            iSurgeon.surgeon$dispatch("1109887209", new Object[0]);
        } else {
            yt.b.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initWithAB(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001021521")) {
            iSurgeon.surgeon$dispatch("2001021521", new Object[]{this, application});
        } else if (StartupAB.G().o()) {
            initAIModuleAsync(application);
        } else {
            runInitAIModule(application);
        }
    }

    private final void loadLibrary(Application application, Context newContext) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168768679")) {
            iSurgeon.surgeon$dispatch("-1168768679", new Object[]{this, application, newContext});
            return;
        }
        try {
            loadLibraryImpl(newContext);
        } catch (Throwable th) {
            System.err.println("InitDaiTask, loadLibraryImpl error, " + th);
            th.printStackTrace();
            z = false;
        }
        System.out.println((Object) ("InitDaiTask, loadLibraryImpl " + z + ", do nothing"));
        if (z) {
            runInitAIModule(application);
        }
    }

    private final void loadLibraryImpl(Context newContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2071826936")) {
            iSurgeon.surgeon$dispatch("2071826936", new Object[]{this, newContext});
            return;
        }
        Objects.requireNonNull(newContext);
        com.google.android.play.core.splitinstall.a.b(newContext);
        com.google.android.play.core.splitinstall.a.a(newContext, "sqlite3");
        com.google.android.play.core.splitinstall.a.a(newContext, "AliDatabaseES");
        com.google.android.play.core.splitinstall.a.a(newContext, "AliNNPython");
        com.google.android.play.core.splitinstall.a.a(newContext, "mrt");
        if (StartupAB.G().d()) {
            try {
                Class.forName("com.taobao.android.behavix.bhxbridge.BHXCXXOuterBridge");
            } catch (Throwable th) {
                try {
                    HashMap map = new HashMap();
                    AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
                    com.aliexpress.module.launcher.monitor.d dVar = com.aliexpress.module.launcher.monitor.d.a.a;
                    dVar.getClass();
                    map.put("isFirstInstall", String.valueOf(android.taobao.windvane.connect.b.b));
                    dVar.getClass();
                    map.put("installType", android.taobao.windvane.connect.b.f);
                    ke.i.u("AE_InitDaiTask_Cannot_Find_BHXCXXOuterBridge", map);
                } catch (Throwable unused) {
                }
                th.printStackTrace();
            }
        }
        com.google.android.play.core.splitinstall.a.a(newContext, "bhx_cxx");
        com.google.android.play.core.splitinstall.a.a(newContext, "walle_base");
        com.google.android.play.core.splitinstall.a.a(newContext, "MNN");
        com.google.android.play.core.splitinstall.a.a(newContext, "MNN_CL");
        com.google.android.play.core.splitinstall.a.a(newContext, "MNN_Express");
        com.google.android.play.core.splitinstall.a.a(newContext, "mnnkitcore");
        com.google.android.play.core.splitinstall.a.a(newContext, "MNNOpenCV");
        com.google.android.play.core.splitinstall.a.a(newContext, "mnnpybridge");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onExcute$lambda$0(InitDaiTask initDaiTask, Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456699839")) {
            iSurgeon.surgeon$dispatch("456699839", new Object[]{initDaiTask, application});
        } else {
            initDaiTask.initDAI(application);
        }
    }

    private final void runInitAIModule(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587173193")) {
            iSurgeon.surgeon$dispatch("587173193", new Object[]{this, application});
            return;
        }
        System.out.println((Object) "InitDaiTask, runInitAIModule");
        du.b bVarA = du.c.b.a();
        if (bVarA != null) {
            bVarA.initAIModule(application);
        }
    }

    public void onExcute(@Nullable Application application, @Nullable HashMap<String, Object> params) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139638340")) {
            iSurgeon.surgeon$dispatch("1139638340", new Object[]{this, application, params});
            return;
        }
        if (application == null) {
            return;
        }
        Handler handler = new Handler(Looper.getMainLooper());
        if (BaseApplication.hasOpenActivity()) {
            handler.postDelayed(new com.aliexpress.adc.cache.upr.config.e(this, application, i), 5000L);
        } else {
            application.registerActivityLifecycleCallbacks(new b(application, handler, this));
        }
    }
}
