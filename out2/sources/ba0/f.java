package ba0;

import android.taobao.windvane.extra.uc.v;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpresshd.home.manager.TabBarDecoratorDelegate;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.view.ActivityTabMainNew;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.page.preload.HomePreloadManager;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.module.home.kr.tab.AsyncTabBarManager;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.message.service.widgets.MsgRemindView;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nHarnessHomePagePreload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HarnessHomePagePreload.kt\ncom/aliexpress/app/optimize/startup/polymer/preload/HarnessHomePagePreload\n+ 2 HomeFlowLog.kt\ncom/aliexpress/android/home/base/monitor/HomeFlowLog\n*L\n1#1,200:1\n31#2,8:201\n31#2,8:209\n31#2,8:217\n31#2,8:225\n31#2,8:233\n*S KotlinDebug\n*F\n+ 1 HarnessHomePagePreload.kt\ncom/aliexpress/app/optimize/startup/polymer/preload/HarnessHomePagePreload\n*L\n46#1:201,8\n52#1:209,8\n154#1:217,8\n157#1:225,8\n65#1:233,8\n*E\n"})
public final class f extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AtomicBoolean a = new AtomicBoolean(false);

    @NotNull
    public final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public final AtomicBoolean d = new AtomicBoolean(false);

    public static void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-458873722")) {
            iSurgeon.surgeon$dispatch("-458873722", new Object[0]);
        } else {
            HomePreloadManager.a.h();
        }
    }

    public static void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074463697")) {
            iSurgeon.surgeon$dispatch("-1074463697", new Object[0]);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        tw.f fVar = tw.f.a;
        JSONArray jSONArrayA = fVar.a();
        o40.h hVar = o40.h.a;
        String strC0 = o40.j.a.c0();
        if (hVar.c()) {
            StringBuilder sbB = v.b(strC0, ": ");
            sbB.append("lifecycle--图片缓存数据加载耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis));
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                hVar.a().add("lifecycle--图片缓存数据加载耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
        if ((jSONArrayA != null ? jSONArrayA.size() : 0) > 0) {
            fVar.c(jSONArrayA);
        }
    }

    public static void g(f fVar, View view, int i) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261850233")) {
            iSurgeon.surgeon$dispatch("-1261850233", new Object[]{fVar, view, Integer.valueOf(i), null});
            return;
        }
        if (i != 2131558527) {
            return;
        }
        o40.j jVar = o40.j.a;
        jVar.i2("asyncInflateMainXml");
        fVar.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-192398905")) {
            iSurgeon2.surgeon$dispatch("-192398905", new Object[]{fVar, view});
            return;
        }
        try {
            jVar.j2("asyncInflate_inflateMenu");
            BottomNavigationView bottomNavigationView = view != null ? (BottomNavigationView) view.findViewById(2131365176) : null;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (bottomNavigationView != null) {
                TabBarDecoratorDelegate.n.a(bottomNavigationView);
            }
            jVar.i2("asyncInflate_inflateMenu");
            o40.h hVar = o40.h.a;
            String strC0 = jVar.c0();
            if (hVar.c()) {
                StringBuilder sb = new StringBuilder();
                sb.append(strC0);
                sb.append(": ");
                sb.append("asyncInflater main bottom inflateMenu cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
                System.out.println((Object) sb.toString());
                if (hVar.d()) {
                    hVar.a().add("asyncInflater main bottom inflateMenu cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            }
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            q40.b.a.a("asyncInflate", "main_view_bottom_menu", th2.getMessage());
            o40.h hVar2 = o40.h.a;
            String strC1 = o40.j.a.c0();
            if (hVar2.c()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th2, new StringBuilder("catch exception: asyncInflater main bottom menu fail: "), v.b(strC1, ": ")));
                if (hVar2.d()) {
                    hVar2.a().add("catch exception: asyncInflater main bottom menu fail: " + th2.getMessage());
                }
            }
        }
    }

    public static void h(f fVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1771157715")) {
            iSurgeon.surgeon$dispatch("-1771157715", new Object[]{fVar});
            return;
        }
        try {
            f20.a.b(com.aidc.immortal.a.a).c(2131558527, new ActivityTabMainNew.a());
            fVar.k();
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public static void i() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-969632140")) {
            iSurgeon.surgeon$dispatch("-969632140", new Object[0]);
            return;
        }
        try {
            f20.c cVarB = f20.a.b(com.aidc.immortal.a.a);
            TabBarDecoratorDelegate.a aVar = TabBarDecoratorDelegate.n;
            kotlin.jvm.internal.i.c(cVarB);
            aVar.d(cVarB);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    @Override // ba0.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949321202")) {
            iSurgeon.surgeon$dispatch("-1949321202", new Object[]{this});
            return;
        }
        o40.h hVar = o40.h.a;
        String strC0 = o40.j.a.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": LauncherSDKInitCallback onAHEInit finish"));
            if (hVar.d()) {
                hVar.a().add("LauncherSDKInitCallback onAHEInit finish");
            }
        }
        this.d.set(true);
        xq0.l.a.f();
        j();
    }

    @Override // ba0.a
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1754791426")) {
            iSurgeon.surgeon$dispatch("-1754791426", new Object[]{this});
        }
    }

    @Override // ba0.a
    public final void c() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1273939103")) {
            iSurgeon.surgeon$dispatch("-1273939103", new Object[]{this});
            return;
        }
        o40.h hVar = o40.h.a;
        o40.j jVar = o40.j.a;
        String strC0 = jVar.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": onPagePreload"));
            if (hVar.d()) {
                hVar.a().add("onPagePreload");
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1285929955")) {
            iSurgeon2.surgeon$dispatch("1285929955", new Object[]{this});
            return;
        }
        if (x40.e.a.k() && this.b.compareAndSet(false, true)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-456707885")) {
                iSurgeon3.surgeon$dispatch("-456707885", new Object[]{this});
                return;
            }
            f20.b bVar = new f20.b();
            f20.a.c(com.aidc.immortal.a.a, bVar);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "341395888")) {
                iSurgeon4.surgeon$dispatch("341395888", new Object[]{this, bVar});
            } else {
                jVar.j2("asyncInflateMainXml");
                bVar.b(new e(this));
            }
            Thread thread = new Thread(new b(this, i));
            thread.setPriority(10);
            thread.setName("home_inflate_1");
            thread.start();
            Thread thread2 = new Thread(new aa0.c(1));
            thread2.setPriority(10);
            thread2.setName("home_inflate_2");
            thread2.start();
        }
    }

    @Override // ba0.a
    public final void d() {
        boolean zBooleanValue = true;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551055169")) {
            iSurgeon.surgeon$dispatch("551055169", new Object[]{this});
            return;
        }
        this.c.set(true);
        j();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "980427232")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("980427232", new Object[]{this})).booleanValue();
        } else if (!x40.e.a.a0() || a41.a.b.d() >= 4) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            Thread thread = new Thread(new Runnable() { // from class: ba0.d
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            f.f();
                            break;
                        default:
                            MainActivity.G();
                            break;
                    }
                }
            });
            thread.setName("home_painter_data_parser");
            thread.setPriority(5);
            thread.start();
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "518448201")) {
            iSurgeon.surgeon$dispatch("518448201", new Object[]{this});
            return;
        }
        if (this.d.get() && this.c.get() && this.a.compareAndSet(false, true)) {
            Thread thread = new Thread(new c());
            thread.setPriority(10);
            thread.setName("home_dx_data_parser");
            thread.start();
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-818179723")) {
            iSurgeon.surgeon$dispatch("-818179723", new Object[]{this});
            return;
        }
        try {
            TabBarDecoratorDelegate.n.e();
            ContextCompat.c.b(com.aidc.immortal.a.a, 2131230809);
            ContextCompat.c.b(com.aidc.immortal.a.a, 2131233151);
            ContextCompat.c.b(com.aidc.immortal.a.a, 2131100987);
            ContextCompat.c.b(com.aidc.immortal.a.a, 2131232011);
            AsyncTabBarManager asyncTabBarManager = AsyncTabBarManager.a;
            MsgRemindView msgRemindViewBuildLocalizeMsgViewWithContext = com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).buildLocalizeMsgViewWithContext(com.aidc.immortal.a.a);
            asyncTabBarManager.v(msgRemindViewBuildLocalizeMsgViewWithContext instanceof MsgRemindView ? msgRemindViewBuildLocalizeMsgViewWithContext : null);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
