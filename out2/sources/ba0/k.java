package ba0;

import aa0.x;
import android.taobao.windvane.extra.uc.v;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpresshd.home.manager.TabBarDecoratorDelegate;
import com.alibaba.aliexpresshd.home.ui.view.ActivityTabMainNew;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.module.home.kr.tab.AsyncTabBarManager;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.message.service.widgets.MsgRemindView;
import com.google.android.material.tabs.TabLayout;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nHomePagePreload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomePagePreload.kt\ncom/aliexpress/app/optimize/startup/polymer/preload/HomePagePreload\n+ 2 HomeFlowLog.kt\ncom/aliexpress/android/home/base/monitor/HomeFlowLog\n*L\n1#1,203:1\n31#2,8:204\n31#2,8:212\n31#2,8:220\n31#2,8:228\n31#2,8:236\n*S KotlinDebug\n*F\n+ 1 HomePagePreload.kt\ncom/aliexpress/app/optimize/startup/polymer/preload/HomePagePreload\n*L\n49#1:204,8\n55#1:212,8\n157#1:220,8\n160#1:228,8\n68#1:236,8\n*E\n"})
public final class k extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AtomicBoolean a = new AtomicBoolean(false);

    @NotNull
    public final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public final AtomicBoolean d = new AtomicBoolean(false);

    public static void e(k kVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1297758054")) {
            iSurgeon.surgeon$dispatch("-1297758054", new Object[]{kVar});
            return;
        }
        try {
            f20.a.b(com.aidc.immortal.a.a).c(2131558527, new ActivityTabMainNew.a());
            kVar.k();
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
    }

    public static void f(k kVar, View view, int i) {
        Object obj;
        TabLayout tabLayout;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        kotlin.l lVar = null;
        if (InstrumentAPI.support(iSurgeon, "128018281")) {
            iSurgeon.surgeon$dispatch("128018281", new Object[]{kVar, view, Integer.valueOf(i), null});
        }
        switch (i) {
            case 2131558527:
                o40.j jVar = o40.j.a;
                jVar.i2("asyncInflateMainXml");
                kVar.getClass();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "-823704351")) {
                    try {
                        jVar.j2("asyncInflate_inflateMenu");
                        lVar = view != null ? (BottomNavigationView) view.findViewById(2131365176) : null;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (lVar != null) {
                            TabBarDecoratorDelegate.n.a(lVar);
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
                } else {
                    iSurgeon2.surgeon$dispatch("-823704351", new Object[]{kVar, view});
                }
                break;
            case 2131559626:
            case 2131559959:
            case 2131560888:
                kVar.getClass();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon3, "-1317376518")) {
                    if (view != null) {
                        try {
                            tabLayout = (TabLayout) view.findViewById(2131363803);
                        } catch (Throwable th3) {
                            obj2 = Result.constructor-impl(kotlin.g.a(th3));
                        }
                    } else {
                        tabLayout = null;
                    }
                    if (tabLayout != null) {
                        o40.j jVar2 = o40.j.a;
                        jVar2.j2("asyncInflate_bindTab");
                        AsyncTabBarManager.a.r(tabLayout);
                        jVar2.i2("asyncInflate_bindTab");
                        lVar = kotlin.l.a;
                    }
                    obj2 = Result.constructor-impl(lVar);
                    Throwable th4 = Result.exceptionOrNull-impl(obj2);
                    if (th4 != null) {
                        th4.printStackTrace();
                    }
                } else {
                    iSurgeon3.surgeon$dispatch("-1317376518", new Object[]{kVar, view});
                }
                break;
        }
    }

    public static void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "46006956")) {
            iSurgeon.surgeon$dispatch("46006956", new Object[0]);
        } else {
            xq0.l.a.e();
        }
    }

    public static void h() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131929982")) {
            iSurgeon.surgeon$dispatch("-2131929982", new Object[0]);
            return;
        }
        try {
            f20.c cVarB = f20.a.b(com.aidc.immortal.a.a);
            kotlin.jvm.internal.i.c(cVarB);
            pq0.a.b(cVarB);
            TabBarDecoratorDelegate.n.d(cVarB);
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-224777259")) {
            iSurgeon.surgeon$dispatch("-224777259", new Object[0]);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        vq0.c cVar = vq0.c.a;
        JSONArray jSONArrayA = cVar.a();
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
            cVar.c(jSONArrayA);
        }
    }

    @Override // ba0.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1115165352")) {
            iSurgeon.surgeon$dispatch("1115165352", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "-1228046440")) {
            iSurgeon.surgeon$dispatch("-1228046440", new Object[]{this});
        }
    }

    @Override // ba0.a
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1645041531")) {
            iSurgeon.surgeon$dispatch("1645041531", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon2, "1795732617")) {
            iSurgeon2.surgeon$dispatch("1795732617", new Object[]{this});
        } else if (x40.e.a.k() && this.b.compareAndSet(false, true)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-597680775")) {
                iSurgeon3.surgeon$dispatch("-597680775", new Object[]{this});
            } else {
                f20.b bVar = new f20.b();
                f20.a.c(com.aidc.immortal.a.a, bVar);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-474825398")) {
                    iSurgeon4.surgeon$dispatch("-474825398", new Object[]{this, bVar});
                } else {
                    jVar.j2("asyncInflateMainXml");
                    bVar.b(new j(this));
                }
                Thread thread = new Thread(new h(this, 0));
                thread.setPriority(10);
                thread.setName("home_inflate_1");
                thread.start();
                Thread thread2 = new Thread(new i());
                thread2.setPriority(10);
                thread2.setName("home_inflate_2");
                thread2.start();
            }
        }
        com.aliexpress.module.home.kr.tab.c.a.d();
    }

    @Override // ba0.a
    public final void d() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1077800155")) {
            iSurgeon.surgeon$dispatch("1077800155", new Object[]{this});
            return;
        }
        this.c.set(true);
        j();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-570194426")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-570194426", new Object[]{this})).booleanValue();
        } else if (x40.e.a.a0() && a41.a.b.d() < 4) {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            Thread thread = new Thread(new x(1));
            thread.setName("home_painter_data_parser");
            thread.setPriority(5);
            thread.start();
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85761181")) {
            iSurgeon.surgeon$dispatch("-85761181", new Object[]{this});
            return;
        }
        if (this.d.get() && this.c.get() && this.a.compareAndSet(false, true)) {
            Thread thread = new Thread(new g(0));
            thread.setPriority(10);
            thread.setName("home_dx_data_parser");
            thread.start();
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-291434737")) {
            iSurgeon.surgeon$dispatch("-291434737", new Object[]{this});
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
