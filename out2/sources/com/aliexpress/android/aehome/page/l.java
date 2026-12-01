package com.aliexpress.android.aehome.page;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.a1;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aehome.page.preload.HomePreloadManager;
import com.aliexpress.android.aehome.page.repo.HomeResult;
import com.aliexpress.android.aehome.parse.HomeCacheParser;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.view.im.ImConversationDetailContainerFragment;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final g a;

    @NotNull
    public final e0<sw.c> b;

    @NotNull
    public final e0 c;

    @NotNull
    public final e0<List<lt.d>> d;

    @NotNull
    public final e0<com.aliexpress.android.home.base.vm.b> e;

    @NotNull
    public final e0<com.aliexpress.android.home.base.vm.b> f;

    @NotNull
    public final Handler g;

    @Nullable
    public sw.b h;
    public boolean i;
    public boolean j;

    @NotNull
    public final cw.d k;

    @NotNull
    public final b l;

    @NotNull
    public final AtomicBoolean m;
    public boolean n;

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final g a;

        @NotNull
        public final rw.b b;

        @NotNull
        public final nw.a c;

        public a(g gVar) {
            rw.b bVar = new rw.b();
            nw.a aVar = new nw.a();
            this.a = gVar;
            this.b = bVar;
            this.c = aVar;
        }

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "272910653")) {
                return (T) iSurgeon.surgeon$dispatch("272910653", new Object[]{this, cls});
            }
            kotlin.jvm.internal.i.f(cls, "modelClass");
            if (cls.isAssignableFrom(l.class)) {
                return new l(this.a, this.b, this.c);
            }
            throw new IllegalArgumentException("Unknown ViewModel class: ".concat(cls.getName()));
        }
    }

    public static final class b implements g.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // com.aliexpress.android.aehome.page.g.a
        public final void a(@NotNull JSONArray jSONArray, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2127305187")) {
                iSurgeon.surgeon$dispatch("-2127305187", new Object[]{this, str, jSONArray});
                return;
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sbA = androidx.appcompat.view.a.a("[VM] onRecommendResult chunkId=", str, " floorsJson.size=");
                sbA.append(jSONArray.size());
                String string = sbA.toString();
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sbA2 = androidx.appcompat.view.a.a("[VM] onRecommendResult chunkId=", str, " floorsJson.size=");
                sbA2.append(jSONArray.size());
                sb.append(sbA2.toString());
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            l lVar = l.this;
            lVar.e1(new sw.c.f(str, jSONArray, lVar.a.m(), 8));
        }

        @Override // com.aliexpress.android.aehome.page.g.a
        public final void b(@NotNull sw.b bVar, @Nullable JSONArray jSONArray) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "47755255")) {
                iSurgeon.surgeon$dispatch("47755255", new Object[]{this, bVar, jSONArray});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "result");
            sw.c.b bVar2 = new sw.c.b(bVar);
            l lVar = l.this;
            lVar.e1(bVar2);
            lVar.c1(bVar.c());
            lVar.d1(bVar.e());
            if (jSONArray != null) {
                lVar.e1(new sw.c.f("2", jSONArray, lVar.a.m(), 8));
            }
        }

        @Override // com.aliexpress.android.aehome.page.g.a
        public final void c(@NotNull sw.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-104374891")) {
                iSurgeon.surgeon$dispatch("-104374891", new Object[]{this, bVar, Boolean.TRUE});
                return;
            }
            kotlin.jvm.internal.i.f(bVar, "result");
            l lVar = l.this;
            if (!lVar.b1(bVar)) {
                vw.e eVar = vw.e.a;
                if (eVar.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [VM] firstScreen result invalid (no floors), neither render nor stash");
                    if (eVar.g()) {
                        eVar.a().add("[VM] firstScreen result invalid (no floors), neither render nor stash");
                        return;
                    }
                    return;
                }
                return;
            }
            if (lVar.j) {
                lVar.g1(bVar);
            } else {
                lVar.h = bVar;
                vw.e eVar2 = vw.e.a;
                if (eVar2.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [VM] network arrived before view ready, stashed");
                    if (eVar2.g()) {
                        eVar2.a().add("[VM] network arrived before view ready, stashed");
                    }
                }
            }
            lVar.c1(bVar.c());
            lVar.d1(bVar.e());
        }

        @Override // com.aliexpress.android.aehome.page.g.a
        public final void onError(@NotNull String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2070708560")) {
                iSurgeon.surgeon$dispatch("2070708560", new Object[]{this, str, str2});
                return;
            }
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                String strC = com.facebook.m.c("[VM] onError code=", str, " msg=", str2);
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[VM] onError code=" + str + " msg=" + str2);
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(strC);
                }
            }
            l.this.e1(new sw.c.C0202c(str, str2));
        }
    }

    @JvmOverloads
    public l(@NotNull g gVar, @NotNull rw.b bVar, @NotNull nw.a aVar) {
        kotlin.jvm.internal.i.f(gVar, "useCase");
        kotlin.jvm.internal.i.f(bVar, "snapshotLoader");
        kotlin.jvm.internal.i.f(aVar, "cacheLoader");
        this.a = gVar;
        e0<sw.c> e0Var = new e0<>();
        this.b = e0Var;
        this.c = e0Var;
        this.d = new e0<>();
        this.e = new e0<>();
        this.f = new e0<>();
        this.g = new Handler(Looper.getMainLooper());
        cw.d dVar = new cw.d();
        dVar.a = this;
        this.k = dVar;
        this.l = new b();
        this.m = new AtomicBoolean(false);
    }

    public static void N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524573946")) {
            iSurgeon.surgeon$dispatch("-524573946", new Object[0]);
        } else {
            EventCenter.b().d(EventBean.build(EventType.build("event_snap_shot_interactive_no_delay", 102)));
        }
    }

    public static void O0(l lVar) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560003810")) {
            iSurgeon.surgeon$dispatch("-1560003810", new Object[]{lVar});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "this$0");
        nw.b bVar = nw.b.a;
        JSONObject jSONObjectD = bVar.d();
        lVar.g.post(new com.aliexpress.adc.cache.k(i, lVar, jSONObjectD != null ? lVar.a.p(jSONObjectD) : null, bVar.e()));
    }

    public static void P0(l lVar, sw.b bVar, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383254248")) {
            iSurgeon.surgeon$dispatch("-383254248", new Object[]{lVar, bVar, jSONArray});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "this$0");
        if (lVar.i) {
            return;
        }
        sw.b bVar2 = lVar.h;
        if (bVar2 != null && lVar.b1(bVar2)) {
            lVar.g1(bVar2);
            return;
        }
        if (bVar != null) {
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[VM] cache rendered (fallback IO), extras=");
                sb.append(bVar.d().size());
                sb.append(" choiceTab=");
                sb.append(bVar.c() != null);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb3 = new StringBuilder("[VM] cache rendered (fallback IO), extras=");
                sb3.append(bVar.d().size());
                sb3.append(" choiceTab=");
                System.out.println((Object) a8.a.b(sb3, bVar.c() != null, sb2));
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
            e0<sw.c> e0Var = lVar.b;
            e0Var.m(new sw.c.a(bVar));
            lVar.c1(bVar.c());
            if (jSONArray != null && !jSONArray.isEmpty()) {
                if (eVar.f()) {
                    String str = "[VM] dispatch cached recommend chunk (fallback IO) size=" + jSONArray.size();
                    StringBuilder sb4 = new StringBuilder("HomeFlowLog_New: ");
                    sb4.append("[VM] dispatch cached recommend chunk (fallback IO) size=" + jSONArray.size());
                    System.out.println((Object) sb4.toString());
                    if (eVar.g()) {
                        eVar.a().add(str);
                    }
                }
                e0Var.m(new sw.c.f("2", jSONArray, null, 4));
            }
        } else {
            vw.e eVar2 = vw.e.a;
            if (eVar2.f()) {
                System.out.println((Object) "HomeFlowLog_New: [VM] no cache available, keep waiting for network");
                if (eVar2.g()) {
                    eVar2.a().add("[VM] no cache available, keep waiting for network");
                }
            }
        }
        lVar.W0();
    }

    public static void S0(l lVar, sw.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "832588223")) {
            iSurgeon.surgeon$dispatch("832588223", new Object[]{lVar, cVar});
        } else {
            kotlin.jvm.internal.i.f(lVar, "this$0");
            lVar.b.m(cVar);
        }
    }

    public static void T0(l lVar, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1448902772")) {
            iSurgeon.surgeon$dispatch("1448902772", new Object[]{lVar, Long.valueOf(j)});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "this$0");
        if (lVar.m.compareAndSet(false, true)) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                String str = "[VM] cache step triggered by fallback timeout (INTERACTIVE event missed) set=1000ms actual=" + jCurrentTimeMillis + "ms";
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[VM] cache step triggered by fallback timeout (INTERACTIVE event missed) set=1000ms actual=" + jCurrentTimeMillis + "ms");
                System.out.println((Object) sb.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
            lVar.i1();
        }
    }

    public static void U0(l lVar, fw.b bVar, HomeResult homeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441594845")) {
            iSurgeon.surgeon$dispatch("-441594845", new Object[]{lVar, bVar, homeResult});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "this$0");
        if (homeResult instanceof HomeResult.b) {
            lVar.e1(new sw.c.d(bVar.b(), ((HomeResult.b) homeResult).a(), null, bVar.c()));
        } else if (homeResult instanceof HomeResult.a) {
            lVar.e1(new sw.c.d(bVar.b(), null, ((HomeResult.a) homeResult).b(), bVar.c()));
        }
    }

    public static void j1(l lVar, String str) {
        lVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-111923747")) {
            iSurgeon.surgeon$dispatch("-111923747", new Object[]{lVar, str, true});
        } else {
            lVar.k.d(str);
        }
    }

    public final void V0() {
        List<IAncItemModel> listA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "83597778")) {
            iSurgeon.surgeon$dispatch("83597778", new Object[]{this});
            return;
        }
        this.j = true;
        this.n = false;
        this.m.set(false);
        vw.e eVar = vw.e.a;
        rw.b.a aVarP = eVar.d() ? HomePreloadManager.a.p() : null;
        if (eVar.f()) {
            StringBuilder sb = new StringBuilder("[VM] dispatchRenderFlow snapshotAvailable=");
            sb.append(aVarP != null);
            sb.append(" + pendingNetwork=");
            sb.append(this.h != null);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            StringBuilder sb3 = new StringBuilder("[VM] dispatchRenderFlow snapshotAvailable=");
            sb3.append(aVarP != null);
            sb3.append(" + pendingNetwork=");
            System.out.println((Object) a8.a.b(sb3, this.h != null, sb2));
            if (eVar.g()) {
                eVar.a().add(string);
            }
        }
        e0<sw.c> e0Var = this.b;
        if (aVarP == null || (listA = aVarP.a()) == null || !(!listA.isEmpty())) {
            if (nw.b.a.c()) {
                i1();
                return;
            } else {
                e0Var.m(sw.c.g.a);
                W0();
                return;
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1752645807");
        Handler handler = this.g;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1752645807", new Object[]{this, aVarP});
        } else {
            List<IAncItemModel> listA2 = aVarP.a();
            List<AHETemplateItem> listB = aVarP.b();
            EmptyList emptyList = EmptyList.INSTANCE;
            xv.a aVar = new xv.a(InitSecurityBridge.BLANK_STRING, listA2, listB, emptyList);
            sw.d dVar = new sw.d(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, i0.e());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("home.floorList", aVar);
            kotlin.l lVar = kotlin.l.a;
            e0Var.m(new sw.c.e(new sw.b(dVar, emptyList, linkedHashMap, linkedHashMap2, aVarP.b(), 96)));
            x40.e.a.f1();
            o40.j.a.t1(System.currentTimeMillis());
            if (eVar.f()) {
                String str = "[VM] renderSnapshotFromMemory done, floors=" + aVarP.a().size();
                StringBuilder sb4 = new StringBuilder("HomeFlowLog_New: ");
                sb4.append("[VM] renderSnapshotFromMemory done, floors=" + aVarP.a().size());
                System.out.println((Object) sb4.toString());
                if (eVar.g()) {
                    eVar.a().add(str);
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "949743440")) {
                iSurgeon3.surgeon$dispatch("949743440", new Object[]{this});
            } else {
                handler.postDelayed(new i(), 200L);
            }
        }
        if (eVar.e()) {
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [VM] cache render disabled, keep snapshot");
                if (eVar.g()) {
                    eVar.a().add("[VM] cache render disabled, keep snapshot");
                    return;
                }
                return;
            }
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-486429503")) {
            iSurgeon4.surgeon$dispatch("-486429503", new Object[]{this});
        } else {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            handler.postDelayed(new Runnable() { // from class: com.aliexpress.android.aehome.page.k
                @Override // java.lang.Runnable
                public final void run() {
                    l.T0(this.a, jCurrentTimeMillis);
                }
            }, 1000L);
        }
    }

    public final void W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-404716272")) {
            iSurgeon.surgeon$dispatch("-404716272", new Object[]{this});
            return;
        }
        if (this.n) {
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [VM] fire network skipped (already sent this dispatch)");
                if (eVar.g()) {
                    eVar.a().add("[VM] fire network skipped (already sent this dispatch)");
                    return;
                }
                return;
            }
            return;
        }
        this.n = true;
        vw.e eVar2 = vw.e.a;
        if (eVar2.f()) {
            System.out.println((Object) "HomeFlowLog_New: [VM] fire network now (post-render)");
            if (eVar2.g()) {
                eVar2.a().add("[VM] fire network now (post-render)");
            }
        }
        this.a.l(this.l);
    }

    @NotNull
    public final e0<com.aliexpress.android.home.base.vm.b> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "180155800") ? (e0) iSurgeon.surgeon$dispatch("180155800", new Object[]{this}) : this.f;
    }

    @NotNull
    public final e0<com.aliexpress.android.home.base.vm.b> Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-881208061") ? (e0) iSurgeon.surgeon$dispatch("-881208061", new Object[]{this}) : this.e;
    }

    @NotNull
    public final e0<List<lt.d>> Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1493599964") ? (e0) iSurgeon.surgeon$dispatch("1493599964", new Object[]{this}) : this.d;
    }

    @NotNull
    public final LiveData<sw.c> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1165928616") ? (LiveData) iSurgeon.surgeon$dispatch("1165928616", new Object[]{this}) : this.c;
    }

    public final boolean b1(sw.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378111656")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("378111656", new Object[]{this, bVar})).booleanValue();
        }
        com.aliexpress.android.aehome.modules.base.b bVar2 = bVar.d().get("home.floorList");
        xv.a aVar = bVar2 instanceof xv.a ? (xv.a) bVar2 : null;
        return (aVar == null || aVar.b().isEmpty()) ? false : true;
    }

    public final void c1(com.aliexpress.android.home.base.vm.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-101591957")) {
            iSurgeon.surgeon$dispatch("-101591957", new Object[]{this, bVar});
        } else {
            this.e.m(bVar);
            this.f.m(bVar);
        }
    }

    public final void d1(@NotNull List<? extends lt.d> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319239078")) {
            iSurgeon.surgeon$dispatch("-1319239078", new Object[]{this, list});
        } else {
            kotlin.jvm.internal.i.f(list, "floorList");
            this.d.m(list);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531138175")) {
            iSurgeon.surgeon$dispatch("531138175", new Object[]{this});
            return;
        }
        vw.e eVar = vw.e.a;
        boolean zB = eVar.b();
        if (eVar.f()) {
            String strA = androidx.work.impl.utils.d.a("[VM] refresh enter (no skeleton) cdn=", zB);
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[VM] refresh enter (no skeleton) cdn=" + zB);
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(strA);
            }
        }
        b bVar = this.l;
        g gVar = this.a;
        if (zB) {
            gVar.k(bVar);
        } else {
            gVar.r(bVar);
        }
    }

    public final void e1(sw.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-939782609")) {
            iSurgeon.surgeon$dispatch("-939782609", new Object[]{this, cVar});
        } else {
            this.g.post(new androidx.profileinstaller.h(this, cVar, 3));
        }
    }

    public final void f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1738431865")) {
            iSurgeon.surgeon$dispatch("-1738431865", new Object[]{this});
        } else {
            this.k.b();
        }
    }

    public final void g1(sw.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303791459")) {
            iSurgeon.surgeon$dispatch("-303791459", new Object[]{this, bVar});
            return;
        }
        this.i = true;
        this.h = null;
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String str = "[VM] renderNetworkFirstScreen extras=" + bVar.d().size();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[VM] renderNetworkFirstScreen extras=" + bVar.d().size());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
        this.b.m(new sw.c.b(bVar));
    }

    public final void h1(@NotNull fw.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662170257")) {
            iSurgeon.surgeon$dispatch("662170257", new Object[]{this, bVar});
            return;
        }
        JSONObject jSONObject = bVar.a().get("tppParams");
        String jSONString = jSONObject != null ? jSONObject.toJSONString() : null;
        JSONObject jSONObject2 = bVar.a().get("categoryNavTppParams");
        String jSONString2 = jSONObject2 != null ? jSONObject2.toJSONString() : null;
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String str = "[VM] requestRecommendSubTab pos=" + bVar.b() + " refresh=" + bVar.c();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[VM] requestRecommendSubTab pos=" + bVar.b() + " refresh=" + bVar.c());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
        this.a.q(jSONString, jSONString2, new j(this, bVar));
    }

    public final void i1() {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587324621")) {
            iSurgeon.surgeon$dispatch("587324621", new Object[]{this});
            return;
        }
        vw.e eVar = vw.e.a;
        if (eVar.e() || this.i) {
            return;
        }
        sw.b bVar = this.h;
        if (bVar != null && b1(bVar)) {
            g1(bVar);
            return;
        }
        HomePreloadManager homePreloadManager = HomePreloadManager.a;
        if (homePreloadManager.b() == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1919670072")) {
                iSurgeon2.surgeon$dispatch("-1919670072", new Object[]{this});
                return;
            } else {
                new Thread(new Runnable() { // from class: com.aliexpress.android.aehome.page.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                l.O0((l) this);
                                break;
                            case 1:
                                ((ImConversationDetailContainerFragment.e) this).a.T2(true);
                                break;
                            case 2:
                                j51.a.a((Application) this);
                                break;
                            default:
                                tw0.a.b((tw0.a) this);
                                break;
                        }
                    }
                }, "home-cache-fallback").start();
                return;
            }
        }
        JSONObject jSONObjectB = homePreloadManager.b();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-263730955")) {
            iSurgeon3.surgeon$dispatch("-263730955", new Object[]{this, jSONObjectB});
            return;
        }
        sw.b bVarE = jSONObjectB != null ? HomeCacheParser.a.e(jSONObjectB) : null;
        if (bVarE == null) {
            W0();
            return;
        }
        if (eVar.f()) {
            String str = "[VM] cache rendered from preload (pre-parsed), extras=" + bVarE.d().size();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[VM] cache rendered from preload (pre-parsed), extras=" + bVarE.d().size());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
        this.b.m(new sw.c.a(bVarE));
        c1(bVarE.c());
        W0();
    }

    public final void m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1195436144")) {
            iSurgeon.surgeon$dispatch("1195436144", new Object[]{this});
            return;
        }
        vw.e eVar = vw.e.a;
        if (!eVar.e() && this.m.compareAndSet(false, true)) {
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [VM] cache step triggered after HOME_UI_INTERACTIVE_NO_DELAY_EVENT");
                if (eVar.g()) {
                    eVar.a().add("[VM] cache step triggered after HOME_UI_INTERACTIVE_NO_DELAY_EVENT");
                }
            }
            i1();
        }
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034711053")) {
            iSurgeon.surgeon$dispatch("2034711053", new Object[]{this});
        } else {
            super.onCleared();
            HomePreloadManager.a.e();
        }
    }
}
