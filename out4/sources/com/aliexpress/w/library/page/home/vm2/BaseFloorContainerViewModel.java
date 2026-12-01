package com.aliexpress.w.library.page.home.vm2;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import aq0.a0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.arch.h;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.vm.k;
import com.aliexpress.anc.core.container.vm.o;
import com.aliexpress.android.moduleaisku.viewmodel.s0;
import com.aliexpress.android.moduleaisku.viewmodel.t0;
import com.aliexpress.w.counter.signup.WSignUpCounterFragment2;
import com.aliexpress.w.library.page.home.bean.HomeHeaderBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.s;
import kotlin.collections.v;
import kotlin.jvm.internal.SourceDebugExtension;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nBaseFloorContainerViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFloorContainerViewModel.kt\ncom/aliexpress/w/library/page/home/vm2/BaseFloorContainerViewModel\n+ 2 LiveDataUtil.kt\ncom/alibaba/arch/lifecycle/LiveDataUtilKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Actions.kt\ncom/aliexpress/w/library/page/home/component/action/ActionsKt\n*L\n1#1,156:1\n12#2,2:157\n14#2,5:166\n352#3,7:159\n2634#4:171\n800#4,11:174\n1549#4:185\n1620#4,2:186\n1622#4:189\n1855#4:196\n1856#4:201\n800#4,11:206\n1549#4:217\n1620#4,2:218\n1622#4:221\n1855#4:228\n1856#4:233\n800#4,11:238\n1549#4:249\n1620#4,2:250\n1622#4:253\n1855#4:260\n1856#4:265\n1#5:172\n45#6:173\n46#6:188\n47#6,6:190\n53#6,4:197\n57#6,3:202\n45#6:205\n46#6:220\n47#6,6:222\n53#6,4:229\n57#6,3:234\n45#6:237\n46#6:252\n47#6,6:254\n53#6,4:261\n57#6,3:266\n*S KotlinDebug\n*F\n+ 1 BaseFloorContainerViewModel.kt\ncom/aliexpress/w/library/page/home/vm2/BaseFloorContainerViewModel\n*L\n111#1:157,2\n111#1:166,5\n111#1:159,7\n69#1:171\n81#1:174,11\n81#1:185\n81#1:186,2\n81#1:189\n81#1:196\n81#1:201\n87#1:206,11\n87#1:217\n87#1:218,2\n87#1:221\n87#1:228\n87#1:233\n93#1:238,11\n93#1:249\n93#1:250,2\n93#1:253\n93#1:260\n93#1:265\n69#1:172\n81#1:173\n81#1:188\n81#1:190,6\n81#1:197,4\n81#1:202,3\n87#1:205\n87#1:220\n87#1:222,6\n87#1:229,4\n87#1:234,3\n93#1:237\n93#1:252\n93#1:254,6\n93#1:261,4\n93#1:266,3\n*E\n"})
public abstract class BaseFloorContainerViewModel<T> extends v0 implements o, eg0.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<T> a;

    @NotNull
    public final d0<i<lt.c>> b;

    @NotNull
    public final e0<JSONObject> c = new e0<>();

    @Nullable
    public WSignUpCounterFragment2 d;

    @NotNull
    public final d0 e;

    @NotNull
    public final d0 f;

    @NotNull
    public final d0 g;

    @NotNull
    public final d0 h;

    @NotNull
    public final d0 i;

    @NotNull
    public final d0 j;

    @NotNull
    public final d0 k;

    @NotNull
    public final d0 l;

    @NotNull
    public final com.aliexpress.w.library.page.base.c m;

    @NotNull
    public final e0<Boolean> n;

    @NotNull
    public final e0<Boolean> o;

    @NotNull
    public final e0<h> p;

    @NotNull
    public final e0<List<List<IAncItemModel>>> q;

    @NotNull
    public final e0<JSONObject> r;

    @SourceDebugExtension({"SMAP\nLiveDataUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveDataUtil.kt\ncom/alibaba/arch/lifecycle/LiveDataUtilKt$safeValue$observer$1$1\n*L\n1#1,18:1\n*E\n"})
    public static final class a<T> implements f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1391107109")) {
                iSurgeon.surgeon$dispatch("-1391107109", new Object[]{this, t});
            }
        }
    }

    public BaseFloorContainerViewModel(@NotNull e0<T> e0Var, @NotNull d0<i<lt.c>> d0Var) {
        this.a = e0Var;
        this.b = d0Var;
        d0 d0VarB = u0.b(d0Var, new com.aliexpress.anc.core.container.vm.e(this, 1));
        this.e = u0.b(d0Var, new b());
        this.f = u0.b(d0VarB, new com.alibaba.global.verifysdk.card.o(1));
        this.g = u0.b(d0VarB, new c());
        this.h = u0.b(d0VarB, new d());
        d0 d0VarB2 = u0.b(d0VarB, new k(this, 1));
        this.i = d0VarB2;
        this.j = u0.c(d0VarB2, new s0(1));
        this.k = u0.c(d0VarB2, new t0(1));
        u0.c(d0VarB2, new e());
        this.l = u0.b(d0VarB, new f());
        this.m = new com.aliexpress.w.library.page.base.c();
        this.n = new e0<>();
        this.o = new e0<>();
        this.p = new e0<>();
        this.q = new e0<>();
        new e0();
        this.r = new e0<>();
    }

    public static List N0(lt.c cVar) {
        List listC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343282018")) {
            return (List) iSurgeon.surgeon$dispatch("-343282018", new Object[]{cVar});
        }
        return (cVar == null || (listC = cVar.c()) == null) ? new ArrayList() : listC;
    }

    public static LiveData O0(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019120228")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-2019120228", new Object[]{list});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (T t : list) {
            if (t instanceof com.aliexpress.w.library.page.home.component.action.c) {
                arrayList.add(t);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((com.aliexpress.w.library.page.home.component.action.c) ((com.aliexpress.w.library.page.home.component.action.a) it.next())).S());
        }
        int size = arrayList2.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (LiveData) arrayList2.get(0);
        }
        final d0 d0Var = new d0();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            d0Var.n((LiveData) it2.next(), new com.aliexpress.w.library.page.home.component.action.f(new l<com.alibaba.arch.lifecycle.b<? extends yd1.c>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel$exposureEvent$lambda$12$$inlined$mergeEvent$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((com.alibaba.arch.lifecycle.b<? extends yd1.c>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(com.alibaba.arch.lifecycle.b<? extends yd1.c> bVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1590947285")) {
                        iSurgeon2.surgeon$dispatch("-1590947285", new Object[]{this, bVar});
                    } else {
                        d0Var.m(bVar);
                    }
                }
            }));
        }
        return d0Var;
    }

    public static List P0(lt.c cVar) {
        List listD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1858350383")) {
            return (List) iSurgeon.surgeon$dispatch("1858350383", new Object[]{cVar});
        }
        return (cVar == null || (listD = cVar.d()) == null) ? new ArrayList() : listD;
    }

    public static List S0(BaseFloorContainerViewModel baseFloorContainerViewModel, lt.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-74253666")) {
            return (List) iSurgeon.surgeon$dispatch("-74253666", new Object[]{baseFloorContainerViewModel, cVar});
        }
        kotlin.jvm.internal.i.f(baseFloorContainerViewModel, "this$0");
        if (cVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(cVar.e());
        arrayList.addAll(cVar.c());
        arrayList.addAll(cVar.d());
        ArrayList<zd1.a> arrayListT = v.t(arrayList, zd1.a.class);
        for (zd1.a aVar : arrayListT) {
            aVar.S0(baseFloorContainerViewModel.d);
            aVar.setDispatchHandler(baseFloorContainerViewModel);
            aVar.P0();
        }
        return arrayListT;
    }

    public static LiveData T0(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949583670")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-949583670", new Object[]{list});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (T t : list) {
            if (t instanceof com.aliexpress.w.library.page.home.component.action.b) {
                arrayList.add(t);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((com.aliexpress.w.library.page.home.component.action.b) ((com.aliexpress.w.library.page.home.component.action.a) it.next())).d());
        }
        int size = arrayList2.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (LiveData) arrayList2.get(0);
        }
        final d0 d0Var = new d0();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            d0Var.n((LiveData) it2.next(), new com.aliexpress.w.library.page.home.component.action.f(new l<com.alibaba.arch.lifecycle.b<? extends yd1.b>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel$clickRecordEvent$lambda$10$$inlined$mergeEvent$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((com.alibaba.arch.lifecycle.b<? extends yd1.b>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(com.alibaba.arch.lifecycle.b<? extends yd1.b> bVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1073595547")) {
                        iSurgeon2.surgeon$dispatch("1073595547", new Object[]{this, bVar});
                    } else {
                        d0Var.m(bVar);
                    }
                }
            }));
        }
        return d0Var;
    }

    public static List U0(lt.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1899912720")) {
            return (List) iSurgeon.surgeon$dispatch("-1899912720", new Object[]{cVar});
        }
        if (cVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List listA = cVar.a();
        if (listA != null) {
            arrayList.addAll(listA);
        }
        return arrayList;
    }

    public static LiveData V0(List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1473093073")) {
            return (LiveData) iSurgeon.surgeon$dispatch("1473093073", new Object[]{list});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (T t : list) {
            if (t instanceof com.aliexpress.w.library.page.home.component.action.e) {
                arrayList.add(t);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((com.aliexpress.w.library.page.home.component.action.e) ((com.aliexpress.w.library.page.home.component.action.a) it.next())).s());
        }
        int size = arrayList2.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (LiveData) arrayList2.get(0);
        }
        final d0 d0Var = new d0();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            d0Var.n((LiveData) it2.next(), new com.aliexpress.w.library.page.home.component.action.f(new l<com.alibaba.arch.lifecycle.b<? extends HomeHeaderBean>, kotlin.l>() { // from class: com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel$updateHeader$lambda$14$$inlined$mergeEvent$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((com.alibaba.arch.lifecycle.b<? extends HomeHeaderBean>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(com.alibaba.arch.lifecycle.b<? extends HomeHeaderBean> bVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1449772894")) {
                        iSurgeon2.surgeon$dispatch("-1449772894", new Object[]{this, bVar});
                    } else {
                        d0Var.m(bVar);
                    }
                }
            }));
        }
        return d0Var;
    }

    public static lt.c W0(BaseFloorContainerViewModel baseFloorContainerViewModel, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574100701")) {
            return (lt.c) iSurgeon.surgeon$dispatch("574100701", new Object[]{baseFloorContainerViewModel, iVar});
        }
        kotlin.jvm.internal.i.f(baseFloorContainerViewModel, "this$0");
        baseFloorContainerViewModel.c.m(baseFloorContainerViewModel.c1().a.getGlobal());
        if (iVar != null) {
            return (lt.c) iVar.b;
        }
        return null;
    }

    public static h X0(i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745393834")) {
            return (h) iSurgeon.surgeon$dispatch("-1745393834", new Object[]{iVar});
        }
        if (iVar != null) {
            return iVar.a;
        }
        return null;
    }

    public static List Y0(lt.c cVar) {
        List listE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2029935031")) {
            return (List) iSurgeon.surgeon$dispatch("-2029935031", new Object[]{cVar});
        }
        return (cVar == null || (listE = cVar.e()) == null) ? new ArrayList() : listE;
    }

    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000937882")) {
            iSurgeon.surgeon$dispatch("-2000937882", new Object[]{this, aVar});
        }
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<yd1.c>> D0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1776267349") ? (LiveData) iSurgeon.surgeon$dispatch("1776267349", new Object[]{this}) : this.k;
    }

    @NotNull
    public final LiveData<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-7635026") ? (LiveData) iSurgeon.surgeon$dispatch("-7635026", new Object[]{this}) : this.h;
    }

    @NotNull
    public final e0<JSONObject> I() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "323649974") ? (e0) iSurgeon.surgeon$dispatch("323649974", new Object[]{this}) : this.c;
    }

    @NotNull
    public final LiveData<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-781190658") ? (LiveData) iSurgeon.surgeon$dispatch("-781190658", new Object[]{this}) : this.g;
    }

    @NotNull
    public final LiveData<List<zd1.a>> Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-766404343") ? (LiveData) iSurgeon.surgeon$dispatch("-766404343", new Object[]{this}) : this.i;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.lifecycle.b<yd1.b>> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1796386463") ? (LiveData) iSurgeon.surgeon$dispatch("-1796386463", new Object[]{this}) : this.j;
    }

    public final LiveData b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-655105621") ? (e0) iSurgeon.surgeon$dispatch("-655105621", new Object[]{this}) : this.o;
    }

    @NotNull
    public final LiveData<List<AHETemplateItem>> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1101184704") ? (LiveData) iSurgeon.surgeon$dispatch("1101184704", new Object[]{this}) : this.l;
    }

    public final LiveData c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1416117870") ? (e0) iSurgeon.surgeon$dispatch("-1416117870", new Object[]{this}) : this.p;
    }

    @NotNull
    public abstract lt.e c1();

    @NotNull
    public final d0<i<lt.c>> d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "512484897") ? (d0) iSurgeon.surgeon$dispatch("512484897", new Object[]{this}) : this.b;
    }

    public final boolean dispatch(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-477543576")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-477543576", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        return this.m.dispatch(aVar);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1447877107")) {
            iSurgeon.surgeon$dispatch("-1447877107", new Object[]{this});
            return;
        }
        e0<T> e0Var = this.a;
        if (e0Var.d() != null) {
            e0Var.m(e0Var.d());
        }
    }

    public final void e1(@Nullable lt.c cVar) {
        Object objD;
        h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1159906797")) {
            iSurgeon.surgeon$dispatch("-1159906797", new Object[]{this, cVar});
            return;
        }
        d0<i<lt.c>> d0Var = this.b;
        if (d0Var == null || d0Var.e()) {
            objD = d0Var.d();
        } else {
            LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
            Object obj = linkedHashMap.get(i.class);
            if (obj == null) {
                obj = a.a;
                linkedHashMap.put(i.class, obj);
            }
            f0 f0Var = (f0) obj;
            objD = a0.a(d0Var, f0Var, f0Var);
        }
        i iVar = (i) objD;
        if (iVar == null || (hVar = iVar.a) == null) {
            hVar = h.d;
        }
        d0Var.m(new i(hVar, cVar));
    }

    public final void f1(@Nullable WSignUpCounterFragment2 wSignUpCounterFragment2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1527601790")) {
            iSurgeon.surgeon$dispatch("1527601790", new Object[]{this, wSignUpCounterFragment2});
        } else {
            this.d = wSignUpCounterFragment2;
        }
    }

    public final LiveData g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1840341145") ? (e0) iSurgeon.surgeon$dispatch("-1840341145", new Object[]{this}) : this.q;
    }

    @NotNull
    public final LiveData<h> getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "328128727") ? (LiveData) iSurgeon.surgeon$dispatch("328128727", new Object[]{this}) : this.e;
    }

    public final LiveData h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2125038765") ? (e0) iSurgeon.surgeon$dispatch("2125038765", new Object[]{this}) : this.n;
    }

    public boolean handleEvent(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273133910")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("273133910", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        return true;
    }

    public final LiveData i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1801961405") ? (e0) iSurgeon.surgeon$dispatch("-1801961405", new Object[]{this}) : this.r;
    }

    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1264095392")) {
            iSurgeon.surgeon$dispatch("-1264095392", new Object[]{this, iVar});
        } else {
            e();
        }
    }

    @NotNull
    public final LiveData<List<IAncItemModel>> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "93222570") ? (LiveData) iSurgeon.surgeon$dispatch("93222570", new Object[]{this}) : this.f;
    }

    public final void setDispatchHandler(@NotNull eg0.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387714899")) {
            iSurgeon.surgeon$dispatch("387714899", new Object[]{this, eVar});
        } else {
            this.m.setDispatchHandler(eVar);
        }
    }
}
