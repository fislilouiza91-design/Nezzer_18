package com.aliexpress.app;

import aa0.a1;
import aa0.e;
import aa0.f;
import aa0.s0;
import aa0.t0;
import aa0.v0;
import aa0.x0;
import aa0.y0;
import aa0.z;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.Configuration;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.health.HealthWatcher;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.component.countrypicker.SelectCountryActivity;
import com.aliexpress.component.countrypickerv3.HalfScreenAddressCountrySelectActivity;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.u;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.turtle.base.util.TraceTime;
import dh0.o;
import g61.k;
import java.io.PrintStream;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import t90.n;
import te.g;
import tg0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AEApp extends BaseInitApplication implements BaseApplication.c, Configuration.Provider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static AEApp p;
    long mStartTime;
    public final ea0.a o = new ea0.a(this);

    public AEApp() {
        com.aliexpress.module.launcher.monitor.util.b.a.compareAndSet(-1L, SystemClock.elapsedRealtime());
        com.aliexpress.module.launcher.monitor.util.b.b.compareAndSet(-1L, System.currentTimeMillis());
        this.mStartTime = System.currentTimeMillis();
        tr0.a.a aVarL = new tr0.a.a().i().j().h().e().l();
        t0 t0Var = t0.a;
        tr0.a.a aVarP = aVarL.p();
        x0 x0Var = x0.a;
        tr0.a.a aVarR = aVarP.r();
        e eVar = e.a;
        tr0.a.a aVarC = aVarR.c();
        v0 v0Var = v0.a;
        tr0.a.a aVarK = aVarC.q().k();
        aa0.d dVar = aa0.d.a;
        tr0.a.a aVarA = aVarK.a();
        s0 s0Var = s0.a;
        tr0.a.a aVarO = aVarA.o();
        y0 y0Var = y0.a;
        tr0.a.a aVarN = aVarO.s().n();
        f fVar = f.a;
        tr0.a.a aVarD = aVarN.d();
        a1 a1Var = a1.a;
        tr0.a.a aVarF = aVarD.t().f();
        z zVar = z.a;
        tr0.a.a aVarM = aVarF.m();
        s90.e eVar2 = s90.e.a;
        aVarM.g().b();
        if (com.aliexpress.module.launcher.monitor.util.a.a) {
            com.aliexpress.module.launcher.monitor.util.a.c = 2;
            try {
                Class.forName("android.os.Trace").getDeclaredMethod("setAppTracingAllowed", Boolean.TYPE).invoke(null, Boolean.TRUE);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static AEApp getApp() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "356810061") ? (AEApp) iSurgeon.surgeon$dispatch("356810061", new Object[0]) : p;
    }

    public static AEApp getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1785163849") ? (AEApp) iSurgeon.surgeon$dispatch("1785163849", new Object[0]) : p;
    }

    public static void setKotlinCoroutinesIoLimit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965865012")) {
            iSurgeon.surgeon$dispatch("-1965865012", new Object[0]);
            return;
        }
        try {
            String strI = StartupAB.G().I();
            if (TextUtils.isEmpty(strI) || strI.equals("0")) {
                return;
            }
            System.setProperty("kotlinx.coroutines.io.parallelism", strI);
        } catch (Throwable unused) {
        }
    }

    public void attachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1872515174")) {
            iSurgeon.surgeon$dispatch("-1872515174", new Object[]{this, context});
        } else {
            super.attachBaseContext(context);
            n.a.a();
        }
    }

    public final String d(String str) {
        String str2;
        String[] strArrSplit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1977995333")) {
            return (String) iSurgeon.surgeon$dispatch("-1977995333", new Object[]{this, str});
        }
        if (!x.f(str) || !str.startsWith("web")) {
            return str;
        }
        try {
            int iMyPid = Process.myPid();
            Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str2 = null;
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    str2 = next.processName;
                    break;
                }
                str2 = null;
                break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return (!x.f(str2) || (strArrSplit = str2.split(":")) == null || strArrSplit.length <= 1) ? str : b.b.a(strArrSplit[1], "_", str, new StringBuilder());
    }

    public ec.e.b getRequestIntercept() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-514692548") ? (ec.e.b) iSurgeon.surgeon$dispatch("-514692548", new Object[]{this}) : new b();
    }

    public SharedPreferences getSharedPreferences(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-369467001") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-369467001", new Object[]{this, str, Integer.valueOf(i)}) : this.o.a(i, str);
    }

    public long getStartTime() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2101193538") ? ((Long) iSurgeon.surgeon$dispatch("-2101193538", new Object[]{this})).longValue() : this.mStartTime;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NonNull
    public SharedPreferences getSuperSharedPreferences(@NonNull String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1828370220") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-1828370220", new Object[]{this, str, Integer.valueOf(i)}) : super/*android.app.Application*/.getSharedPreferences(str, i);
    }

    @NonNull
    public Configuration getWorkManagerConfiguration() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "70941674") ? (Configuration) iSurgeon.surgeon$dispatch("70941674", new Object[]{this}) : new Configuration.Builder().build();
    }

    public Context hookBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "479519092")) {
            return (Context) iSurgeon.surgeon$dispatch("479519092", new Object[]{this, context});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-551419814")) {
            context = (Context) iSurgeon2.surgeon$dispatch("-551419814", new Object[]{this, context});
        } else if (Build.VERSION.SDK_INT >= 24) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                i.k(context);
                com.aliexpress.module.launcher.monitor.util.a.d("AEApp", "LanguageManager.initLanguageManagerContext, cost: ", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)});
                context = i.q(context, i.e().c());
            } catch (Exception unused) {
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-501328611")) {
            return (Context) iSurgeon3.surgeon$dispatch("-501328611", new Object[]{context});
        }
        if (Build.VERSION.SDK_INT > 33) {
            return context;
        }
        try {
            android.content.res.Configuration configuration = new android.content.res.Configuration(context.getResources().getConfiguration());
            configuration.uiMode = 16;
            return context.createConfigurationContext(configuration);
        } catch (Throwable th) {
            l.d("AEApp", th, new Object[0]);
            return context;
        }
    }

    public void onApplicationEnterBackground(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978990159")) {
            iSurgeon.surgeon$dispatch("-978990159", new Object[]{this, application});
            return;
        }
        v90.c.a.onApplicationEnterBackground(application);
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder("onApplicationEnterBackground, Daemon.MODE_DEBUG is: ");
        sb.append(z51.a.a() == 1);
        printStream.println(sb.toString());
    }

    public void onApplicationEnterForeground(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994206138")) {
            iSurgeon.surgeon$dispatch("-994206138", new Object[]{this, application});
            return;
        }
        v90.c.a.onApplicationEnterForeground(application);
        PrintStream printStream = System.out;
        StringBuilder sb = new StringBuilder("onApplicationEnterForeground, Daemon.MODE_DEBUG is: ");
        sb.append(z51.a.a() == 1);
        printStream.println(sb.toString());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onAttachBaseContext() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046387693")) {
            iSurgeon.surgeon$dispatch("1046387693", new Object[]{this});
            return;
        }
        v90.e eVar = v90.e.a;
        TraceTime.TimeRecord timeRecordE = eVar.e();
        p = this;
        com.aidc.immortal.a.a = this;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            da0.d.a.b(this);
        }
        StartupAB.G();
        if (i2 >= 24) {
            o.b.b(new a(i));
        }
        if (i2 >= 24 && u.a(this)) {
            y90.d.a.b();
        }
        k.a(this);
        if (u.a(this)) {
            r90.b.a(this);
            if (i2 <= 34) {
                com.aliexpress.app.launch.a.a.d(this, null);
            }
        } else {
            com.aliexpress.app.launch.a.a.d(this, null);
        }
        TraceTime.b(timeRecordE);
        eVar.j("appAttach", timeRecordE);
    }

    public void onBeforeSuperAttachBaseContext(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "611619681")) {
            iSurgeon.surgeon$dispatch("611619681", new Object[]{this, context});
            return;
        }
        super.onBeforeSuperAttachBaseContext(context);
        boolean zA = u.a(context);
        com.aliexpress.module.launcher.monitor.util.a.b = zA;
        String strA = zA ? "PerfLogger::AePerfKeyInfo::PerfLogger" : com.aliexpress.module.launcher.monitor.util.a.a("PerfLogger");
        System.out.println(strA + ": setMainProcess: " + zA);
        tg0.e.q().N(Locale.getDefault().getCountry());
        i.o(Locale.getDefault().getLanguage());
    }

    public void onCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742128232")) {
            iSurgeon.surgeon$dispatch("1742128232", new Object[]{this});
        } else {
            super.onCreate();
            n.a.b();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onInitialize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-940420652")) {
            iSurgeon.surgeon$dispatch("-940420652", new Object[]{this});
            return;
        }
        v90.e eVar = v90.e.a;
        TraceTime.TimeRecord timeRecordF = eVar.f();
        if (u.a(this)) {
            registerApplicationCallbacks(this);
            if (StartupAB.G().p0()) {
                AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
                com.aliexpress.module.launcher.monitor.d.a.a.getClass();
                if (android.taobao.windvane.connect.b.b) {
                    HashSet hashSet = new HashSet();
                    Collections.addAll(hashSet, FirstActivity.class.getName(), MainActivity.class.getName(), SkyShellActivity.class.getName(), SelectCountryActivity.class.getName(), HalfScreenAddressCountrySelectActivity.class.getName());
                    if (!hashSet.isEmpty()) {
                        try {
                            com.alibaba.aliexpress.masonry.touchtrace.a aVar = new com.alibaba.aliexpress.masonry.touchtrace.a(hashSet);
                            com.alibaba.aliexpress.masonry.touchtrace.c cVar = com.alibaba.aliexpress.masonry.touchtrace.c.h;
                            if (cVar != null) {
                                cVar.a.unregisterActivityLifecycleCallbacks(cVar.f);
                                com.alibaba.aliexpress.masonry.touchtrace.c.h = null;
                            }
                            com.alibaba.aliexpress.masonry.touchtrace.c cVar2 = new com.alibaba.aliexpress.masonry.touchtrace.c(this, hashSet, aVar);
                            registerActivityLifecycleCallbacks(cVar2.f);
                            com.alibaba.aliexpress.masonry.touchtrace.c.h = cVar2;
                            com.alibaba.aliexpress.masonry.touchtrace.a.i = true;
                            k.a.b("TouchTrace", "install completed" + hashSet + " stopAfterActivityCount=" + ((Object) 10));
                        } catch (Throwable th) {
                            k.a.c("TouchTrace", "install failed", th);
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT <= 34) {
                com.aliexpress.app.launch.a.a.e(this);
            }
        } else {
            com.aliexpress.app.launch.a.a.e(this);
        }
        TraceTime.b(timeRecordF);
        eVar.j("appCreate", timeRecordF);
    }

    public void onInitializedAfterLaunch() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-578005559")) {
            iSurgeon.surgeon$dispatch("-578005559", new Object[]{this});
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onLowMemory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "106006545")) {
            iSurgeon.surgeon$dispatch("106006545", new Object[]{this});
            return;
        }
        super/*android.app.Application*/.onLowMemory();
        try {
            g.n().t();
            HealthWatcher.a.w();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @SuppressLint({"NewApi"})
    public void onTrimMemory(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-999409054")) {
            iSurgeon.surgeon$dispatch("-999409054", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        super/*android.app.Application*/.onTrimMemory(i);
        com.aliexpress.framework.base.g.g().m(i);
        HealthWatcher.a.x(i);
        onLowMemory();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742151660")) {
            return (SQLiteDatabase) iSurgeon.surgeon$dispatch("1742151660", new Object[]{this, str, Integer.valueOf(i), cursorFactory});
        }
        try {
            return super/*android.app.Application*/.openOrCreateDatabase(d(str), i, cursorFactory);
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            return null;
        }
    }

    public boolean useSimpleChildProcessInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "664825743")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("664825743", new Object[]{this})).booleanValue();
        }
        n nVar = n.a;
        nVar.c(this);
        com.aidc.immortal.a.a = this;
        return nVar.d();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @SuppressLint({"NewApi"})
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-137579006")) {
            return (SQLiteDatabase) iSurgeon.surgeon$dispatch("-137579006", new Object[]{this, str, Integer.valueOf(i), cursorFactory, databaseErrorHandler});
        }
        try {
            return super/*android.app.Application*/.openOrCreateDatabase(d(str), i, cursorFactory, databaseErrorHandler);
        } catch (Exception e) {
            l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            return null;
        }
    }
}
