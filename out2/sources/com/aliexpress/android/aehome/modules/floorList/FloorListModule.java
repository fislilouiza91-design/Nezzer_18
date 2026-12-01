package com.aliexpress.android.aehome.modules.floorList;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.j;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.aehome.modules.base.c;
import com.aliexpress.android.aehome.modules.floorList.ui.ItemAHEDelegate;
import com.aliexpress.android.aehome.widget.HomeAHEEngineProvider;
import com.aliexpress.android.galaxy.datamodel.imp.GalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uv.a;
import vw.e;
import y4.d;
import zv.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FloorListModule extends BaseHomeModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final HomeAHEEngineProvider c;

    @NotNull
    public final a d;

    @NotNull
    public final d e;

    @Nullable
    public ANCContainerView f;

    @Nullable
    public zv.a g;

    @NotNull
    public final rw.a h;

    @NotNull
    public final rw.d i;

    @NotNull
    public String j;

    @NotNull
    public List<? extends IAncItemModel> k;

    @NotNull
    public final Handler l;
    public boolean m;

    @NotNull
    public List<? extends IAncItemModel> n;

    @NotNull
    public List<? extends IAncItemModel> o;

    @NotNull
    public List<? extends AHETemplateItem> p;

    @NotNull
    public List<? extends IAncItemModel> q;

    @NotNull
    public String r;

    public FloorListModule(HomeAHEEngineProvider homeAHEEngineProvider, d dVar) {
        a aVar = new a();
        i.f(homeAHEEngineProvider, "engineProvider");
        i.f(dVar, "actionInterface");
        this.c = homeAHEEngineProvider;
        this.d = aVar;
        this.e = dVar;
        this.h = new rw.a(dVar);
        this.i = new rw.d();
        this.j = InitSecurityBridge.BLANK_STRING;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.k = emptyList;
        this.l = new Handler(Looper.getMainLooper());
        this.n = emptyList;
        this.o = emptyList;
        this.p = emptyList;
        this.q = emptyList;
        this.r = InitSecurityBridge.BLANK_STRING;
    }

    public static void q(FloorListModule floorListModule) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-661907948")) {
            iSurgeon.surgeon$dispatch("-661907948", new Object[]{floorListModule});
        } else {
            i.f(floorListModule, "this$0");
            floorListModule.k(null, "home.page.recommend.saveSnapshot");
        }
    }

    public static void r(FloorListModule floorListModule, xv.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "148959210")) {
            iSurgeon.surgeon$dispatch("148959210", new Object[]{floorListModule, aVar});
        } else {
            i.f(floorListModule, "this$0");
            floorListModule.u(aVar);
        }
    }

    public static final void s(FloorListModule floorListModule, List list) {
        List list2;
        String string;
        JSONObject jSONObject;
        floorListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2127933828")) {
            iSurgeon.surgeon$dispatch("-2127933828", new Object[]{floorListModule, list});
            return;
        }
        floorListModule.o = list;
        int size = floorListModule.n.size();
        floorListModule.v();
        if (e.a.d() && floorListModule.j.length() > 0) {
            List<? extends IAncItemModel> list3 = floorListModule.n;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1359676949")) {
                list2 = (List) iSurgeon2.surgeon$dispatch("-1359676949", new Object[]{floorListModule, list});
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    IAncItemModel iAncItemModel = (IAncItemModel) it.next();
                    if (i.a(iAncItemModel.getViewTypeId(), InitSecurityBridge.BLANK_STRING)) {
                        Object data = iAncItemModel.getData();
                        JSONObject jSONObject2 = data instanceof JSONObject ? (JSONObject) data : null;
                        JSONArray jSONArray = (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("mods")) == null) ? null : jSONObject.getJSONArray("listItems");
                        if (jSONArray != null) {
                            int size2 = jSONArray.size();
                            for (int i = 0; i < size2; i++) {
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                                if (jSONObject3 != null && (string = jSONObject3.getString("tItemType")) != null) {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("id", string + '_' + i);
                                    jSONObject4.put("name", string);
                                    GalaxyComponent galaxyComponent = new GalaxyComponent(jSONObject3, IGlobalHouyiService.Constant.TYPE_AHE, jSONObject4, null);
                                    b bVar = new b();
                                    bVar.W0(galaxyComponent);
                                    arrayList.add(bVar);
                                }
                            }
                        }
                    } else {
                        arrayList.add(iAncItemModel);
                    }
                }
                list2 = arrayList;
            }
            ArrayList arrayListV = y.V(list3, list2);
            floorListModule.k = arrayListV;
            floorListModule.i.g(arrayListV);
        }
        floorListModule.k(Integer.valueOf(size), "home.page.recommend.floorsInserted");
    }

    public static final void t(FloorListModule floorListModule) {
        floorListModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1406257641")) {
            iSurgeon.surgeon$dispatch("-1406257641", new Object[]{floorListModule});
            return;
        }
        if (!e.a.d() || floorListModule.j.length() == 0) {
            return;
        }
        SwipeRefreshLayout swipeRefreshLayout = floorListModule.f;
        Context context = swipeRefreshLayout != null ? swipeRefreshLayout.getContext() : null;
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        i.e(applicationContext, "ctx.applicationContext");
        floorListModule.i.f(applicationContext, floorListModule.j, floorListModule.k);
        if (floorListModule.m) {
            return;
        }
        floorListModule.m = true;
        floorListModule.l.postDelayed(new androidx.lifecycle.e(floorListModule, 2), 5000L);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.aehome.modules.floorList.FloorListModule$onCreate$delegate$1] */
    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void g(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1853157408")) {
            iSurgeon.surgeon$dispatch("1853157408", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "context");
        ANCContainerView aNCContainerView = (ANCContainerView) cVar.e().findViewById(2131363792);
        if (aNCContainerView == null) {
            return;
        }
        this.f = aNCContainerView;
        zv.a aVar = (zv.a) new z0(cVar.d()).a(zv.a.class);
        this.g = aVar;
        Lifecycle lifecycle = cVar.d().getViewLifecycleOwner().getLifecycle();
        i.e(lifecycle, "context.fragment.viewLifecycleOwner.lifecycle");
        aNCContainerView.bindObserver(lifecycle);
        aNCContainerView.setLayoutType(ANCContainerView.LayoutType.LAYOUT_LINEAR);
        aNCContainerView.setViewModel(aVar);
        x0 x0VarA = cVar.a();
        if (x0VarA != null) {
            this.c.c(x0VarA);
            aNCContainerView.getAdapterHelper().o(b.class, new ItemAHEDelegate(x0VarA, this.d, cVar.b(), this.h, new kv1.a<l>() { // from class: com.aliexpress.android.aehome.modules.floorList.FloorListModule$onCreate$delegate$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m226invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m226invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "906494407")) {
                        iSurgeon2.surgeon$dispatch("906494407", new Object[]{this});
                    } else {
                        FloorListModule.t(this.this$0);
                    }
                }
            }));
        }
        o("home.page.recommend.floorsReady", new kv1.l<List<? extends IAncItemModel>, l>() { // from class: com.aliexpress.android.aehome.modules.floorList.FloorListModule$onCreate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends IAncItemModel>) obj);
                return l.a;
            }

            public final void invoke(@Nullable List<? extends IAncItemModel> list) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1066448511")) {
                    iSurgeon2.surgeon$dispatch("1066448511", new Object[]{this, list});
                } else {
                    if (list == null) {
                        return;
                    }
                    FloorListModule.s(this.this$0, list);
                }
            }
        });
        o("home.page.recommend.snapshotFloorsReady", new kv1.l<List<? extends IAncItemModel>, l>() { // from class: com.aliexpress.android.aehome.modules.floorList.FloorListModule$onCreate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends IAncItemModel>) obj);
                return l.a;
            }

            public final void invoke(@Nullable List<? extends IAncItemModel> list) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "811711966")) {
                    iSurgeon2.surgeon$dispatch("811711966", new Object[]{this, list});
                } else {
                    if (list == null) {
                        return;
                    }
                    FloorListModule.s(this.this$0, list);
                }
            }
        });
        o("home.page.recommend.cachedFloorsReady", new kv1.l<List<? extends IAncItemModel>, l>() { // from class: com.aliexpress.android.aehome.modules.floorList.FloorListModule$onCreate$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends IAncItemModel>) obj);
                return l.a;
            }

            public final void invoke(@Nullable List<? extends IAncItemModel> list) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "556975421")) {
                    iSurgeon2.surgeon$dispatch("556975421", new Object[]{this, list});
                } else {
                    if (list == null) {
                        return;
                    }
                    FloorListModule.s(this.this$0, list);
                }
            }
        });
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441801991")) {
            iSurgeon.surgeon$dispatch("-441801991", new Object[]{this});
            return;
        }
        this.i.c();
        this.l.removeCallbacksAndMessages(null);
        this.m = false;
        this.d.a();
        this.f = null;
        this.g = null;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.n = emptyList;
        this.o = emptyList;
        this.p = emptyList;
        this.q = emptyList;
        this.r = InitSecurityBridge.BLANK_STRING;
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void m(@Nullable com.aliexpress.android.aehome.modules.base.b bVar) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "905510722")) {
            iSurgeon.surgeon$dispatch("905510722", new Object[]{this, bVar});
            return;
        }
        xv.a aVar = bVar instanceof xv.a ? (xv.a) bVar : null;
        if (aVar == null) {
            return;
        }
        ANCContainerView aNCContainerView = this.f;
        RecyclerView recyclerView = aNCContainerView != null ? aNCContainerView.getRecyclerView() : null;
        if (recyclerView != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-171600694")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-171600694", new Object[]{this, recyclerView})).booleanValue();
            } else if (!recyclerView.isComputingLayout() && !recyclerView.isAnimating() && recyclerView.getScrollState() == 0) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                e eVar = e.a;
                if (eVar.f()) {
                    System.out.println((Object) "HomeFlowLog_New: rv is busy, setData delay to next runnable");
                    if (eVar.g()) {
                        eVar.a().add("rv is busy, setData delay to next runnable");
                    }
                }
                recyclerView.post(new j(this, aVar, 2));
                return;
            }
        }
        u(aVar);
    }

    public final void u(xv.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-551832966")) {
            iSurgeon.surgeon$dispatch("-551832966", new Object[]{this, aVar});
            return;
        }
        try {
            this.n = aVar.b();
            this.p = aVar.a();
            this.q = aVar.c();
            this.r = aVar.d();
            v();
            String strD = aVar.d();
            if (!e.a.d() || strD.length() <= 0) {
                return;
            }
            this.h.b(strD);
            this.j = strD;
            this.k = aVar.b();
        } catch (Throwable th) {
            if (e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                sb.append("[FloorListModule] doSetData failed: " + th.getClass().getSimpleName() + ' ' + th.getMessage());
                System.out.println((Object) sb.toString());
            }
            q40.b.a.a("dataFlow", "floorListSetData", th.getClass().getSimpleName() + ": " + th.getMessage());
        }
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1094880756")) {
            iSurgeon.surgeon$dispatch("1094880756", new Object[]{this});
            return;
        }
        zv.a aVar = this.g;
        if (aVar == null) {
            return;
        }
        aVar.N0(new xv.a(this.r, this.o.isEmpty() ? this.n : y.V(this.n, this.o), this.p, this.q));
    }

    public final void w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116642932")) {
            iSurgeon.surgeon$dispatch("1116642932", new Object[]{this});
            return;
        }
        this.i.e();
        this.l.removeCallbacksAndMessages(null);
        this.m = false;
    }
}
