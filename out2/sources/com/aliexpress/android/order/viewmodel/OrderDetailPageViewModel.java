package com.aliexpress.android.order.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.types.OrderOpenPageInfo;
import com.aliexpress.android.order.types.OrderPageConfig;
import com.aliexpress.android.order.types.OrderResponseAction;
import com.aliexpress.android.order.ui.OrderDetailActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.flow.x1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderDetailPageViewModel extends v0 implements com.aliexpress.anc.core.container.vm.o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public String A;

    @NotNull
    public final a B;

    @NotNull
    public final g0 C;

    @NotNull
    public final com.aliexpress.android.order.usecase.c a;

    @NotNull
    public final f b;

    @Nullable
    public final com.aliexpress.android.order.usecase.f c;

    @NotNull
    public final p d;

    @NotNull
    public final j0 e;

    @NotNull
    public final r f;

    @NotNull
    public final StateFlowImpl g;

    @NotNull
    public final StateFlowImpl h;

    @NotNull
    public final StateFlowImpl i;

    @NotNull
    public final StateFlowImpl j;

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
    public final androidx.lifecycle.e0<List<IAncItemModel>> p;

    @NotNull
    public final androidx.lifecycle.e0<List<IAncItemModel>> q;

    @NotNull
    public final androidx.lifecycle.e0<List<IAncItemModel>> r;

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.h> s;

    @NotNull
    public final androidx.lifecycle.e0<com.alibaba.arch.h> t;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> u;

    @NotNull
    public final androidx.lifecycle.e0<Boolean> v;

    @NotNull
    public final androidx.lifecycle.e0<List<List<IAncItemModel>>> w;

    @NotNull
    public final androidx.lifecycle.e0<JSONObject> x;

    @Nullable
    public com.aliexpress.android.order.ui.c0 y;

    @Nullable
    public OrderBottomActionButtonModel.DialogData z;

    public OrderDetailPageViewModel(com.aliexpress.android.order.usecase.c cVar, f fVar, com.aliexpress.android.order.usecase.f fVar2) {
        r rVar = new r();
        p pVar = new p(0);
        this.a = cVar;
        this.b = fVar;
        this.c = fVar2;
        this.d = pVar;
        j0 j0Var = new j0();
        this.e = j0Var;
        this.f = rVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055741626")) {
            iSurgeon.surgeon$dispatch("2055741626", new Object[]{this});
        } else {
            fVar.a(new i());
            fVar.a(new k0.a());
            fVar.a(new l0.a());
            fVar.a(new f0());
            fVar.a(new k());
            fVar.a(new m());
            fVar.a(new v());
            fVar.a(new d0());
            fVar.a(new c());
            fVar.a(new a0());
            fVar.a(new e());
        }
        j0Var.g(OrderDetailActivity.PAGE_NAME);
        StateFlowImpl stateFlowImplA = x1.a(n.b.a);
        this.g = stateFlowImplA;
        this.h = stateFlowImplA;
        StateFlowImpl stateFlowImplA2 = x1.a(InitSecurityBridge.BLANK_STRING);
        this.i = stateFlowImplA2;
        this.j = stateFlowImplA2;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.k = x1.a(emptyList);
        this.l = x1.a(emptyList);
        this.m = x1.a(emptyList);
        StateFlowImpl stateFlowImplA3 = x1.a((Object) null);
        this.n = stateFlowImplA3;
        this.o = stateFlowImplA3;
        this.p = new androidx.lifecycle.e0<>();
        this.q = new androidx.lifecycle.e0<>();
        this.r = new androidx.lifecycle.e0<>();
        this.s = new androidx.lifecycle.e0<>();
        this.t = new androidx.lifecycle.e0<>();
        Boolean bool = Boolean.FALSE;
        this.u = new androidx.lifecycle.e0<>(bool);
        this.v = new androidx.lifecycle.e0<>(bool);
        new androidx.lifecycle.e0();
        this.w = new androidx.lifecycle.e0<>();
        this.x = new androidx.lifecycle.e0<>();
        this.A = InitSecurityBridge.BLANK_STRING;
        this.B = new a(new kv1.a<g>() { // from class: com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel$bottomActionRouter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final g m862invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-1481485818") ? (g) iSurgeon2.surgeon$dispatch("-1481485818", new Object[]{this}) : this.this$0.c1();
            }
        });
        this.C = new g0(rVar);
    }

    public static final void N0(OrderDetailPageViewModel orderDetailPageViewModel, JSONObject jSONObject) {
        f fVar = orderDetailPageViewModel.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1561223560")) {
            iSurgeon.surgeon$dispatch("1561223560", new Object[]{orderDetailPageViewModel, jSONObject});
            return;
        }
        try {
            fVar.i(jSONObject);
            List<AHETemplateItem> listC = fVar.c();
            if (listC != null) {
                orderDetailPageViewModel.n.setValue(listC);
            }
            orderDetailPageViewModel.k.setValue(fVar.g());
            orderDetailPageViewModel.l.setValue(fVar.d());
            orderDetailPageViewModel.m.setValue(fVar.e());
            orderDetailPageViewModel.i1(fVar.g());
            orderDetailPageViewModel.i1(fVar.d());
            orderDetailPageViewModel.i1(fVar.e());
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarN = orderDetailPageViewModel.n();
            List<jt.b> listG = fVar.g();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (obj instanceof IAncItemModel) {
                    arrayList.add(obj);
                }
            }
            e0VarN.j(arrayList);
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarL = orderDetailPageViewModel.L();
            List<jt.b> listD = fVar.d();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listD) {
                if (obj2 instanceof IAncItemModel) {
                    arrayList2.add(obj2);
                }
            }
            e0VarL.j(arrayList2);
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarH = orderDetailPageViewModel.H();
            List<jt.b> listE = fVar.e();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listE) {
                if (obj3 instanceof IAncItemModel) {
                    arrayList3.add(obj3);
                }
            }
            e0VarH.j(arrayList3);
            orderDetailPageViewModel.getState().j(com.alibaba.arch.h.d);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.c("OrderDetailPageVM", ah1.d.a(e, new StringBuilder("loadOrderDetail parse failed: ")), new Object[0]);
            androidx.lifecycle.e0<com.alibaba.arch.h> state = orderDetailPageViewModel.getState();
            com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
            state.j(com.alibaba.arch.h.a.a(e.getMessage(), e));
        }
    }

    public static final void O0(OrderDetailPageViewModel orderDetailPageViewModel, JSONObject jSONObject) {
        f fVar = orderDetailPageViewModel.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1251897663")) {
            iSurgeon.surgeon$dispatch("-1251897663", new Object[]{orderDetailPageViewModel, jSONObject});
            return;
        }
        try {
            orderDetailPageViewModel.f.c();
            fVar.l();
            fVar.j(jSONObject);
            List<AHETemplateItem> listC = fVar.c();
            if (listC != null) {
                orderDetailPageViewModel.n.setValue(listC);
            }
            orderDetailPageViewModel.k.setValue(fVar.g());
            orderDetailPageViewModel.l.setValue(fVar.d());
            orderDetailPageViewModel.m.setValue(fVar.e());
            orderDetailPageViewModel.i1(fVar.g());
            orderDetailPageViewModel.i1(fVar.d());
            orderDetailPageViewModel.i1(fVar.e());
            orderDetailPageViewModel.q1();
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarN = orderDetailPageViewModel.n();
            List<jt.b> listG = fVar.g();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (obj instanceof IAncItemModel) {
                    arrayList.add(obj);
                }
            }
            e0VarN.j(arrayList);
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarL = orderDetailPageViewModel.L();
            List<jt.b> listD = fVar.d();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listD) {
                if (obj2 instanceof IAncItemModel) {
                    arrayList2.add(obj2);
                }
            }
            e0VarL.j(arrayList2);
            androidx.lifecycle.e0<List<IAncItemModel>> e0VarH = orderDetailPageViewModel.H();
            List<jt.b> listE = fVar.e();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listE) {
                if (obj3 instanceof IAncItemModel) {
                    arrayList3.add(obj3);
                }
            }
            e0VarH.j(arrayList3);
            orderDetailPageViewModel.getState().j(com.alibaba.arch.h.d);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.c("OrderDetailPageVM", ah1.d.a(e, new StringBuilder("applyAsyncReload parse failed: ")), new Object[0]);
            androidx.lifecycle.e0<com.alibaba.arch.h> state = orderDetailPageViewModel.getState();
            com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
            state.j(com.alibaba.arch.h.a.a(e.getMessage(), e));
        }
    }

    public static final boolean P0(OrderDetailPageViewModel orderDetailPageViewModel, JSONObject jSONObject) {
        Object obj;
        orderDetailPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435623701")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-435623701", new Object[]{orderDetailPageViewModel, jSONObject})).booleanValue();
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("global");
        if (jSONObject2 != null && (obj = jSONObject2.get("needReload")) != null) {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (!(obj instanceof Number) ? !(!(obj instanceof String) || (!((String) obj).equalsIgnoreCase("true") && !obj.equals("1"))) : ((Number) obj).intValue() != 0) {
                return true;
            }
        }
        return false;
    }

    public static final void S0(OrderDetailPageViewModel orderDetailPageViewModel, JSONObject jSONObject) {
        OrderPageConfig orderPageConfigA;
        OrderResponseAction response;
        orderDetailPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942616981")) {
            iSurgeon.surgeon$dispatch("1942616981", new Object[]{orderDetailPageViewModel, jSONObject});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("global");
        if (jSONObject2 == null || (orderPageConfigA = b0.a.a(jSONObject2, "DetailPage_dispatchAsyncResponseAction")) == null || (response = orderPageConfigA.getResponse()) == null) {
            return;
        }
        orderDetailPageViewModel.C.a(response, false);
    }

    public static final void T0(OrderDetailPageViewModel orderDetailPageViewModel, q.b bVar, com.aliexpress.android.order.usecase.f fVar) {
        orderDetailPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1552316679")) {
            iSurgeon.surgeon$dispatch("-1552316679", new Object[]{orderDetailPageViewModel, bVar, fVar});
            return;
        }
        IGalaxyComponent iGalaxyComponentC = bVar.c();
        String string = InitSecurityBridge.BLANK_STRING;
        if (iGalaxyComponentC == null) {
            orderDetailPageViewModel.g.setValue(new n.a(InitSecurityBridge.BLANK_STRING));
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
        if (InstrumentAPI.support(iSurgeon2, "-1891046662")) {
            string = (String) iSurgeon2.surgeon$dispatch("-1891046662", new Object[]{orderDetailPageViewModel, objB});
        } else if (objB != null) {
            string = objB instanceof String ? (String) objB : objB.toString();
        }
        iGalaxyComponentC.writeFields("actionData", string);
        kotlinx.coroutines.f.a(w0.a(orderDetailPageViewModel), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderDetailPageViewModel$handleAsyncRequest$2(orderDetailPageViewModel, fVar, orderDetailPageViewModel.b.b(iGalaxyComponentC), iGalaxyComponentC, null), 3);
    }

    public static final void U0(OrderDetailPageViewModel orderDetailPageViewModel) {
        orderDetailPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14623939")) {
            iSurgeon.surgeon$dispatch("-14623939", new Object[]{orderDetailPageViewModel});
            return;
        }
        List list = (List) orderDetailPageViewModel.n().d();
        if (list != null) {
            orderDetailPageViewModel.n().j(kotlin.collections.y.i0(list));
        }
        List list2 = (List) orderDetailPageViewModel.L().d();
        if (list2 != null) {
            orderDetailPageViewModel.L().j(kotlin.collections.y.i0(list2));
        }
        List list3 = (List) orderDetailPageViewModel.H().d();
        if (list3 != null) {
            orderDetailPageViewModel.H().j(kotlin.collections.y.i0(list3));
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001239570")) {
            iSurgeon.surgeon$dispatch("1001239570", new Object[]{this, aVar});
        } else {
            aVar.a(true);
        }
    }

    @Nullable
    public final OrderBottomActionButtonModel.DialogData V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442090189")) {
            return (OrderBottomActionButtonModel.DialogData) iSurgeon.surgeon$dispatch("-442090189", new Object[]{this});
        }
        OrderBottomActionButtonModel.DialogData dialogData = this.z;
        if (dialogData != null && this.d.b(dialogData)) {
            return dialogData;
        }
        return null;
    }

    public final void W0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592854500")) {
            iSurgeon.surgeon$dispatch("-1592854500", new Object[]{this, str});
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
    public final w1<List<AHETemplateItem>> X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "264414394") ? (w1) iSurgeon.surgeon$dispatch("264414394", new Object[]{this}) : this.o;
    }

    @NotNull
    public final a Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-959371610") ? (a) iSurgeon.surgeon$dispatch("-959371610", new Object[]{this}) : this.B;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1157620726") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1157620726", new Object[]{this}) : this.r;
    }

    @NotNull
    public final r a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1106943628") ? (r) iSurgeon.surgeon$dispatch("-1106943628", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-476922537") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-476922537", new Object[]{this}) : this.u;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1581287278") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1581287278", new Object[]{this}) : this.p;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1192635454") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1192635454", new Object[]{this}) : this.t;
    }

    @Nullable
    public final g c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1811820345") ? (g) iSurgeon.surgeon$dispatch("1811820345", new Object[]{this}) : this.y;
    }

    @NotNull
    public final w1<n> d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831692889") ? (w1) iSurgeon.surgeon$dispatch("-831692889", new Object[]{this}) : this.h;
    }

    @NotNull
    public final w1<String> e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2104052806") ? (w1) iSurgeon.surgeon$dispatch("-2104052806", new Object[]{this}) : this.j;
    }

    @NotNull
    public final j0 f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1307223912") ? (j0) iSurgeon.surgeon$dispatch("-1307223912", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1903286981") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-1903286981", new Object[]{this}) : this.w;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<com.alibaba.arch.h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1745688985") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1745688985", new Object[]{this}) : this.s;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1797716353") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("1797716353", new Object[]{this}) : this.v;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public final androidx.lifecycle.e0<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "216506982") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("216506982", new Object[]{this}) : this.q;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "806791919") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("806791919", new Object[]{this}) : this.x;
    }

    public final void i1(List<? extends jt.b> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278654073")) {
            iSurgeon.surgeon$dispatch("-1278654073", new Object[]{this, list});
            return;
        }
        com.aliexpress.android.order.ui.c0 c0Var = this.y;
        if (c0Var == null) {
            return;
        }
        for (jt.b bVar : list) {
            if (bVar instanceof d) {
                ((d) bVar).V0(c0Var);
            } else if (bVar instanceof c0) {
                ((c0) bVar).V0(c0Var);
            } else if (bVar instanceof e0) {
                ((e0) bVar).U0(c0Var);
            } else if (bVar instanceof j) {
                ((j) bVar).g1(c0Var);
            } else if (bVar instanceof h) {
                ((h) bVar).T0(c0Var);
            }
        }
    }

    public final void j1(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221834651")) {
            iSurgeon.surgeon$dispatch("-221834651", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "tradeOrderId");
        this.A = str;
        kotlinx.coroutines.f.a(w0.a(this), (kotlinx.coroutines.z) null, (CoroutineStart) null, new OrderDetailPageViewModel$loadOrderDetail$1(this, str, null), 3);
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049506356")) {
            iSurgeon.surgeon$dispatch("1049506356", new Object[]{this, iVar});
        } else if (iVar != null) {
            iVar.a(true);
        }
    }

    public final void m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360291917")) {
            iSurgeon.surgeon$dispatch("-1360291917", new Object[]{this});
        } else {
            this.f.a(x70.f.a.a);
        }
    }

    public final void n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1382567455")) {
            iSurgeon.surgeon$dispatch("1382567455", new Object[]{this});
        } else {
            this.f.a(x70.f.b.a);
        }
    }

    public final void o1(@NotNull JSONObject jSONObject) {
        OrderPageConfig orderPageConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842568016")) {
            iSurgeon.surgeon$dispatch("1842568016", new Object[]{this, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(jSONObject, "response");
        JSONObject jSONObject2 = jSONObject.getJSONObject("global");
        if (jSONObject2 == null || (orderPageConfigA = b0.a.a(jSONObject2, "DetailPage_parseResponse")) == null) {
            return;
        }
        this.z = orderPageConfigA.getExitPageDialog();
        String orderStatus = orderPageConfigA.getOrderStatus();
        r rVar = this.f;
        if (orderStatus != null) {
            if (kotlin.text.w.E(orderStatus)) {
                orderStatus = null;
            }
            if (orderStatus != null) {
                rVar.m(kotlin.collections.h0.b(new Pair("orderStatus", orderStatus)));
            }
        }
        OrderResponseAction response = orderPageConfigA.getResponse();
        if (response != null ? this.C.a(response, true) : false) {
            return;
        }
        OrderOpenPageInfo openPageInfo = orderPageConfigA.getOpenPageInfo();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "595875804")) {
            iSurgeon2.surgeon$dispatch("595875804", new Object[]{this, openPageInfo});
            return;
        }
        String pageURL = openPageInfo != null ? openPageInfo.getPageURL() : null;
        if (openPageInfo == null || !openPageInfo.getAutoOpen() || pageURL == null || pageURL.length() == 0) {
            return;
        }
        rVar.e(new q.d(pageURL, null, null, 6));
    }

    public final void onCleared() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992907321")) {
            iSurgeon.surgeon$dispatch("-992907321", new Object[]{this});
            return;
        }
        super.onCleared();
        ArrayList<jt.b> arrayListV = kotlin.collections.y.V(kotlin.collections.y.V((Collection) this.k.getValue(), (Iterable) this.l.getValue()), (Iterable) this.m.getValue());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1574568343")) {
            iSurgeon2.surgeon$dispatch("1574568343", new Object[]{this, arrayListV});
        } else {
            for (jt.b bVar : arrayListV) {
                if (bVar instanceof d) {
                    ((d) bVar).T0();
                } else if (bVar instanceof c0) {
                    ((c0) bVar).U0();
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

    public final void p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-148285390")) {
            iSurgeon.surgeon$dispatch("-148285390", new Object[]{this});
        } else if (this.A.length() > 0) {
            j1(this.A);
        }
    }

    public final void q1() {
        String compName;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1769845407")) {
            iSurgeon.surgeon$dispatch("1769845407", new Object[]{this});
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

    public final void r1(@NotNull final com.aliexpress.android.order.ui.c0 c0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660764039")) {
            iSurgeon.surgeon$dispatch("660764039", new Object[]{this, c0Var});
            return;
        }
        this.y = c0Var;
        kv1.l<x70.e, kotlin.l> lVar = new kv1.l<x70.e, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel$setPageContext$1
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
                if (InstrumentAPI.support(iSurgeon2, "-1333175362")) {
                    iSurgeon2.surgeon$dispatch("-1333175362", new Object[]{this, eVar});
                    return;
                }
                kotlin.jvm.internal.i.f(eVar, "event");
                if (eVar instanceof x70.e.a) {
                    OrderDetailPageViewModel.U0(this.this$0);
                } else {
                    boolean z = eVar instanceof x70.e.b;
                }
            }
        };
        r rVar = this.f;
        rVar.g(lVar);
        a aVar = this.B;
        rVar.h(new OrderDetailPageViewModel$setPageContext$2(aVar));
        final com.aliexpress.android.order.usecase.f fVar = this.c;
        if (fVar != null) {
            aVar.c(new kv1.l<q.b, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel$setPageContext$3$1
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
                    if (InstrumentAPI.support(iSurgeon2, "1284178164")) {
                        iSurgeon2.surgeon$dispatch("1284178164", new Object[]{this, bVar});
                    } else {
                        kotlin.jvm.internal.i.f(bVar, "event");
                        OrderDetailPageViewModel.T0(this.this$0, bVar, fVar);
                    }
                }
            });
        }
        rVar.j(new kv1.p<String, Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel$setPageContext$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (Map<String, String>) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str, @NotNull Map<String, String> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-702667949")) {
                    iSurgeon2.surgeon$dispatch("-702667949", new Object[]{this, str, map});
                    return;
                }
                kotlin.jvm.internal.i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
                kotlin.jvm.internal.i.f(map, "params");
                ke.i.u(str, map);
            }
        });
        rVar.i(new kv1.l<Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.viewmodel.OrderDetailPageViewModel$setPageContext$5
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
                if (InstrumentAPI.support(iSurgeon2, "795406622")) {
                    iSurgeon2.surgeon$dispatch("795406622", new Object[]{this, map});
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
}
