package t90;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.component.monitor.launch.AppLauncherMonitor;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.u;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.facebook.CustomTabActivity;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookActivity;
import com.facebook.p;
import com.taobao.android.job.core.DAGStage;
import com.taobao.android.job.core.graph.Graphs;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.job.core.task.TaskProvider;
import com.taobao.android.launcher.LaunchScheduler;
import com.taobao.android.launcher.common.api.OnDemandReceiver;
import com.taobao.android.launcher.common.api.params.LaunchParamProvider;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import com.taobao.android.launcher.common.api.switches.LaunchSwitchProvider;
import com.taobao.android.launcher.config.Configuration;
import com.taobao.android.launcher.config.Generator;
import com.taobao.android.launcher.report.ExecutionReporter;
import com.taobao.monitor.impl.common.DynamicConstants;
import dh0.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements com.aliexpress.component.monitor.launch.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static LaunchScheduler b;

    @Nullable
    public static Generator<String> c;

    @Nullable
    public static BaseInitApplication d;

    @Nullable
    public static String e;

    @Nullable
    public static TaskProvider<String, Void> h;
    public static int l;

    @NotNull
    public static final h a = new h();

    @NotNull
    public static final kotlin.e f = kotlin.f.b(new c());

    @NotNull
    public static final AtomicBoolean g = new AtomicBoolean(false);

    @NotNull
    public static final String i = "AELauncherController";

    @NotNull
    public static final AtomicBoolean j = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean k = new AtomicBoolean(false);

    @NotNull
    public static final JSONArray m = new JSONArray();

    @NotNull
    public static final JSONArray n = new JSONArray();

    @NotNull
    public static final AtomicBoolean o = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean p = new AtomicBoolean(false);

    public static void b(kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744937042")) {
            iSurgeon.surgeon$dispatch("-1744937042", new Object[]{aVar});
        } else {
            aVar.invoke();
        }
    }

    public static Handler c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1874462122") ? (Handler) iSurgeon.surgeon$dispatch("1874462122", new Object[0]) : new Handler(Looper.getMainLooper());
    }

    public static kotlin.l d(BaseInitApplication baseInitApplication) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441197902")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("441197902", new Object[]{baseInitApplication});
        }
        if (e == null) {
            com.aliexpress.module.launcher.monitor.b.b = true;
            String str = i;
            com.aliexpress.module.launcher.monitor.util.a.c(str, "onAppCreated, " + g.get() + ", firstActivityName == null", new Object[0]);
            DeviceEvaluateManager deviceEvaluateManager = DeviceEvaluateManager.a;
            int iB = deviceEvaluateManager.b();
            h hVar = a;
            if (iB == 0 || deviceEvaluateManager.b() == 1) {
                com.aliexpress.module.launcher.monitor.util.a.c(str, "onAppCreated, postUIDelayedTask, if block to invoke OnBootFinshedBackup", new Object[0]);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1516439179")) {
                    iSurgeon2.surgeon$dispatch("-1516439179", new Object[]{hVar, baseInitApplication});
                } else if (e == null) {
                    hVar.u(baseInitApplication);
                }
            } else {
                com.aliexpress.module.launcher.monitor.util.a.c(str, "onAppCreated, postUIDelayedTask delay 1000ms, else block to invoke OnBootFinshedBackup", new Object[0]);
                hVar.v(new rp0.c(baseInitApplication, 1));
            }
        }
        return kotlin.l.a;
    }

    public static void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406468048")) {
            iSurgeon.surgeon$dispatch("406468048", new Object[0]);
            return;
        }
        m.a aVar = m.a;
        aVar.b(com.aidc.immortal.a.a);
        aVar.a(com.aidc.immortal.a.a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void f(DAGStage dAGStage, ExecutionSummary executionSummary) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1916816639")) {
            iSurgeon.surgeon$dispatch("1916816639", new Object[]{dAGStage, executionSummary});
            return;
        }
        ArrayList arrayList = new ArrayList();
        String name = dAGStage.getName();
        String str = i;
        if (name != null) {
            switch (name.hashCode()) {
                case 106241:
                    if (name.equals("m-a")) {
                        long j2 = executionSummary.endTime;
                        long j3 = executionSummary.startTime;
                        AtomicLong atomicLong = com.aliexpress.module.launcher.monitor.util.b.a;
                        com.aliexpress.module.launcher.monitor.util.a.b(str, "attach stages cost: %d", new Object[]{Long.valueOf(j2 - j3)});
                    }
                    break;
                case 102099095:
                    if (name.equals("m-a-c")) {
                        long j4 = executionSummary.endTime;
                        long j5 = executionSummary.startTime;
                        AtomicLong atomicLong2 = com.aliexpress.module.launcher.monitor.util.b.a;
                        arrayList.add(Long.valueOf(j4 - j5));
                        Iterator it = arrayList.iterator();
                        long jLongValue = 0;
                        while (it.hasNext()) {
                            jLongValue += ((Number) it.next()).longValue();
                        }
                        com.aliexpress.module.launcher.monitor.util.a.b(str, "onCreate stages cost: %d", new Object[]{Long.valueOf(jLongValue)});
                    }
                    break;
                case 797542700:
                    if (name.equals("m-a-head")) {
                        long j6 = executionSummary.endTime;
                        long j7 = executionSummary.startTime;
                        AtomicLong atomicLong3 = com.aliexpress.module.launcher.monitor.util.b.a;
                        arrayList.add(Long.valueOf(j6 - j7));
                    }
                    break;
                case 797896604:
                    if (name.equals("m-a-tail")) {
                        long j8 = executionSummary.endTime;
                        long j9 = executionSummary.startTime;
                        AtomicLong atomicLong4 = com.aliexpress.module.launcher.monitor.util.b.a;
                        arrayList.add(Long.valueOf(j8 - j9));
                    }
                    break;
            }
        }
        com.aliexpress.module.launcher.monitor.util.a.d(str, "-------onPrint, stage: " + dAGStage.getName() + ", summary: " + executionSummary, new Object[0]);
    }

    public static kotlin.l g(BaseInitApplication baseInitApplication) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473695020")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-473695020", new Object[]{baseInitApplication});
        }
        h hVar = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1516439179")) {
            iSurgeon2.surgeon$dispatch("-1516439179", new Object[]{hVar, baseInitApplication});
        } else if (e == null) {
            hVar.u(baseInitApplication);
        }
        return kotlin.l.a;
    }

    public static void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-288613978")) {
            iSurgeon.surgeon$dispatch("-288613978", new Object[0]);
        } else {
            a.u(null);
        }
    }

    public static final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-924952641")) {
            iSurgeon.surgeon$dispatch("-924952641", new Object[]{a});
        } else {
            if (!p.compareAndSet(false, true) || Build.VERSION.SDK_INT < 24) {
                return;
            }
            o.b.b(new e());
        }
    }

    public static final void j(Activity activity) {
        Object obj;
        Boolean boolValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141371375")) {
            iSurgeon.surgeon$dispatch("-141371375", new Object[]{a, activity});
            return;
        }
        AtomicBoolean atomicBoolean = o;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            boolean z = activity instanceof MainActivity;
            JSONArray jSONArray = n;
            JSONArray jSONArray2 = m;
            if (z) {
                atomicBoolean.set(true);
                o40.j.a.d0(l, jSONArray2, jSONArray);
                boolValueOf = kotlin.l.a;
            } else {
                l++;
                jSONArray2.add(activity.getClass().getName());
                Uri data = activity.getIntent().getData();
                boolValueOf = data != null ? Boolean.valueOf(jSONArray.add(data)) : null;
            }
            obj = Result.constructor-impl(boolValueOf);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public static final void k(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1456988879")) {
            iSurgeon.surgeon$dispatch("1456988879", new Object[]{a, activity});
            return;
        }
        if ((activity instanceof FacebookActivity) || (activity instanceof CustomTabMainActivity) || (activity instanceof CustomTabActivity) || (activity instanceof SkyShellActivity)) {
            try {
                BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                if (baseInitApplication == null || p.r.get()) {
                    return;
                }
                System.out.println((Object) "facebook not initialized, start initialize");
                p.k(baseInitApplication);
                p.v = true;
            } catch (Exception e2) {
                System.out.println((Object) a8.a.a("reInitializeFacebookIfNeeded error: ", e2));
            }
        }
    }

    public static final void l(Activity activity, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "569781297")) {
            iSurgeon.surgeon$dispatch("569781297", new Object[]{a, activity, Boolean.valueOf(z)});
            return;
        }
        if (StartupAB.G().X()) {
            return;
        }
        String[] strArrE = StartupAB.G().E();
        kotlin.jvm.internal.i.c(strArrE);
        if (kotlin.collections.o.k(activity.getClass().getName(), strArrE)) {
            DynamicConstants.needPingPongUseFront = z;
        }
    }

    @Override // com.aliexpress.component.monitor.launch.b
    public final void a(int i2, @NotNull String str, @Nullable Object obj) {
        OnDemandReceiver onDemandReceiverAsReceiver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445098437")) {
            iSurgeon.surgeon$dispatch("1445098437", new Object[]{this, Integer.valueOf(i2), str, obj});
        }
        kotlin.jvm.internal.i.f(str, "msg");
        String str2 = i;
        switch (i2) {
            case AkInvokeException.CODE_IO_EXCEPTION /* 1005 */:
                e = str;
                tr0.a.a.H(str);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "337082264")) {
                    iSurgeon2.surgeon$dispatch("337082264", new Object[]{this, null});
                } else {
                    com.aliexpress.module.launcher.monitor.util.a.d(str2, "--------------------scheduler?.asReceiver()?.onFirstActivityCreated start--------------------", new Object[0]);
                    LaunchScheduler launchScheduler = b;
                    if (launchScheduler != null && (onDemandReceiverAsReceiver = launchScheduler.asReceiver()) != null) {
                        onDemandReceiverAsReceiver.onFirstActivityCreated((Activity) null);
                    }
                    com.aliexpress.module.launcher.monitor.util.a.d(str2, "--------------------scheduler?.asReceiver()?.onFirstActivityCreated end--------------------", new Object[0]);
                }
                k.set(true);
                com.aliexpress.service.utils.l.a(str2, "onLaunchNode " + i2 + ' ' + str, new Object[0]);
                break;
            case 1006:
            case SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_ATLAS_DATA /* 1007 */:
            case SecExceptionCode.SEC_ERROR_ATLAS_ENC_NO_MEMORY /* 1008 */:
                com.aliexpress.component.monitor.launch.a.a.d(this);
                AtomicBoolean atomicBoolean = g;
                if (i2 == 1006) {
                    com.aliexpress.module.launcher.monitor.util.a.b(str2, "onLaunchNode, bootFinishExecuted: " + atomicBoolean.get() + ", NODE_LAUNCH_HOME_PAGE_LOADED, msg: " + str + ", ext: " + obj, new Object[0]);
                }
                if (i2 == 1007) {
                    com.aliexpress.module.launcher.monitor.util.a.c(str2, "onLaunchNode, bootFinishExecuted: " + atomicBoolean.get() + ", NODE_LAUNCH_OTHER_PAGE_LOADED, msg: " + str + ", ext: " + obj, new Object[0]);
                }
                if (i2 == 1008) {
                    com.aliexpress.module.launcher.monitor.util.a.c(str2, "onLaunchNode, bootFinishExecuted: " + atomicBoolean.get() + ", NODE_LAUNCH_PAGE_LOADED_BACKUP, msg: " + str + ", ext: " + obj, new Object[0]);
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                (InstrumentAPI.support(iSurgeon3, "442290355") ? (Handler) iSurgeon3.surgeon$dispatch("442290355", new Object[]{this}) : (Handler) f.getValue()).post(new f());
                AtomicBoolean atomicBoolean2 = com.aliexpress.module.launcher.monitor.b.a;
                if (u.a(d) && !com.aliexpress.module.launcher.monitor.b.a.getAndSet(true)) {
                    com.aliexpress.module.launcher.monitor.b.c.postDelayed(new com.aliexpress.module.launcher.monitor.a(), OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
                }
                break;
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-558785487")) {
            iSurgeon.surgeon$dispatch("-558785487", new Object[]{this});
            return;
        }
        String str = i;
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.schedule start--------------------", new Object[0]);
        LaunchScheduler launchScheduler = b;
        if (launchScheduler != null) {
            launchScheduler.schedule();
        }
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.schedule end--------------------", new Object[0]);
    }

    @Nullable
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1483313796") ? (String) iSurgeon.surgeon$dispatch("-1483313796", new Object[]{this}) : e;
    }

    public final void o(@NotNull BaseInitApplication baseInitApplication, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191552915")) {
            iSurgeon.surgeon$dispatch("-1191552915", new Object[]{this, baseInitApplication, Long.valueOf(j2)});
            return;
        }
        kotlin.jvm.internal.i.f(baseInitApplication, "app");
        Graphs.setSkipDetectCycle(true);
        DynamicConstants.needPingPongUseFront = StartupAB.G().X();
        Generator<String> generatorB = l.a.b(baseInitApplication);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1612320358")) {
            iSurgeon2.surgeon$dispatch("-1612320358", new Object[]{this, baseInitApplication, Long.valueOf(j2), generatorB});
            return;
        }
        kotlin.jvm.internal.i.f(generatorB, "generator");
        p(baseInitApplication, j2);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-501009251")) {
            iSurgeon3.surgeon$dispatch("-501009251", new Object[]{this, baseInitApplication});
        } else {
            baseInitApplication.registerActivityLifecycleCallbacks(new g(baseInitApplication));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "510253864")) {
            iSurgeon4.surgeon$dispatch("510253864", new Object[]{this});
        } else if (com.aliexpress.module.launcher.monitor.util.a.a) {
            ExecutionReporter.setPrinter(new com.aliexpress.component.photopicker.m());
        }
        or0.b bVar = new or0.b();
        pr0.d dVarI = (com.aliexpress.app.optimize.startup.abtest.d.a.e() && u.a(baseInitApplication)) ? tr0.a.a.i() : new z90.b();
        Configuration configurationBuild = new Configuration.Builder(bVar, dVarI, generatorB).bizSwitch(ManifestProperty.FetchType.DEFAULT).build();
        wr0.a aVar = wr0.a.a;
        String strC = u.c(baseInitApplication);
        kotlin.jvm.internal.i.c(configurationBuild);
        b = aVar.a(strC, configurationBuild);
        h = dVarI;
        c = generatorB;
        d = baseInitApplication;
        AppLauncherMonitor.a.e(baseInitApplication, dh0.p.h());
        com.aliexpress.component.monitor.launch.a.a.a(this);
    }

    public final void p(@NotNull BaseInitApplication baseInitApplication, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726752838")) {
            iSurgeon.surgeon$dispatch("-726752838", new Object[]{this, baseInitApplication, Long.valueOf(j2)});
            return;
        }
        kotlin.jvm.internal.i.f(baseInitApplication, "app");
        if (j.compareAndSet(false, true)) {
            LaunchRuntimeProvider launchRuntimeProvider = LaunchRuntimeProvider.getInstance();
            String packageName = baseInitApplication.getPackageName();
            kotlin.jvm.internal.i.e(packageName, "getPackageName(...)");
            launchRuntimeProvider.setLaunchRuntime(new vr0.b(baseInitApplication, baseInitApplication, packageName, j2));
            LaunchParamProvider.getInstance().setParamFactory(vr0.a.a);
            LaunchSwitchProvider.getInstance().setLaunchSwitch(vr0.c.a);
        }
    }

    public final void q(@NotNull final BaseInitApplication baseInitApplication) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1853361462")) {
            iSurgeon.surgeon$dispatch("1853361462", new Object[]{this, baseInitApplication});
        } else {
            kotlin.jvm.internal.i.f(baseInitApplication, "context");
            v(new kv1.a() { // from class: t90.d
                public final Object invoke() {
                    return h.d(baseInitApplication);
                }
            });
        }
    }

    public final void r() {
        OnDemandReceiver onDemandReceiverAsReceiver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486558384")) {
            iSurgeon.surgeon$dispatch("1486558384", new Object[]{this, null});
            return;
        }
        String str = i;
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.asReceiver()?.onActivityCreated start--------------------", new Object[0]);
        LaunchScheduler launchScheduler = b;
        if (launchScheduler != null && (onDemandReceiverAsReceiver = launchScheduler.asReceiver()) != null) {
            onDemandReceiverAsReceiver.onActivityCreated((Activity) null);
        }
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.asReceiver()?.onActivityCreated end--------------------", new Object[0]);
    }

    public final void s(@NotNull BaseInitApplication baseInitApplication) {
        OnDemandReceiver onDemandReceiverAsReceiver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "195982102")) {
            iSurgeon.surgeon$dispatch("195982102", new Object[]{this, baseInitApplication});
            return;
        }
        kotlin.jvm.internal.i.f(baseInitApplication, "context");
        String str = i;
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.asReceiver()?.onAppCreated start--------------------", new Object[0]);
        LaunchScheduler launchScheduler = b;
        if (launchScheduler != null && (onDemandReceiverAsReceiver = launchScheduler.asReceiver()) != null) {
            onDemandReceiverAsReceiver.onAppCreated(baseInitApplication);
        }
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.asReceiver()?.onAppCreated end--------------------", new Object[0]);
    }

    public final void t(@NotNull BaseInitApplication baseInitApplication) {
        OnDemandReceiver onDemandReceiverAsReceiver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "18593721")) {
            iSurgeon.surgeon$dispatch("18593721", new Object[]{this, baseInitApplication});
            return;
        }
        kotlin.jvm.internal.i.f(baseInitApplication, "context");
        String str = i;
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.asReceiver()?.onAppCreatedBegin start--------------------", new Object[0]);
        LaunchScheduler launchScheduler = b;
        if (launchScheduler != null && (onDemandReceiverAsReceiver = launchScheduler.asReceiver()) != null) {
            onDemandReceiverAsReceiver.onAppCreatedBegin(baseInitApplication);
        }
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.asReceiver()?.onAppCreatedBegin end--------------------", new Object[0]);
    }

    public final void u(@Nullable BaseInitApplication baseInitApplication) {
        OnDemandReceiver onDemandReceiverAsReceiver;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "173823635")) {
            iSurgeon.surgeon$dispatch("173823635", new Object[]{this, baseInitApplication});
            return;
        }
        if (g.getAndSet(true)) {
            return;
        }
        AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
        if (com.aliexpress.module.launcher.monitor.d.a.a.a) {
            StringBuilder sb = new StringBuilder("onHomePageInteractiveV1, isFirstReported: ");
            AtomicBoolean atomicBoolean2 = com.aliexpress.module.launcher.monitor.d.b;
            sb.append(atomicBoolean2.get());
            com.aliexpress.module.launcher.monitor.util.a.d("StartupPerfMgr", sb.toString(), new Object[0]);
            if (atomicBoolean2.get()) {
                android.taobao.windvane.connect.b.s = SystemClock.uptimeMillis();
                android.taobao.windvane.connect.b.t = System.currentTimeMillis();
            }
        }
        String str = i;
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.asReceiver()?.onBootFinished start--------------------", new Object[0]);
        LaunchScheduler launchScheduler = b;
        if (launchScheduler != null && (onDemandReceiverAsReceiver = launchScheduler.asReceiver()) != null) {
            onDemandReceiverAsReceiver.onBootFinished();
        }
        com.aliexpress.module.launcher.monitor.util.a.d(str, "--------------------scheduler?.asReceiver()?.onBootFinished end--------------------", new Object[0]);
        l2.a.b(com.aidc.immortal.a.a).d(new Intent("AELauncherStageEvent_onBootFinished"));
    }

    public final void v(kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016348212")) {
            iSurgeon.surgeon$dispatch("-1016348212", new Object[]{this, 1000L, aVar});
        } else {
            ISurgeon iSurgeon2 = $surgeonFlag;
            (InstrumentAPI.support(iSurgeon2, "442290355") ? (Handler) iSurgeon2.surgeon$dispatch("442290355", new Object[]{this}) : (Handler) f.getValue()).postDelayed(new com.alibaba.aliexpress.android.search.core.ahe.holder.a(aVar, 4), 1000L);
        }
    }
}
