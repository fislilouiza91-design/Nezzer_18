package com.aliexpress.module.launcher;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.taobao.windvane.connect.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.module.launcher.monitor.d;
import com.aliexpress.module.launcher.monitor.util.a;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.utils.u;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class BaseInitApplication extends BaseApplication {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TimeTracer.TimeRecord f32131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TimeTracer.TimeRecord f32132i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32130g = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f32135l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f32136m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f32137n = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f32133j = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f32134k = System.currentTimeMillis();

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919260647")) {
            iSurgeon.surgeon$dispatch("1919260647", new Object[]{this, context});
            return;
        }
        this.f32135l = SystemClock.uptimeMillis();
        this.f32132i = TimeTracer.a("LaunchTimeWithPreAttachBaseContext");
        TimeTracer.TimeRecord timeRecordA = TimeTracer.a("onBeforeSuperAttachBaseContext");
        onBeforeSuperAttachBaseContext(context);
        TimeTracer.b(timeRecordA);
        TimeTracer.TimeRecord timeRecordA2 = TimeTracer.a("hookBaseContext");
        Context contextHookBaseContext = hookBaseContext(context);
        TimeTracer.b(timeRecordA2);
        super.attachBaseContext(contextHookBaseContext);
        onAttachBaseContextBeforeIntercept(contextHookBaseContext);
        if (isInterceptAttachBaseContext(contextHookBaseContext) || useSimpleChildProcessInit()) {
            return;
        }
        this.f32131h = TimeTracer.a("LaunchTime");
        TimeTracer.TimeRecord timeRecordA3 = TimeTracer.a("onAttachBaseContext");
        onAttachBaseContext();
        TimeTracer.b(timeRecordA3);
        this.f32136m = SystemClock.uptimeMillis();
        AtomicBoolean atomicBoolean = d.f32205b;
        if (d.a.f32208a.f32207a) {
            StringBuilder sb2 = new StringBuilder("onApplicationAttach, isFirstReported: ");
            AtomicBoolean atomicBoolean2 = d.f32205b;
            sb2.append(atomicBoolean2.get());
            a.d("StartupPerfMgr", sb2.toString(), new Object[0]);
            if (atomicBoolean2.get()) {
                b.f779k = SystemClock.uptimeMillis();
                b.f780l = System.currentTimeMillis();
            }
            registerActivityLifecycleCallbacks(d.f32206c);
        }
        a.b("BaseInitApplication", "onApplicationAttachBaseContext, end, cost: %s", Long.valueOf(com.aliexpress.module.launcher.monitor.util.b.a()));
    }

    public long getApplicationAttachContextEndTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1204785228") ? ((Long) iSurgeon.surgeon$dispatch("1204785228", new Object[]{this})).longValue() : this.f32136m;
    }

    public long getApplicationAttachContextStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1431584805") ? ((Long) iSurgeon.surgeon$dispatch("1431584805", new Object[]{this})).longValue() : this.f32135l;
    }

    public long getApplicationCreateStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "343273557") ? ((Long) iSurgeon.surgeon$dispatch("343273557", new Object[]{this})).longValue() : this.f32137n;
    }

    public long getApplicationInitTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1893728083") ? ((Long) iSurgeon.surgeon$dispatch("-1893728083", new Object[]{this})).longValue() : this.f32133j;
    }

    public long getApplicationInitTimeForAPM() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-172193576") ? ((Long) iSurgeon.surgeon$dispatch("-172193576", new Object[]{this})).longValue() : this.f32134k;
    }

    public Context hookBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1537466881") ? (Context) iSurgeon.surgeon$dispatch("1537466881", new Object[]{this, context}) : context;
    }

    public boolean isInterceptAttachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "194990717")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("194990717", new Object[]{this, context})).booleanValue();
        }
        return false;
    }

    public boolean isInterceptOnCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45469451")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("45469451", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean isMainProcess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-285239342") ? ((Boolean) iSurgeon.surgeon$dispatch("-285239342", new Object[]{this})).booleanValue() : this.f32130g;
    }

    public void onAttachBaseContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1538341312")) {
            iSurgeon.surgeon$dispatch("-1538341312", new Object[]{this});
        }
    }

    public void onAttachBaseContextBeforeIntercept(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919379233")) {
            iSurgeon.surgeon$dispatch("1919379233", new Object[]{this, context});
        }
    }

    public void onBeforeSuperAttachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "981553204")) {
            iSurgeon.surgeon$dispatch("981553204", new Object[]{this, context});
        }
    }

    public void onBeforeSuperOnCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079334014")) {
            iSurgeon.surgeon$dispatch("-1079334014", new Object[]{this});
        }
    }

    @Override // com.aliexpress.service.app.BaseApplication, com.aliexpress.service.app.BaseCompatApplication, android.app.Application
    public void onCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559875573")) {
            iSurgeon.surgeon$dispatch("1559875573", new Object[]{this});
            return;
        }
        if (isInterceptOnCreate()) {
            return;
        }
        if (useSimpleChildProcessInit()) {
            super.onCreate();
            return;
        }
        TimeTracer.TimeRecord timeRecordA = TimeTracer.a("onBeforeSuperOnCreate");
        onBeforeSuperOnCreate();
        TimeTracer.b(timeRecordA);
        this.f32137n = SystemClock.uptimeMillis();
        super.onCreate();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1897580215")) {
            iSurgeon2.surgeon$dispatch("1897580215", new Object[]{this});
        } else if (getResources() == null) {
            Process.killProcess(Process.myPid());
        }
        this.f32130g = u.a(this);
        onInitialize();
        TimeTracer.b(this.f32131h);
        TimeTracer.b(this.f32132i);
        AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.b.f32199a;
        String launchTime = String.valueOf(this.f32131h.getTime());
        String launchAllTime = String.valueOf(this.f32132i.getTime());
        i.f(launchTime, "launchTime");
        i.f(launchAllTime, "launchAllTime");
        HashMap<String, String> map = com.aliexpress.module.launcher.monitor.b.f32202d;
        map.put("launchTime", launchTime);
        map.put("launchAllTime", launchAllTime);
        AtomicBoolean atomicBoolean2 = d.f32205b;
        if (d.a.f32208a.f32207a) {
            StringBuilder sb2 = new StringBuilder("onApplicationCreate, isFirstReported: ");
            AtomicBoolean atomicBoolean3 = d.f32205b;
            sb2.append(atomicBoolean3.get());
            a.d("StartupPerfMgr", sb2.toString(), new Object[0]);
            if (atomicBoolean3.get()) {
                b.f781m = SystemClock.uptimeMillis();
                b.f782n = System.currentTimeMillis();
            }
            d.b.f32211c.set(u.a(com.aidc.immortal.a.f8351a));
        }
        a.b("BaseInitApplication", "onApplicationCreate, end, cost: %s", Long.valueOf(com.aliexpress.module.launcher.monitor.util.b.a()));
    }

    public abstract void onInitialize();

    public boolean useSimpleChildProcessInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1173245858")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1173245858", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
