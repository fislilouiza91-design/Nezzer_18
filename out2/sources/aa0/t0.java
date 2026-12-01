package aa0;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.ui.LogoEntryView;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.t.u.datasource.mtop.URequest;
import com.taobao.downloader.Downloader;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t0 implements qr0.n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final t0 a = new t0();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2012007100")) {
            iSurgeon.surgeon$dispatch("2012007100", new Object[]{Boolean.FALSE});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.c("SurgeonPInit", "surgeonP apply, b: ", new Object[]{Boolean.FALSE});
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-241717422") ? ((Boolean) iSurgeon.surgeon$dispatch("-241717422", new Object[]{this})).booleanValue() : c.get();
    }

    /* JADX WARN: Type inference failed for: r7v9, types: [android.content.Context, com.aliexpress.app.AEApp] */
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
    public final void c(@Nullable AEApp aEApp) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1364718717")) {
            iSurgeon.surgeon$dispatch("1364718717", new Object[]{this, aEApp});
            return;
        }
        if (c.compareAndSet(false, true) && com.aliexpress.service.utils.u.a(aEApp)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Downloader.init(aEApp);
            yq1.a aVar = new yq1.a();
            aVar.e = true;
            aVar.f = false;
            aVar.a = aEApp;
            aVar.b = wa0.a.b();
            aVar.c = "aliexpress_android";
            aVar.d = LogoEntryView.CONTENT_DESCRIPTION;
            boolean zB = StartupAB.G().B();
            aVar.e = zB;
            aVar.f = Log.isLoggable("local_p_test", 2);
            URequest.setApiName("mtop.emas.publish.mudp.update");
            URequest.setCustomDomain(new String[]{"seller-acs.aliexpress.com", "pre-seller-acs.aliexpress.com", "pre-seller-acs.aliexpress.com"});
            if (yq1.b.f == null) {
                synchronized (yq1.b.class) {
                    try {
                        if (yq1.b.f == null) {
                            yq1.b.f = new yq1.b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            yq1.b bVar = yq1.b.f;
            bVar.getClass();
            if (aEApp != 0) {
                bVar.a = aEApp;
                if (TextUtils.isEmpty(or1.c.a)) {
                    int iMyPid = Process.myPid();
                    try {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) aEApp.getSystemService("activity")).getRunningAppProcesses().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                str = InitSecurityBridge.BLANK_STRING;
                                break;
                            }
                            ActivityManager.RunningAppProcessInfo next = it.next();
                            if (next.pid == iMyPid) {
                                str = next.processName;
                                or1.c.a = str;
                                break;
                            }
                            str = InitSecurityBridge.BLANK_STRING;
                            break;
                        }
                    } catch (Exception unused) {
                    }
                } else {
                    str = or1.c.a;
                }
                if (str.equals(aEApp.getPackageName())) {
                    ?? r7 = bVar.a;
                    kr1.e.a = r7;
                    if (TextUtils.isEmpty(aVar.d)) {
                        r7.getApplicationInfo().loadLabel(r7.getPackageManager()).toString();
                    }
                    kr1.e.a.registerActivityLifecycleCallbacks(new zq1.a());
                    kr1.a.b(new Class[]{br1.f.class});
                    kr1.a.b.put("sysnotify", br1.e.class);
                    kr1.a.b.put("notify", br1.d.class);
                    kr1.a.b(new Class[]{br1.c.class});
                    kr1.a.c(new br1.a());
                    kr1.a.c(new br1.b());
                    int i = kr1.e.a.getApplicationInfo().icon;
                    yq1.c cVar = new yq1.c(bVar, aVar);
                    ar1.a aVar2 = (ar1.a) kr1.a.a(ar1.a.class);
                    if (aVar2 != null) {
                        aVar2.execute(cVar);
                    } else {
                        new Thread((Runnable) new kr1.d(cVar)).start();
                    }
                    if (zB) {
                        aEApp.registerComponentCallbacks(bVar.e);
                    }
                }
            }
            com.aliexpress.module.launcher.monitor.util.a.c("SurgeonPInit", "update, cost: %s", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)});
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    public final void init(@Nullable Application application) {
        String str;
        com.google.android.gms.common.api.internal.o0 o0Var;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "581173956")) {
            iSurgeon.surgeon$dispatch("581173956", new Object[]{this, application});
            return;
        }
        if (b.compareAndSet(false, true) && com.aliexpress.service.utils.u.a(application)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ze1.b bVarB = ze1.b.b(application);
            com.ahe.android.hybridengine.animation.m0 m0Var = new com.ahe.android.hybridengine.animation.m0();
            Context context = bVarB.b;
            ye1.a aVarC = bVarB.c(context);
            if (TextUtils.isEmpty(aVarC.b)) {
                a();
            } else {
                Context context2 = bVarB.b;
                try {
                    str = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException unused) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                if (str.equals(aVarC.b)) {
                    o0Var = new com.google.android.gms.common.api.internal.o0(bVarB, aVarC, m0Var);
                    i = aVarC.c;
                    if (i == 0) {
                        Thread thread = new Thread((Runnable) o0Var, "thread-a_a");
                        thread.setPriority(10);
                        thread.start();
                    } else if (i == 1) {
                        o0Var.run();
                    }
                } else {
                    String str2 = null;
                    try {
                        int iMyPid = Process.myPid();
                        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                            if (runningAppProcessInfo.pid == iMyPid) {
                                str2 = runningAppProcessInfo.processName;
                                break;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (TextUtils.equals(str2, context.getPackageName())) {
                        bVarB.e();
                        a();
                    } else {
                        o0Var = new com.google.android.gms.common.api.internal.o0(bVarB, aVarC, m0Var);
                        i = aVarC.c;
                        if (i == 0) {
                            Thread thread2 = new Thread((Runnable) o0Var, "thread-a_a");
                            thread2.setPriority(10);
                            thread2.start();
                        } else if (i == 1) {
                            o0Var.run();
                        }
                    }
                }
            }
            com.aliexpress.module.launcher.monitor.util.a.c("SurgeonPInit", "init, cost: %s", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)});
        }
    }
}
