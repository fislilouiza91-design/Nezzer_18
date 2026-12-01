package y90;

import aa0.s0;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.q;
import ba0.m;
import com.alibaba.aliexpresshd.home.ui.k0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitApm;
import com.aliexpress.app.init.tasks.InitPoplayer;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.app.optimize.startup.tasks.InitCookieManager;
import com.aliexpress.app.optimize.startup.tasks.InitCrashReport;
import com.aliexpress.app.optimize.startup.tasks.InitNetworkStrategy;
import com.aliexpress.app.optimize.startup.tasks.InitTNet;
import com.aliexpress.app.optimize.startup.tasks.SecurityManager;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.wish.repository.e;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.taobao.android.job.core.task.Task;
import dh0.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t90.h;
import tu1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nHighPriorityTaskManger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HighPriorityTaskManger.kt\ncom/aliexpress/app/optimize/startup/highpriority/HighPriorityTaskManger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,221:1\n1869#2,2:222\n1869#2,2:224\n*S KotlinDebug\n*F\n+ 1 HighPriorityTaskManger.kt\ncom/aliexpress/app/optimize/startup/highpriority/HighPriorityTaskManger\n*L\n165#1:222,2\n192#1:224,2\n*E\n"})
public final class c implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public static Boolean e;

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final ArrayList<String> b = new ArrayList<>();

    @NotNull
    public static final AtomicInteger c = new AtomicInteger(0);

    @NotNull
    public static final AtomicBoolean d = new AtomicBoolean(false);

    @NotNull
    public static String f = "0";

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1822673657")) {
            iSurgeon.surgeon$dispatch("-1822673657", new Object[0]);
        } else {
            hc.b.a.a();
        }
    }

    public static void b(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1765318117")) {
            iSurgeon.surgeon$dispatch("1765318117", new Object[]{str});
            return;
        }
        try {
            Task taskZ = tr0.a.a.z(str);
            obj = Result.constructor-impl(taskZ != null ? (Void) taskZ.execute() : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public static void c(String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565510742")) {
            iSurgeon.surgeon$dispatch("565510742", new Object[]{str});
            return;
        }
        try {
            Task taskZ = tr0.a.a.z(str);
            obj = Result.constructor-impl(taskZ != null ? (Void) taskZ.execute() : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public static void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-652744934")) {
            iSurgeon.surgeon$dispatch("-652744934", new Object[0]);
        } else {
            a.e();
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454151965")) {
            iSurgeon.surgeon$dispatch("-1454151965", new Object[]{this});
            return;
        }
        if (d.compareAndSet(false, true)) {
            o.b.b(new com.aliexpress.module.home.kr.tab.b(2));
            tu1.c cVarB = tu1.c.b();
            synchronized (cVarB) {
                try {
                    List list = (List) cVarB.b.get(this);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            List list2 = (List) cVarB.a.get((Class) it.next());
                            if (list2 != null) {
                                int size = list2.size();
                                int i = 0;
                                while (i < size) {
                                    l lVar = (l) list2.get(i);
                                    if (lVar.a == this) {
                                        lVar.c = false;
                                        list2.remove(i);
                                        i--;
                                        size--;
                                    }
                                    i++;
                                }
                            }
                        }
                        cVarB.b.remove(this);
                    } else {
                        c.class.toString();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "471121711")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("471121711", new Object[]{this})).booleanValue();
        }
        if (e == null) {
            m.a aVar = m.a;
            qr0.m mVarP = tr0.a.a.p();
            e = Boolean.valueOf((!aVar.c(mVarP != null ? mVarP.a() : null) || yu0.c.h() || com.aliexpress.module.navigation.l.q().v()) ? false : true);
        }
        Boolean bool = e;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void g(@NotNull BaseInitApplication baseInitApplication) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2107528891")) {
            iSurgeon.surgeon$dispatch("-2107528891", new Object[]{this, baseInitApplication});
            return;
        }
        i.f(baseInitApplication, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "352125659");
        ArrayList<String> arrayList = b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("352125659", new Object[]{this, baseInitApplication});
        } else {
            if (!f() && !yu0.c.h() && StartupAB.G().z()) {
                s0.a.a(baseInitApplication);
            }
            tr0.a.b bVar = tr0.a.a;
            bVar.V(new pr0.d());
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-391807551")) {
                iSurgeon3.surgeon$dispatch("-391807551", new Object[]{this});
            } else {
                if (!StartupAB.G().w()) {
                    arrayList.add(InitCrashReport.TAG);
                }
                boolean zF = f();
                bVar.C(zF);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1185725748")) {
                    zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-1185725748", new Object[]{this})).booleanValue();
                } else {
                    int iA = a41.a.b.a();
                    zBooleanValue = !i.a(f, "0") ? !i.a(f, "1") ? i.a(f, "2") && (iA == 2 || iA == 1 || iA == 0) : iA == 2 || iA == 1 : iA != 2;
                }
                boolean z = zBooleanValue && zF;
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "506035769")) {
                    iSurgeon5.surgeon$dispatch("506035769", new Object[]{this});
                } else {
                    EventCenter.b().e(this, new EventType[]{EventType.build("home_event_ui_draw_no_delay", 200)});
                    new Handler(Looper.getMainLooper()).postDelayed(new e(2), 2000L);
                }
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-2105228016")) {
                    iSurgeon6.surgeon$dispatch("-2105228016", new Object[]{this, Boolean.valueOf(z)});
                } else {
                    r90.b.g = z;
                    if (z) {
                        hc.b.a.c();
                    }
                    if (!z) {
                        arrayList.add(SecurityManager.TAG);
                        if (!f()) {
                            arrayList.add(InitTNet.TAG);
                            arrayList.add(InitNetworkStrategy.TAG);
                            arrayList.add("InitSessionCenter");
                        }
                        arrayList.add("InitNetworkSDK");
                        arrayList.add("InitNetworkCombine");
                    }
                }
                q.e("InitPainterCombine", "InitUTCombine", "InitGABTest", "InitAHE", arrayList);
                q.e(InitApm.TAG, InitPoplayer.TAG, "InitSplitCompatNew", "InitHighPriorityTaskCombine", arrayList);
                arrayList.add("InitHighPriorityTaskCombineStage2");
                arrayList.add("InitPagePreload");
            }
            com.alibaba.droid.ripper.d dVar = com.alibaba.droid.ripper.d.f;
            if (dVar.b == null) {
                dVar.b = baseInitApplication;
            }
            h hVar = h.a;
            AEApp aEApp = baseInitApplication instanceof AEApp ? (AEApp) baseInitApplication : null;
            hVar.p(baseInitApplication, aEApp != null ? aEApp.getStartTime() : System.currentTimeMillis());
        }
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            Thread thread = new Thread((Runnable) new k0(it.next(), 7));
            thread.setPriority(10);
            thread.setName("high_priority_" + c.incrementAndGet());
            thread.start();
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2071917643")) {
            iSurgeon.surgeon$dispatch("2071917643", new Object[]{this});
            return;
        }
        ArrayList<String> arrayList = new ArrayList();
        if (!f() && !StartupAB.G().i()) {
            arrayList.add(InitCookieManager.TAG);
        }
        if (StartupAB.G().w()) {
            arrayList.add(InitCrashReport.TAG);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        for (final String str : arrayList) {
            Thread thread = new Thread(new Runnable() { // from class: y90.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.c(str);
                }
            });
            thread.setPriority(10);
            thread.setName("high_priority_" + c.incrementAndGet());
            thread.start();
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1963829142")) {
            iSurgeon.surgeon$dispatch("1963829142", new Object[]{this, "0"});
        } else {
            f = "0";
        }
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1931909572")) {
            iSurgeon.surgeon$dispatch("-1931909572", new Object[]{this, eventBean});
        } else {
            e();
        }
    }
}
