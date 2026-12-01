package com.aliexpress.android.order.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.types.OrderPageConfig;
import com.aliexpress.android.order.types.OrderResponseAction;
import com.aliexpress.android.order.ui.OrderListActivity;
import com.aliexpress.android.order.usecase.OrderCheckBoxContext;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.flow.x1;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderListPageViewModel extends v0 implements com.aliexpress.anc.core.container.vm.o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a I = new a();

    @NotNull
    public final androidx.lifecycle.e0<List<List<IAncItemModel>>> A;

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> B;

    @NotNull
    public final androidx.lifecycle.e0<String> C;

    @NotNull
    public final androidx.lifecycle.e0 D;

    @Nullable
    public com.aliexpress.android.order.ui.c0 E;

    @NotNull
    public x70.g F;

    @NotNull
    public final com.aliexpress.android.order.viewmodel.a G;

    @NotNull
    public final g0 H;

    @NotNull
    public final com.aliexpress.android.order.usecase.d a;

    @NotNull
    public final f b;

    @Nullable
    public final com.aliexpress.android.order.usecase.e c;

    @Nullable
    public final com.aliexpress.android.order.usecase.f d;

    @NotNull
    public final j0 e;

    @NotNull
    public final r f;

    @NotNull
    public final StateFlowImpl g;

    @NotNull
    public final StateFlowImpl h;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> i;

    @NotNull
    public final androidx.lifecycle.e0 j;

    @NotNull
    public final StateFlowImpl k;

    @NotNull
    public final StateFlowImpl l;

    @NotNull
    public final StateFlowImpl m;

    @NotNull
    public final StateFlowImpl n;

    @NotNull
    public final StateFlowImpl o;

    @NotNull
    public final StateFlowImpl p;

    @NotNull
    public final StateFlowImpl q;

    @NotNull
    public final StateFlowImpl r;

    @NotNull
    public final StateFlowImpl s;

    @NotNull
    public final androidx.lifecycle.e0<List<IAncItemModel>> t;

    @NotNull
    public final androidx.lifecycle.e0<List<IAncItemModel>> u;

    @NotNull
    public final androidx.lifecycle.e0<List<IAncItemModel>> v;

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.h> w;

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.h> x;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> y;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> z;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List a(@NotNull ArrayList arrayList, boolean z, boolean z2) {
            boolean zBooleanValue = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-563613805")) {
                return (List) iSurgeon.surgeon$dispatch("-563613805", new Object[]{this, arrayList, Boolean.valueOf(z), Boolean.valueOf(z2)});
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1635962313")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1635962313", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
            } else if (z || !z2) {
                zBooleanValue = false;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                IAncItemModel iAncItemModel = (IAncItemModel) obj;
                if (!z || !(iAncItemModel instanceof e0)) {
                    if (zBooleanValue || !(iAncItemModel instanceof h0)) {
                        arrayList2.add(obj);
                    }
                }
            }
            return arrayList2;
        }
    }

    public OrderListPageViewModel(com.aliexpress.android.order.usecase.d dVar, f fVar, com.aliexpress.android.order.usecase.e eVar, com.aliexpress.android.order.usecase.f fVar2) {
        r rVar = new r();
        this.a = dVar;
        this.b = fVar;
        this.c = eVar;
        this.d = fVar2;
        j0 j0Var = new j0();
        this.e = j0Var;
        this.f = rVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1278000717")) {
            iSurgeon.surgeon$dispatch("1278000717", new Object[]{this});
        } else {
            fVar.a(new i());
            fVar.a(new m0.a());
            fVar.a(new k0.a());
            fVar.a(new l0.a());
            fVar.a(new f0());
            fVar.a(new k());
            fVar.a(new m());
            fVar.a(new v());
            fVar.a(new o0());
            fVar.a(new c());
            fVar.a(new a0());
            fVar.a(new y());
            fVar.a(new i0());
        }
        j0Var.g(OrderListActivity.PAGE_NAME);
        StateFlowImpl stateFlowImplA = x1.a(w.b.a);
        this.g = stateFlowImplA;
        this.h = stateFlowImplA;
        androidx.lifecycle.e0<Boolean> e0Var = new androidx.lifecycle.e0<>();
        this.i = e0Var;
        this.j = e0Var;
        StateFlowImpl stateFlowImplA2 = x1.a(InitSecurityBridge.BLANK_STRING);
        this.k = stateFlowImplA2;
        this.l = stateFlowImplA2;
        StateFlowImpl stateFlowImplA3 = x1.a((Object) null);
        this.m = stateFlowImplA3;
        this.n = stateFlowImplA3;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.o = x1.a(emptyList);
        this.p = x1.a(emptyList);
        this.q = x1.a(emptyList);
        StateFlowImpl stateFlowImplA4 = x1.a((Object) null);
        this.r = stateFlowImplA4;
        this.s = stateFlowImplA4;
        this.t = new androidx.lifecycle.e0<>();
        this.u = new androidx.lifecycle.e0<>();
        this.v = new androidx.lifecycle.e0<>();
        this.w = new androidx.lifecycle.e0<>();
        this.x = new androidx.lifecycle.e0<>();
        Boolean bool = Boolean.FALSE;
        this.y = new androidx.lifecycle.e0<>(bool);
        this.z = new androidx.lifecycle.e0<>(bool);
        new androidx.lifecycle.e0();
        this.A = new androidx.lifecycle.e0<>();
        this.B = new androidx.lifecycle.e0<>();
        androidx.lifecycle.e0<String> e0Var2 = new androidx.lifecycle.e0<>();
        this.C = e0Var2;
        this.D = e0Var2;
        this.F = new x70.g(63, null, null, null, null, false);
        this.G = new com.aliexpress.android.order.viewmodel.a(new kv1.a<g>() { // from class: com.aliexpress.android.order.viewmodel.OrderListPageViewModel$bottomActionRouter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final g m864invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1117998611") ? (g) iSurgeon2.surgeon$dispatch("1117998611", new Object[]{this}) : this.this$0.i1();
            }
        });
        this.H = new g0(rVar);
    }

    public static final void N0(OrderListPageViewModel orderListPageViewModel, JSONObject jSONObject) {
        f fVar = orderListPageViewModel.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-462486955")) {
            iSurgeon.surgeon$dispatch("-462486955", new Object[]{orderListPageViewModel, jSONObject});
            return;
        }
        try {
            fVar.i(jSONObject);
            orderListPageViewModel.u1(jSONObject);
            List<AHETemplateItem> listC = fVar.c();
            if (listC != null) {
                orderListPageViewModel.r.setValue(listC);
            }
            boolean zF = fVar.f();
            orderListPageViewModel.b().j(Boolean.valueOf(zF));
            orderListPageViewModel.o.setValue(fVar.g());
            orderListPageViewModel.p.setValue(fVar.d());
            orderListPageViewModel.q.setValue(fVar.e());
            orderListPageViewModel.t1(fVar.g());
            orderListPageViewModel.t1(fVar.d());
            orderListPageViewModel.t1(fVar.e());
            orderListPageViewModel.A1();
            List<jt.b> listD = fVar.d();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD) {
                if (obj instanceof IAncItemModel) {
                    arrayList.add(obj);
                }
            }
            List listA = I.a(arrayList, zF, orderListPageViewModel.s1());
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarN = orderListPageViewModel.n();
            List<jt.b> listG = fVar.g();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listG) {
                if (obj2 instanceof IAncItemModel) {
                    arrayList2.add(obj2);
                }
            }
            e0VarN.j(arrayList2);
            orderListPageViewModel.L().j(listA);
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarH = orderListPageViewModel.H();
            List<jt.b> listE = fVar.e();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listE) {
                if (obj3 instanceof IAncItemModel) {
                    arrayList3.add(obj3);
                }
            }
            e0VarH.j(orderListPageViewModel.Y0(arrayList3));
            orderListPageViewModel.getState().j(com.alibaba.arch.h.d);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.c("OrderListPageVM", ah1.d.a(e, new StringBuilder("handleAsyncRequest parse failed: ")), new Object[0]);
            androidx.lifecycle.e0<com.alibaba.arch.h> state = orderListPageViewModel.getState();
            com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
            state.j(com.alibaba.arch.h.a.a(e.getMessage(), e));
        }
    }

    public static final void O0(OrderListPageViewModel orderListPageViewModel, JSONObject jSONObject) {
        f fVar = orderListPageViewModel.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "554230228")) {
            iSurgeon.surgeon$dispatch("554230228", new Object[]{orderListPageViewModel, jSONObject});
            return;
        }
        try {
            orderListPageViewModel.f.c();
            fVar.l();
            fVar.j(jSONObject);
            orderListPageViewModel.u1(jSONObject);
            List<AHETemplateItem> listC = fVar.c();
            if (listC != null) {
                orderListPageViewModel.r.setValue(listC);
            }
            boolean zF = fVar.f();
            orderListPageViewModel.b().j(Boolean.valueOf(zF));
            orderListPageViewModel.o.setValue(fVar.g());
            orderListPageViewModel.p.setValue(fVar.d());
            orderListPageViewModel.q.setValue(fVar.e());
            orderListPageViewModel.t1(fVar.g());
            orderListPageViewModel.t1(fVar.d());
            orderListPageViewModel.t1(fVar.e());
            orderListPageViewModel.A1();
            List<jt.b> listD = fVar.d();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD) {
                if (obj instanceof IAncItemModel) {
                    arrayList.add(obj);
                }
            }
            List listA = I.a(arrayList, zF, orderListPageViewModel.s1());
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarN = orderListPageViewModel.n();
            List<jt.b> listG = fVar.g();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listG) {
                if (obj2 instanceof IAncItemModel) {
                    arrayList2.add(obj2);
                }
            }
            e0VarN.j(arrayList2);
            orderListPageViewModel.L().j(listA);
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarH = orderListPageViewModel.H();
            List<jt.b> listE = fVar.e();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listE) {
                if (obj3 instanceof IAncItemModel) {
                    arrayList3.add(obj3);
                }
            }
            e0VarH.j(orderListPageViewModel.Y0(arrayList3));
            orderListPageViewModel.getState().j(com.alibaba.arch.h.d);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.c("OrderListPageVM", ah1.d.a(e, new StringBuilder("applyAsyncReload parse failed: ")), new Object[0]);
            androidx.lifecycle.e0<com.alibaba.arch.h> state = orderListPageViewModel.getState();
            com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
            state.j(com.alibaba.arch.h.a.a(e.getMessage(), e));
        }
    }

    public static final void P0(OrderListPageViewModel orderListPageViewModel, JSONObject jSONObject) {
        orderListPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010815917")) {
            iSurgeon.surgeon$dispatch("-2010815917", new Object[]{orderListPageViewModel, jSONObject});
            return;
        }
        boolean zX0 = orderListPageViewModel.X0(jSONObject);
        f fVar = orderListPageViewModel.b;
        if (zX0) {
            orderListPageViewModel.f.c();
            fVar.l();
            fVar.j(jSONObject);
        } else {
            fVar.i(jSONObject);
        }
        boolean zF = fVar.f();
        orderListPageViewModel.o.setValue(fVar.g());
        orderListPageViewModel.p.setValue(fVar.d());
        orderListPageViewModel.q.setValue(fVar.e());
        orderListPageViewModel.t1(fVar.g());
        orderListPageViewModel.t1(fVar.d());
        orderListPageViewModel.t1(fVar.e());
        orderListPageViewModel.D1();
        orderListPageViewModel.A1();
        List<jt.b> listD = fVar.d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (obj instanceof IAncItemModel) {
                arrayList.add(obj);
            }
        }
        List listA = I.a(arrayList, zF, orderListPageViewModel.s1());
        androidx.lifecycle.e0<List<IAncItemModel>> e0VarN = orderListPageViewModel.n();
        List<jt.b> listG = fVar.g();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listG) {
            if (obj2 instanceof IAncItemModel) {
                arrayList2.add(obj2);
            }
        }
        e0VarN.j(arrayList2);
        orderListPageViewModel.L().j(listA);
        androidx.lifecycle.e0<List<IAncItemModel>> e0VarH = orderListPageViewModel.H();
        List<jt.b> listE = fVar.e();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listE) {
            if (obj3 instanceof IAncItemModel) {
                arrayList3.add(obj3);
            }
        }
        e0VarH.j(orderListPageViewModel.Y0(arrayList3));
        kotlinx.coroutines.e0 e0VarA = w0.a(orderListPageViewModel);
        ax1.b bVar = q0.a;
        kotlinx.coroutines.f.a(e0VarA, kotlinx.coroutines.internal.u.a, (CoroutineStart) null, new OrderListPageViewModel$applyLoadMoreResponse$1(orderListPageViewModel, zF, null), 2);
    }

    public static final void S0(OrderListPageViewModel orderListPageViewModel, JSONObject jSONObject) {
        OrderPageConfig orderPageConfigA;
        OrderResponseAction response;
        orderListPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "881856162")) {
            iSurgeon.surgeon$dispatch("881856162", new Object[]{orderListPageViewModel, jSONObject});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("global");
        if (jSONObject2 == null || (orderPageConfigA = b0.a.a(jSONObject2, "ListPage_dispatchAsyncResponseAction")) == null || (response = orderPageConfigA.getResponse()) == null) {
            return;
        }
        orderListPageViewModel.H.a(response, false);
    }

    public static final void T0(OrderListPageViewModel orderListPageViewModel) {
        orderListPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727245675")) {
            iSurgeon.surgeon$dispatch("-1727245675", new Object[]{orderListPageViewModel});
        } else {
            orderListPageViewModel.c().m(com.alibaba.arch.h.d);
        }
    }

    public static final void U0(OrderListPageViewModel orderListPageViewModel, q.b bVar, com.aliexpress.android.order.usecase.f fVar) {
        orderListPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627896198")) {
            iSurgeon.surgeon$dispatch("627896198", new Object[]{orderListPageViewModel, bVar, fVar});
            return;
        }
        IGalaxyComponent iGalaxyComponentC = bVar.c();
        String string = InitSecurityBridge.BLANK_STRING;
        if (iGalaxyComponentC == null) {
            orderListPageViewModel.g.setValue(new w.a(InitSecurityBridge.BLANK_STRING));
            return;
        }
        iGalaxyComponentC.record();
        String strA = bVar.a();
        if (strA.length() == 0) {
            strA = "ASYNC";
        }
        iGalaxyComponentC.writeFields("action", strA);
        iGalaxyComponentC.writeFields("actionOrderId", bVar.d());
        Object objB = bVar.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1645902989")) {
            string = (String) iSurgeon2.surgeon$dispatch("1645902989", new Object[]{orderListPageViewModel, objB});
        } else if (objB != null) {
            string = objB instanceof String ? (String) objB : objB.toString();
        }
        iGalaxyComponentC.writeFields("actionData", string);
        kotlinx.coroutines.f.a(w0.a(orderListPageViewModel), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderListPageViewModel$handleAsyncRequest$2(orderListPageViewModel, fVar, orderListPageViewModel.b.b(iGalaxyComponentC), iGalaxyComponentC, null), 3);
    }

    public static final void V0(OrderListPageViewModel orderListPageViewModel, x70.e eVar) {
        orderListPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "566881786")) {
            iSurgeon.surgeon$dispatch("566881786", new Object[]{orderListPageViewModel, eVar});
            return;
        }
        if (!(eVar instanceof x70.e.a)) {
            if (eVar instanceof x70.e.b) {
                x70.e.b bVar = (x70.e.b) eVar;
                orderListPageViewModel.v1(new x70.g(62, bVar.b(), null, null, null, false), bVar.a());
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "894197386")) {
            iSurgeon2.surgeon$dispatch("894197386", new Object[]{orderListPageViewModel});
            return;
        }
        List list = (List) orderListPageViewModel.n().d();
        if (list != null) {
            orderListPageViewModel.n().j(kotlin.collections.y.i0(list));
        }
        List list2 = (List) orderListPageViewModel.L().d();
        if (list2 != null) {
            orderListPageViewModel.L().j(kotlin.collections.y.i0(list2));
        }
        androidx.lifecycle.e0<List<IAncItemModel>> e0VarH = orderListPageViewModel.H();
        Iterable iterable = (Iterable) orderListPageViewModel.q.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj instanceof IAncItemModel) {
                arrayList.add(obj);
            }
        }
        e0VarH.j(orderListPageViewModel.Y0(arrayList));
    }

    public static final x70.j W0(OrderListPageViewModel orderListPageViewModel, JSONObject jSONObject) {
        JSONObject jSONObject2;
        orderListPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487690901")) {
            return (x70.j) iSurgeon.surgeon$dispatch("1487690901", new Object[]{orderListPageViewModel, jSONObject});
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("global");
        ArrayList arrayList = null;
        if (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("searchInfo")) == null) {
            return null;
        }
        JSONArray jSONArray = jSONObject2.getJSONArray("timeOptions");
        if (jSONArray != null) {
            ArrayList<JSONObject> arrayList2 = new ArrayList();
            for (Object obj : jSONArray) {
                JSONObject jSONObject4 = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject4 != null) {
                    arrayList2.add(jSONObject4);
                }
            }
            arrayList = new ArrayList(kotlin.collections.s.m(arrayList2));
            for (JSONObject jSONObject5 : arrayList2) {
                arrayList.add(new x70.n(jSONObject5.getString("code"), jSONObject5.getString(AEDetailRichTextBannerItem.TYPE_TEXT), jSONObject5.getBooleanValue("selected")));
            }
        }
        return new x70.j(arrayList, jSONObject2.getString("timeOption"), jSONObject2.getBooleanValue("timeOptionHighlight"), jSONObject2.getString("statusTab"), jSONObject2.getString("deletedTabCode"), jSONObject2.getString("disableTimeOptionMessage"), jSONObject2.getString("searchWord"), jSONObject2.getBooleanValue("hideSearchBar"), jSONObject2.getString("inputReminder"), jSONObject2.getBooleanValue("disableSearch"), jSONObject2.getString("disableSearchMessage"));
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        IGalaxyComponent iGalaxyComponentH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725106779")) {
            iSurgeon.surgeon$dispatch("-725106779", new Object[]{this, aVar});
            return;
        }
        if (kotlin.jvm.internal.i.a(b().d(), Boolean.TRUE)) {
            Object objD = c().d();
            com.alibaba.arch.h hVar = com.alibaba.arch.h.e;
            if (kotlin.jvm.internal.i.a(objD, hVar) || (iGalaxyComponentH = this.b.h()) == null) {
                return;
            }
            c().m(hVar);
            aVar.a(true);
            kotlinx.coroutines.f.a(w0.a(this), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderListPageViewModel$loadMore$1(iGalaxyComponentH, this, null), 3);
        }
    }

    public final void A1() {
        OrderCheckBoxContext orderCheckBoxContextC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81569950")) {
            iSurgeon.surgeon$dispatch("-81569950", new Object[]{this});
            return;
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.E;
        if (c0Var == null || (orderCheckBoxContextC = c0Var.c()) == null) {
            return;
        }
        f fVar = this.b;
        ArrayList arrayListV = kotlin.collections.y.V(kotlin.collections.y.V(fVar.g(), fVar.d()), fVar.e());
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListV) {
            if (obj instanceof m0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((m0) it.next()).Z0());
        }
        orderCheckBoxContextC.i(arrayList2);
    }

    public final void B1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1634236718")) {
            iSurgeon.surgeon$dispatch("-1634236718", new Object[]{this});
        } else {
            v1(this.F, null);
        }
    }

    public final void C1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171598649")) {
            iSurgeon.surgeon$dispatch("-1171598649", new Object[]{this});
            return;
        }
        kotlinx.coroutines.e0 e0VarA = w0.a(this);
        ax1.b bVar = q0.a;
        kotlinx.coroutines.f.a(e0VarA, kotlinx.coroutines.internal.u.a, (CoroutineStart) null, new OrderListPageViewModel$removeSearchRecommendFloor$1(this, null), 2);
    }

    public final void D1() {
        String compName;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-121464590")) {
            iSurgeon.surgeon$dispatch("-121464590", new Object[]{this});
            return;
        }
        f fVar = this.b;
        ArrayList arrayListV = kotlin.collections.y.V(kotlin.collections.y.V(fVar.g(), fVar.d()), fVar.e());
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListV.iterator();
        while (it.hasNext()) {
            IGalaxyComponent data = ((jt.b) it.next()).getData();
            String str = null;
            if (data != null && (compName = data.getCompName()) != null && !kotlin.text.w.E(compName)) {
                str = compName;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        j0 j0Var = this.e;
        j0Var.b().addAll(arrayList);
        if (j0Var.b().isEmpty()) {
            return;
        }
        this.f.m(com.alibaba.global.payment.cards.d.a("hitComponents", kotlin.collections.y.N(j0Var.b(), "|", (String) null, (String) null, (kv1.l) null, 62)));
    }

    public final void E1(@NotNull final com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984916716")) {
            iSurgeon.surgeon$dispatch("-984916716", new Object[]{this, c0Var});
            return;
        }
        this.E = c0Var;
        kv1.l<x70.e, kotlin.l> lVar = new kv1.l<x70.e, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderListPageViewModel$setPageContext$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((x70.e) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull x70.e eVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "582460811")) {
                    iSurgeon2.surgeon$dispatch("582460811", new Object[]{this, eVar});
                } else {
                    kotlin.jvm.internal.i.f(eVar, "event");
                    OrderListPageViewModel.V0(this.this$0, eVar);
                }
            }
        };
        r rVar = this.f;
        rVar.g(lVar);
        com.aliexpress.android.order.viewmodel.a aVar = this.G;
        rVar.h(new OrderListPageViewModel$setPageContext$2(aVar));
        final com.aliexpress.android.order.usecase.f fVar = this.d;
        if (fVar != null) {
            aVar.c(new kv1.l<q.b, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderListPageViewModel$setPageContext$3$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((q.b) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull q.b bVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1612316423")) {
                        iSurgeon2.surgeon$dispatch("1612316423", new Object[]{this, bVar});
                    } else {
                        kotlin.jvm.internal.i.f(bVar, "event");
                        OrderListPageViewModel.U0(this.this$0, bVar, fVar);
                    }
                }
            });
        }
        rVar.j(new kv1.p<String, Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderListPageViewModel$setPageContext$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (Map<String, String>) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str, @NotNull Map<String, String> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "131712224")) {
                    iSurgeon2.surgeon$dispatch("131712224", new Object[]{this, str, map});
                    return;
                }
                kotlin.jvm.internal.i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
                kotlin.jvm.internal.i.f(map, "params");
                ke.i.u(str, map);
            }
        });
        rVar.i(new kv1.l<Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderListPageViewModel$setPageContext$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, String>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull Map<String, String> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1313420309")) {
                    iSurgeon2.surgeon$dispatch("-1313420309", new Object[]{this, map});
                    return;
                }
                kotlin.jvm.internal.i.f(map, "props");
                ke.f activity = c0Var.getActivity();
                ke.f fVar2 = activity instanceof ke.f ? activity : null;
                if (fVar2 == null) {
                    return;
                }
                HashMap map2 = new HashMap(map);
                map2.put("contextID", fVar2.getPageId());
                ke.i.B(fVar2, false, map2);
            }
        });
    }

    public final boolean X0(JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485740168")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1485740168", new Object[]{this, jSONObject})).booleanValue();
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("global");
        if (jSONObject2 != null && (obj = jSONObject2.get("needReload")) != null) {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (obj instanceof Number) {
                return ((Number) obj).intValue() != 0;
            }
            if (obj instanceof String) {
                return ((String) obj).equalsIgnoreCase("true") || obj.equals("1");
            }
        }
        return false;
    }

    public final List Y0(ArrayList arrayList) {
        boolean z;
        OrderCheckBoxContext orderCheckBoxContextC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-301835871")) {
            return (List) iSurgeon.surgeon$dispatch("-301835871", new Object[]{this, arrayList});
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.E;
        List<x70.k> listC = (c0Var == null || (orderCheckBoxContextC = c0Var.c()) == null) ? null : orderCheckBoxContextC.c();
        if (listC == null) {
            listC = EmptyList.INSTANCE;
        }
        boolean z2 = !listC.isEmpty();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            IAncItemModel iAncItemModel = (IAncItemModel) obj;
            if (iAncItemModel instanceof OrderMergePaymentFloorViewModel) {
                OrderMergePaymentFloorViewModel orderMergePaymentFloorViewModel = (OrderMergePaymentFloorViewModel) iAncItemModel;
                List<x70.k> list = listC;
                ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((x70.k) it.next()).a());
                }
                orderMergePaymentFloorViewModel.e1(arrayList3);
                z = z2;
            } else {
                z = true;
            }
            if (z) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final void Z0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018527767")) {
            iSurgeon.surgeon$dispatch("-2018527767", new Object[]{this, str});
            return;
        }
        f fVar = this.b;
        ArrayList arrayListV = kotlin.collections.y.V(kotlin.collections.y.V(fVar.g(), fVar.d()), fVar.e());
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListV) {
            if (obj instanceof j) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((j) it.next()).a1(str);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayListV) {
            if (obj2 instanceof k0) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((k0) it2.next()).V0(str);
        }
    }

    @NotNull
    public final w1<List<AHETemplateItem>> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2070542285") ? (w1) iSurgeon.surgeon$dispatch("2070542285", new Object[]{this}) : this.s;
    }

    @NotNull
    public final com.aliexpress.android.order.viewmodel.a b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2020905849") ? (com.aliexpress.android.order.viewmodel.a) iSurgeon.surgeon$dispatch("2020905849", new Object[]{this}) : this.G;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1002230953") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1002230953", new Object[]{this}) : this.v;
    }

    @NotNull
    public final r d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1203689983") ? (r) iSurgeon.surgeon$dispatch("-1203689983", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1892256667") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1892256667", new Object[]{this}) : this.t;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1876127254") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1876127254", new Object[]{this}) : this.y;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "367969800") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("367969800", new Object[]{this}) : this.A;
    }

    @NotNull
    public final LiveData<String> g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1649682780") ? (LiveData) iSurgeon.surgeon$dispatch("1649682780", new Object[]{this}) : this.D;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "747599886") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("747599886", new Object[]{this}) : this.z;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<com.alibaba.arch.h> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1714751121") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1714751121", new Object[]{this}) : this.x;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1328907586") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1328907586", new Object[]{this}) : this.B;
    }

    @Nullable
    public final g i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "650355212") ? (g) iSurgeon.surgeon$dispatch("650355212", new Object[]{this}) : this.E;
    }

    @NotNull
    public final w1<w> j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-676303116") ? (w1) iSurgeon.surgeon$dispatch("-676303116", new Object[]{this}) : this.h;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1963649089")) {
            iSurgeon.surgeon$dispatch("1963649089", new Object[]{this, iVar});
        } else if (iVar != null) {
            iVar.a(true);
        }
    }

    @NotNull
    public final w1<String> m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1765241223") ? (w1) iSurgeon.surgeon$dispatch("1765241223", new Object[]{this}) : this.l;
    }

    @NotNull
    public final LiveData<Boolean> n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1532816415") ? (LiveData) iSurgeon.surgeon$dispatch("1532816415", new Object[]{this}) : this.j;
    }

    @NotNull
    public final w1<x70.j> o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1217198322") ? (w1) iSurgeon.surgeon$dispatch("1217198322", new Object[]{this}) : this.n;
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551522778")) {
            iSurgeon.surgeon$dispatch("551522778", new Object[]{this});
            return;
        }
        super.onCleared();
        ArrayList<jt.b> arrayListV = kotlin.collections.y.V(kotlin.collections.y.V((Collection) this.o.getValue(), (Iterable) this.p.getValue()), (Iterable) this.q.getValue());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1725783082")) {
            iSurgeon2.surgeon$dispatch("1725783082", new Object[]{this, arrayListV});
        } else {
            for (jt.b bVar : arrayListV) {
                if (bVar instanceof n0) {
                    ((n0) bVar).T0();
                } else if (bVar instanceof e0) {
                    ((e0) bVar).T0();
                } else if (bVar instanceof h) {
                    ((h) bVar).S0();
                }
            }
        }
        this.e.e();
        this.f.b();
        this.b.k();
    }

    @NotNull
    public final j0 p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1010614117") ? (j0) iSurgeon.surgeon$dispatch("1010614117", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<com.alibaba.arch.h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1406601492") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1406601492", new Object[]{this}) : this.w;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-94462407") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-94462407", new Object[]{this}) : this.u;
    }

    public final boolean s1() {
        String strF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1990250913")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1990250913", new Object[]{this})).booleanValue();
        }
        x70.j jVar = (x70.j) this.m.getValue();
        return (jVar == null || (strF = jVar.f()) == null || !(kotlin.text.w.E(strF) ^ true)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aliexpress.android.order.viewmodel.OrderListPageViewModel$injectContext$1$1$1] */
    public final void t1(List<? extends jt.b> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127439334")) {
            iSurgeon.surgeon$dispatch("-1127439334", new Object[]{this, list});
            return;
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.E;
        if (c0Var == null) {
            return;
        }
        for (jt.b bVar : list) {
            if (bVar instanceof m0) {
                m0 m0Var = (m0) bVar;
                m0Var.T0(c0Var);
                m0Var.a1(c0Var.c());
            } else if (bVar instanceof n0) {
                ((n0) bVar).W0(c0Var);
            } else if (bVar instanceof e0) {
                ((e0) bVar).U0(c0Var);
            } else if (bVar instanceof j) {
                ((j) bVar).g1(c0Var);
            } else if (bVar instanceof OrderMergePaymentFloorViewModel) {
                OrderMergePaymentFloorViewModel orderMergePaymentFloorViewModel = (OrderMergePaymentFloorViewModel) bVar;
                orderMergePaymentFloorViewModel.a1(c0Var);
                final com.aliexpress.android.order.usecase.e eVar = this.c;
                if (eVar != null) {
                    orderMergePaymentFloorViewModel.d1(new kv1.p<x70.h, kv1.l<? super x70.i<? extends JSONObject>, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderListPageViewModel$injectContext$1$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX INFO: renamed from: com.aliexpress.android.order.viewmodel.OrderListPageViewModel$injectContext$1$1$1$1, reason: invalid class name */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
                        @DebugMetadata(c = "com.aliexpress.android.order.viewmodel.OrderListPageViewModel$injectContext$1$1$1$1", f = "OrderListPageViewModel.kt", i = {}, l = {851}, m = "invokeSuspend", n = {}, s = {})
                        public static final class AnonymousClass1 extends SuspendLambda implements kv1.p<kotlinx.coroutines.e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            final /* synthetic */ kv1.l<x70.i<? extends JSONObject>, kotlin.l> $onResp;
                            final /* synthetic */ x70.h $params;
                            final /* synthetic */ com.aliexpress.android.order.usecase.e $useCase;
                            Object L$0;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            public AnonymousClass1(kv1.l<? super x70.i<? extends JSONObject>, kotlin.l> lVar, com.aliexpress.android.order.usecase.e eVar, x70.h hVar, kotlin.coroutines.e<? super AnonymousClass1> eVar2) {
                                super(2, eVar2);
                                this.$onResp = lVar;
                                this.$useCase = eVar;
                                this.$params = hVar;
                            }

                            @NotNull
                            public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "1148725025") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1148725025", new Object[]{this, obj, eVar}) : new AnonymousClass1(this.$onResp, this.$useCase, this.$params, eVar);
                            }

                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                kv1.l<x70.i<? extends JSONObject>, kotlin.l> lVar;
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "496159717")) {
                                    return iSurgeon.surgeon$dispatch("496159717", new Object[]{this, obj});
                                }
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i = this.label;
                                if (i == 0) {
                                    kotlin.g.b(obj);
                                    kv1.l<x70.i<? extends JSONObject>, kotlin.l> lVar2 = this.$onResp;
                                    com.aliexpress.android.order.usecase.e eVar = this.$useCase;
                                    x70.h hVar = this.$params;
                                    this.L$0 = lVar2;
                                    this.label = 1;
                                    Object objA = eVar.a(hVar, this);
                                    if (objA == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                    lVar = lVar2;
                                    obj = objA;
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    lVar = (kv1.l) this.L$0;
                                    kotlin.g.b(obj);
                                }
                                lVar.invoke(obj);
                                return kotlin.l.a;
                            }

                            @Nullable
                            public final Object invoke(@NotNull kotlinx.coroutines.e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                return InstrumentAPI.support(iSurgeon, "110072116") ? iSurgeon.surgeon$dispatch("110072116", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((x70.h) obj, (kv1.l<? super x70.i<? extends JSONObject>, kotlin.l>) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull x70.h hVar, @NotNull kv1.l<? super x70.i<? extends JSONObject>, kotlin.l> lVar) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1803247848")) {
                                iSurgeon2.surgeon$dispatch("-1803247848", new Object[]{this, hVar, lVar});
                                return;
                            }
                            kotlin.jvm.internal.i.f(hVar, "params");
                            kotlin.jvm.internal.i.f(lVar, "onResp");
                            kotlinx.coroutines.f.a(w0.a(this.this$0), (kotlinx.coroutines.z) null, (CoroutineStart) null, new AnonymousClass1(lVar, eVar, hVar, null), 3);
                        }
                    });
                }
            } else if (bVar instanceof h) {
                ((h) bVar).T0(c0Var);
            }
        }
    }

    public final void u1(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891794530")) {
            iSurgeon.surgeon$dispatch("-1891794530", new Object[]{this, jSONObject});
        } else {
            JSONObject jSONObject2 = jSONObject.getJSONObject("page");
            z70.c.c(z70.c.b(z70.c.a(), jSONObject2 != null ? jSONObject2.getJSONObject("global_price_local_config") : null));
        }
    }

    public final void v1(@NotNull x70.g gVar, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050691826")) {
            iSurgeon.surgeon$dispatch("-2050691826", new Object[]{this, gVar, str});
            return;
        }
        kotlin.jvm.internal.i.f(gVar, "params");
        this.F = gVar;
        Map<String, String> mapE = gVar.e();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1156439997")) {
            iSurgeon2.surgeon$dispatch("-1156439997", new Object[]{this, mapE});
        } else if (!mapE.isEmpty()) {
            j0 j0Var = this.e;
            j0Var.d().clear();
            j0Var.d().putAll(mapE);
        }
        kotlinx.coroutines.f.a(w0.a(this), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderListPageViewModel$loadOrderList$1(this, gVar, str, null), 3);
    }

    public final void x1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1067112640")) {
            iSurgeon.surgeon$dispatch("1067112640", new Object[]{this});
        } else {
            this.f.a(x70.f.a.a);
        }
    }

    public final void y1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827362290")) {
            iSurgeon.surgeon$dispatch("1827362290", new Object[]{this});
        } else {
            this.f.a(x70.f.b.a);
        }
    }

    public final void z1(@NotNull JSONObject jSONObject) {
        OrderPageConfig orderPageConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416894749")) {
            iSurgeon.surgeon$dispatch("1416894749", new Object[]{this, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "response");
        JSONObject jSONObject2 = jSONObject.getJSONObject("global");
        if (jSONObject2 == null || (orderPageConfigA = b0.a.a(jSONObject2, "ListPage_parseResponse")) == null) {
            return;
        }
        this.i.j(Boolean.valueOf(kotlin.jvm.internal.i.a(orderPageConfigA.getRefreshPage(), Boolean.TRUE)));
        String orderStatus = orderPageConfigA.getOrderStatus();
        if (orderStatus != null) {
            if (kotlin.text.w.E(orderStatus)) {
                orderStatus = null;
            }
            if (orderStatus != null) {
                this.f.m(com.alibaba.global.payment.cards.d.a("orderStatus", orderStatus));
            }
        }
        OrderResponseAction response = orderPageConfigA.getResponse();
        if (response == null) {
            return;
        }
        this.H.a(response, true);
    }
}
