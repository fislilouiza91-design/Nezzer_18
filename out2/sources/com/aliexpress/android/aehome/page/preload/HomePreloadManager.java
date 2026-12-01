package com.aliexpress.android.aehome.page.preload;

import android.content.Context;
import android.graphics.Bitmap;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.animation.m0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.snapshot.AncSnapshotManager;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.aehome.modules.topBar.usecase.TopBarUseCase;
import com.aliexpress.android.aehome.parse.HomeCacheParser;
import com.aliexpress.android.aehome.widget.HomeAHEEngineProvider;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.aesearch.service.recommend.IRecommendModuleService;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.component.photopicker.m;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import lt.d;
import lw.g;
import lw.h;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qv.c;
import rw.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomePreloadManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final HomePreloadManager a = new HomePreloadManager();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean d = new AtomicBoolean(false);

    @NotNull
    public static final AtomicBoolean e = new AtomicBoolean(false);

    @NotNull
    public static final e f = f.b(new a<AHEngine>() { // from class: com.aliexpress.android.aehome.page.preload.HomePreloadManager$templatePrefetchEngine$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final AHEngine m274invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1112201209")) {
                return (AHEngine) iSurgeon.surgeon$dispatch("-1112201209", new Object[]{this});
            }
            HomeAHEEngineProvider homeAHEEngineProvider = new HomeAHEEngineProvider();
            x0 x0VarA = homeAHEEngineProvider.a();
            homeAHEEngineProvider.c(x0VarA);
            return x0VarA.h();
        }
    });

    @NotNull
    public static final c g = new c(new m0());

    @Nullable
    public static volatile iw.c h;

    @Nullable
    public static volatile lw.e i;

    @Nullable
    public static volatile b.a j;

    @Nullable
    public static volatile nt.f k;

    @Nullable
    public static volatile JSONObject l;

    @Nullable
    public static volatile sw.b m;

    @Nullable
    public static volatile JSONArray n;

    @Nullable
    public static volatile g o;

    public static void a(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525633167")) {
            iSurgeon.surgeon$dispatch("-1525633167", new Object[]{list});
            return;
        }
        Context applicationContext = com.aidc.immortal.a.a.getApplicationContext();
        HomePreloadManager homePreloadManager = a;
        homePreloadManager.getClass();
        ISurgeon iSurgeon2 = $surgeonFlag;
        AHEngine aHEngine = InstrumentAPI.support(iSurgeon2, "2139700413") ? (AHEngine) iSurgeon2.surgeon$dispatch("2139700413", new Object[]{homePreloadManager}) : (AHEngine) f.getValue();
        if (aHEngine != null) {
            aHEngine.g(applicationContext, list, (j4.a) null);
        }
    }

    @Nullable
    public final JSONObject b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1831045850") ? (JSONObject) iSurgeon.surgeon$dispatch("-1831045850", new Object[]{this}) : l;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088013572")) {
            iSurgeon.surgeon$dispatch("1088013572", new Object[]{this});
        } else {
            k = null;
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1932435544")) {
            iSurgeon.surgeon$dispatch("1932435544", new Object[]{this});
        } else {
            h = null;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875298978")) {
            iSurgeon.surgeon$dispatch("1875298978", new Object[]{this});
        } else {
            j = null;
        }
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721381015")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1721381015", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void g(List<? extends AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760544855")) {
            iSurgeon.surgeon$dispatch("-760544855", new Object[]{this, list});
        } else if (vw.e.a.c() || x40.c.a.i("enableHomeAheTemplatePrefetchV2", true)) {
            g.a(list);
        }
    }

    public final void h() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-677051742")) {
            iSurgeon.surgeon$dispatch("-677051742", new Object[]{this});
            return;
        }
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New:  ");
            if (eVar.g()) {
                eVar.a().add(" ");
            }
        }
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New:  ");
            if (eVar.g()) {
                eVar.a().add(" ");
            }
        }
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: ****************** [Preload] preloadAll start ******************");
            if (eVar.g()) {
                eVar.a().add("****************** [Preload] preloadAll start ******************");
            }
        }
        try {
            HomePreloadManager homePreloadManager = a;
            homePreloadManager.l();
            homePreloadManager.i();
            homePreloadManager.m();
            homePreloadManager.k();
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            q40.b.a.a("100", "preload", th2.getMessage());
        }
    }

    public final void i() {
        List<h> listE;
        List<h> listE2;
        List<d> listC;
        String str;
        Object next;
        IDMComponent data;
        IDMComponent data2;
        List<AHETemplateItem> listA;
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9540001")) {
            iSurgeon.surgeon$dispatch("9540001", new Object[]{this});
            return;
        }
        if (c.compareAndSet(false, true)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [Preload] cache start");
                if (eVar.g()) {
                    eVar.a().add("[Preload] cache start");
                }
            }
            nw.b bVar = nw.b.a;
            l = bVar.d();
            JSONObject jSONObject = l;
            g gVarA = null;
            m = jSONObject != null ? HomeCacheParser.a.e(jSONObject) : null;
            sw.b bVar2 = m;
            if (bVar2 != null && (listA = bVar2.a()) != null) {
                g(listA);
            }
            JSONObject jSONObject2 = l;
            if (jSONObject2 != null) {
                HomePreloadManager homePreloadManager = a;
                homePreloadManager.getClass();
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "287988610")) {
                    gVarA = (g) iSurgeon2.surgeon$dispatch("287988610", new Object[]{homePreloadManager, jSONObject2});
                } else {
                    try {
                        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                        i.e(baseInitApplication, "getContext()");
                        ht.b bVar3 = new ht.b(baseInitApplication, new ht.b.c[0]);
                        bVar3.h("homepage");
                        lt.c cVarF = bVar3.f(jSONObject2);
                        if (cVarF != null && (listC = cVarF.c()) != null) {
                            Iterator<T> it = listC.iterator();
                            do {
                                str = "ae_home_kr_topBar";
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it.next();
                                    data2 = ((d) next).getData();
                                }
                            } while (!i.a(data2 != null ? lt.f.b(data2) : null, "ae_home_kr_topBar"));
                            d dVar = (d) next;
                            if (dVar != null && (data = dVar.getData()) != null) {
                                JSONObject jSONObject3 = new JSONObject();
                                String strB = lt.f.b(data);
                                if (strB != null) {
                                    str = strB;
                                }
                                jSONObject3.put("name", str);
                                JSONObject fields = data.getFields();
                                if (fields == null) {
                                    fields = new JSONObject();
                                }
                                jSONObject3.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, fields);
                                gVarA = com.aliexpress.android.aehome.modules.topBar.viewmodel.a.b.a(jSONObject3);
                            }
                        }
                    } catch (Throwable th) {
                        if (vw.e.a.f()) {
                            System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("[Preload] extractTopBarFloorData threw: "), new StringBuilder("HomeFlowLog_New: ")));
                        }
                    }
                }
            }
            o = gVarA;
            n = bVar.e();
            vw.e eVar2 = vw.e.a;
            if (eVar2.f()) {
                g gVar = o;
                StringBuilder sb = new StringBuilder("[Preload] cache done cost=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms chunk1Hit=");
                sb.append(l != null);
                sb.append(" chunk2Hit=");
                sb.append(n != null);
                sb.append(" chunk2Size=");
                JSONArray jSONArray = n;
                sb.append(jSONArray != null ? jSONArray.size() : 0);
                sb.append(" topBarHit=");
                sb.append(gVar != null);
                sb.append(" items=");
                sb.append((gVar == null || (listE2 = gVar.e()) == null) ? 0 : listE2.size());
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                g gVar2 = o;
                StringBuilder sb3 = new StringBuilder("[Preload] cache done cost=");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb3.append("ms chunk1Hit=");
                sb3.append(l != null);
                sb3.append(" chunk2Hit=");
                sb3.append(n != null);
                sb3.append(" chunk2Size=");
                JSONArray jSONArray2 = n;
                sb3.append(jSONArray2 != null ? jSONArray2.size() : 0);
                sb3.append(" topBarHit=");
                sb3.append(gVar2 != null);
                sb3.append(" items=");
                if (gVar2 != null && (listE = gVar2.e()) != null) {
                    size = listE.size();
                }
                sb3.append(size);
                sb2.append(sb3.toString());
                System.out.println((Object) sb2.toString());
                if (eVar2.g()) {
                    eVar2.a().add(string);
                }
            }
        }
    }

    public final void j(nt.f fVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455132045")) {
            iSurgeon.surgeon$dispatch("-1455132045", new Object[]{this, fVar});
            return;
        }
        if (fVar.b().isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = fVar.b().iterator();
        while (it.hasNext()) {
            JSONObject data = ((IDMComponent) it.next()).getData();
            if (data != null && (string = data.getString("filePath")) != null && string.length() != 0) {
                SoftReference<Bitmap> softReference = zb0.c.a.a().get(string);
                if ((softReference != null ? softReference.get() : null) == null) {
                    try {
                        AHESnapshotModel aHESnapshotModelFromJSON = AHESnapshotModel.Companion.fromJSON(data);
                        if (aHESnapshotModelFromJSON != null) {
                            arrayList.add(aHESnapshotModelFromJSON);
                        }
                    } catch (Exception e2) {
                        if (vw.e.a.f()) {
                            System.out.println((Object) m.a(e2, new StringBuilder("[Preload] recommend snapshot image parse failed: "), new StringBuilder("HomeFlowLog_New: ")));
                        }
                    }
                }
            }
        }
        j.a.z().put("recommendSpValid", Boolean.TRUE);
        if (arrayList.isEmpty()) {
            return;
        }
        zb0.c.a.d(arrayList);
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            String str = "[Preload] recommend snapshot images preloaded=" + arrayList.size();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[Preload] recommend snapshot images preloaded=" + arrayList.size());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }

    public final void k() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52046636")) {
            iSurgeon.surgeon$dispatch("-52046636", new Object[]{this});
            return;
        }
        if (e.compareAndSet(false, true)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [Preload] searchBarSnapshot start");
                if (eVar.g()) {
                    eVar.a().add("[Preload] searchBarSnapshot start");
                }
            }
            try {
                obj = Result.constructor-impl(new hw.e(new hw.f()).b());
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                if (vw.e.a.f()) {
                    System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th2, new StringBuilder("[Preload] searchBarSnapshot load failed: "), new StringBuilder("HomeFlowLog_New: ")));
                }
                obj = null;
            }
            iw.c cVar = (iw.c) obj;
            h = cVar;
            vw.e eVar2 = vw.e.a;
            if (eVar2.f()) {
                StringBuilder sb = new StringBuilder("[Preload] searchBarSnapshot done cost=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms hit=");
                sb.append(cVar != null);
                sb.append(" hasTpl=");
                sb.append((cVar != null ? cVar.i() : null) != null);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb3 = new StringBuilder("[Preload] searchBarSnapshot done cost=");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb3.append("ms hit=");
                sb3.append(cVar != null);
                sb3.append(" hasTpl=");
                System.out.println((Object) a8.a.b(sb3, (cVar != null ? cVar.i() : null) != null, sb2));
                if (eVar2.g()) {
                    eVar2.a().add(string);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x0165 A[Catch: all -> 0x0163, TryCatch #1 {all -> 0x0163, blocks: (B:56:0x0147, B:58:0x0151, B:64:0x0167, B:63:0x0165), top: B:161:0x0147 }] */
    public final void l() {
        b.a aVar;
        JSONObject jSONObjectD;
        Object obj;
        b.a aVar2;
        Object obj2;
        List<IDMComponent> listB;
        List<IAncItemModel> listA;
        List<IAncItemModel> listA2;
        List<IDMComponent> listB2;
        List<IAncItemModel> listA3;
        List<IAncItemModel> listA4;
        nt.f fVarE;
        List<IAncItemModel> listLoadSnapshotData;
        List<AHETemplateItem> listB3;
        int size = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312719747")) {
            iSurgeon.surgeon$dispatch("1312719747", new Object[]{this});
            return;
        }
        if (b.compareAndSet(false, true)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [Preload] snapshot start");
                if (eVar.g()) {
                    eVar.a().add("[Preload] snapshot start");
                }
            }
            boolean zD = AncSnapshotManager.a.d("homepage");
            Object obj3 = null;
            if (zD) {
                aVar = new b().b();
            } else {
                if (eVar.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [Preload] home snapshot sp invalid, fallback to home cache !!!");
                    if (eVar.g()) {
                        eVar.a().add("[Preload] home snapshot sp invalid, fallback to home cache !!!");
                    }
                }
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1749560402")) {
                    aVar = (b.a) iSurgeon2.surgeon$dispatch("-1749560402", new Object[]{this});
                } else {
                    sw.b bVarE = m;
                    if (bVarE == null && (((jSONObjectD = l) == null && (jSONObjectD = nw.b.a.d()) == null) || (bVarE = HomeCacheParser.a.e(jSONObjectD)) == null)) {
                        aVar = null;
                    } else {
                        com.aliexpress.android.aehome.modules.base.b bVar = bVarE.d().get("home.floorList");
                        xv.a aVar3 = bVar instanceof xv.a ? (xv.a) bVar : null;
                        if (aVar3 == null || aVar3.b().isEmpty()) {
                            aVar = null;
                        } else {
                            if (eVar.f()) {
                                String str = "[Preload] home cache floors size =" + aVar3.b().size();
                                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                                sb.append("[Preload] home cache floors size =" + aVar3.b().size());
                                System.out.println((Object) sb.toString());
                                if (eVar.g()) {
                                    eVar.a().add(str);
                                }
                            }
                            aVar = new b.a(aVar3.b(), aVar3.a());
                        }
                    }
                }
            }
            b.a aVar4 = aVar;
            if (aVar4 != null && (listB3 = aVar4.b()) != null) {
                g(listB3);
            }
            j.a.z().put("harnessHomeSpValid", String.valueOf(zD));
            try {
                IRecommendModuleService iRecommendModuleService = (IRecommendModuleService) com.alibaba.droid.ripper.c.getServiceInstance(IRecommendModuleService.class);
                if (iRecommendModuleService != null) {
                    BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
                    i.e(baseInitApplication, "getContext()");
                    listLoadSnapshotData = iRecommendModuleService.loadSnapshotData(baseInitApplication, "appJustForYouNew");
                    if (listLoadSnapshotData == null) {
                        listLoadSnapshotData = EmptyList.INSTANCE;
                    }
                } else {
                    listLoadSnapshotData = EmptyList.INSTANCE;
                }
                obj = Result.constructor-impl(listLoadSnapshotData);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                if (vw.e.a.f()) {
                    System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th2, new StringBuilder("[Preload] recommend snapshot load failed: "), new StringBuilder("HomeFlowLog_New: ")));
                }
                obj = EmptyList.INSTANCE;
            }
            List list = (List) obj;
            j jVar = j.a;
            jVar.z().put("rcmdTabCacheValid", Boolean.valueOf(!list.isEmpty()));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1447180642")) {
                aVar2 = (b.a) iSurgeon3.surgeon$dispatch("-1447180642", new Object[]{this, aVar4, list});
            } else if (aVar4 == null && list.isEmpty()) {
                aVar2 = null;
            } else {
                List<IAncItemModel> listA5 = aVar4 != null ? aVar4.a() : null;
                if (listA5 == null) {
                    listA5 = EmptyList.INSTANCE;
                }
                List<AHETemplateItem> listB4 = aVar4 != null ? aVar4.b() : null;
                if (listB4 == null) {
                    listB4 = EmptyList.INSTANCE;
                }
                aVar2 = new b.a(y.V(listA5, list), listB4);
            }
            j = aVar2;
            try {
                AncSnapshotManager ancSnapshotManager = AncSnapshotManager.a;
                if (ancSnapshotManager.d(OrderSearchActivity.CLICK_CONTROL_SPM)) {
                    fVarE = AncSnapshotManager.e(ancSnapshotManager, OrderSearchActivity.CLICK_CONTROL_SPM);
                    jVar.z().put("rcmdSpValid", Boolean.TRUE);
                    j(fVarE);
                } else {
                    fVarE = null;
                }
                obj2 = Result.constructor-impl(fVarE);
            } catch (Throwable th3) {
                obj2 = Result.constructor-impl(kotlin.g.a(th3));
            }
            Throwable th4 = Result.exceptionOrNull-impl(obj2);
            if (th4 == null) {
                obj3 = obj2;
            } else if (vw.e.a.f()) {
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th4, new StringBuilder("[Preload] recommend sp data load failed: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            k = (nt.f) obj3;
            vw.e eVar2 = vw.e.a;
            if (eVar2.f()) {
                StringBuilder sb2 = new StringBuilder("[Preload] snapshot done cost=");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb2.append("ms homeFloors=");
                sb2.append((aVar4 == null || (listA4 = aVar4.a()) == null) ? 0 : listA4.size());
                sb2.append(" recommendTabFloors=");
                sb2.append(list.size());
                sb2.append(" merged=");
                b.a aVar5 = j;
                sb2.append((aVar5 == null || (listA3 = aVar5.a()) == null) ? 0 : listA3.size());
                sb2.append(" recommendSpItems=");
                nt.f fVar = k;
                sb2.append((fVar == null || (listB2 = fVar.b()) == null) ? 0 : listB2.size());
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb4 = new StringBuilder("[Preload] snapshot done cost=");
                sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb4.append("ms homeFloors=");
                sb4.append((aVar4 == null || (listA2 = aVar4.a()) == null) ? 0 : listA2.size());
                sb4.append(" recommendTabFloors=");
                sb4.append(list.size());
                sb4.append(" merged=");
                b.a aVar6 = j;
                sb4.append((aVar6 == null || (listA = aVar6.a()) == null) ? 0 : listA.size());
                sb4.append(" recommendSpItems=");
                nt.f fVar2 = k;
                if (fVar2 != null && (listB = fVar2.b()) != null) {
                    size = listB.size();
                }
                sb4.append(size);
                sb3.append(sb4.toString());
                System.out.println((Object) sb3.toString());
                if (eVar2.g()) {
                    eVar2.a().add(string);
                }
            }
            if (eVar2.f()) {
                System.out.println((Object) "HomeFlowLog_New:  --------------- Preload snapshot end --------------- ");
                if (eVar2.g()) {
                    eVar2.a().add(" --------------- Preload snapshot end --------------- ");
                }
            }
            if (eVar2.f()) {
                System.out.println((Object) "HomeFlowLog_New:   ");
                if (eVar2.g()) {
                    eVar2.a().add(CartChoiceBarView.spaceAfterAmount);
                }
            }
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "366131129")) {
            iSurgeon.surgeon$dispatch("366131129", new Object[]{this});
            return;
        }
        if (d.compareAndSet(false, true)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New: [Preload] topBarEntryCache start");
                if (eVar.g()) {
                    eVar.a().add("[Preload] topBarEntryCache start");
                }
            }
            jw.e eVarA = jw.e.b.a();
            lw.a aVarB = eVarA.b();
            lw.e eVarD = eVarA.d();
            if (aVarB != null) {
                TopBarUseCase.o.a(aVarB);
            }
            i = eVarD;
            if (eVar.f()) {
                StringBuilder sb = new StringBuilder("[Preload] topBarEntryCache done cost=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append("ms coinHit=");
                sb.append(aVarB != null);
                sb.append(" pigHit=");
                sb.append(eVarD != null);
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb3 = new StringBuilder("[Preload] topBarEntryCache done cost=");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb3.append("ms coinHit=");
                sb3.append(aVarB != null);
                sb3.append(" pigHit=");
                System.out.println((Object) a8.a.b(sb3, eVarD != null, sb2));
                if (eVar.g()) {
                    eVar.a().add(string);
                }
            }
        }
    }

    @Nullable
    public final nt.f n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-623887973") ? (nt.f) iSurgeon.surgeon$dispatch("-623887973", new Object[]{this}) : k;
    }

    @Nullable
    public final iw.c o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1095736414") ? (iw.c) iSurgeon.surgeon$dispatch("1095736414", new Object[]{this}) : h;
    }

    @Nullable
    public final b.a p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1611100829") ? (b.a) iSurgeon.surgeon$dispatch("-1611100829", new Object[]{this}) : j;
    }

    @Nullable
    public final g q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1797557751") ? (g) iSurgeon.surgeon$dispatch("1797557751", new Object[]{this}) : o;
    }

    @Nullable
    public final lw.e r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1868912607") ? (lw.e) iSurgeon.surgeon$dispatch("-1868912607", new Object[]{this}) : i;
    }

    public final void s(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630857023")) {
            iSurgeon.surgeon$dispatch("1630857023", new Object[]{this, jSONObject});
        } else {
            i.f(jSONObject, "json");
            l = jSONObject;
        }
    }

    public final void t(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1904909441")) {
            iSurgeon.surgeon$dispatch("-1904909441", new Object[]{this, jSONArray});
        } else {
            i.f(jSONArray, "floors");
            n = jSONArray;
        }
    }
}
