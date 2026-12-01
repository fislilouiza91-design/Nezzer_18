package com.aliexpress.android.placeorder.viewmodel;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.placeorder.ui.floors.shoptitle.ShopTitleViewModelWithAHE;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import o80.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final jt.c a;

    @Nullable
    public final com.aliexpress.component.ahe.ext.a b;

    @NotNull
    public final kv1.a<g> c;

    @NotNull
    public Object d = EmptyList.INSTANCE;

    public j(com.aliexpress.android.galaxy.datamodel.imp.a aVar, com.aliexpress.component.ahe.ext.a aVar2, PlaceOrderViewModel$renderDelegate$1 placeOrderViewModel$renderDelegate$1) {
        this.a = new jt.c(aVar, new h());
        this.b = aVar2;
        this.c = placeOrderViewModel$renderDelegate$1;
    }

    @NotNull
    public final k a(@NotNull jt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1706192532")) {
            return (k) iSurgeon.surgeon$dispatch("1706192532", new Object[]{this, aVar});
        }
        kotlin.jvm.internal.i.f(aVar, "galaxyData");
        return c(aVar, null);
    }

    @NotNull
    public final List<i> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385120060")) {
            return (List) iSurgeon.surgeon$dispatch("-385120060", new Object[]{this});
        }
        Iterable iterable = (Iterable) this.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj instanceof i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final k c(jt.a aVar, List<? extends AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1108583531")) {
            return (k) iSurgeon.surgeon$dispatch("-1108583531", new Object[]{this, aVar, list});
        }
        EmptyList emptyListE = aVar.e();
        if (emptyListE == null) {
            emptyListE = EmptyList.INSTANCE;
        }
        EmptyList emptyListC = aVar.c();
        if (emptyListC == null) {
            emptyListC = EmptyList.INSTANCE;
        }
        EmptyList emptyListD = aVar.d();
        if (emptyListD == null) {
            emptyListD = EmptyList.INSTANCE;
        }
        this.d = y.V(y.V((Collection) emptyListE, (Iterable) emptyListC), (Iterable) emptyListD);
        return new k(i(emptyListE), i(emptyListC), i(emptyListD), list);
    }

    public final void d(List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596403038")) {
            iSurgeon.surgeon$dispatch("596403038", new Object[]{this, list});
            return;
        }
        g gVar = (g) this.c.invoke();
        if (gVar == null || list == null) {
            return;
        }
        for (IAncItemModel iAncItemModel : list) {
            i iVar = iAncItemModel instanceof i ? (i) iAncItemModel : null;
            if (iVar != null) {
                iVar.X0(gVar);
                gVar.b().f(iVar);
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2046050104")) {
            iSurgeon.surgeon$dispatch("-2046050104", new Object[]{this});
            return;
        }
        com.aliexpress.component.ahe.ext.a aVar = this.b;
        if (aVar != null) {
            aVar.f();
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2008549371")) {
            iSurgeon.surgeon$dispatch("-2008549371", new Object[]{this});
            return;
        }
        k80.b bVar = new k80.b();
        jt.c cVar = this.a;
        cVar.f(bVar);
        cVar.f(new m());
        cVar.f(new com.aliexpress.android.placeorder.ui.floors.payment.d());
        cVar.f(new h80.a());
        cVar.f(new i80.a());
        cVar.f(new n80.a());
        cVar.f(new u80.a());
        cVar.f(new com.aliexpress.android.placeorder.ui.floors.productitem.b());
        cVar.f(new com.aliexpress.android.placeorder.ui.floors.productitem.e.a());
        cVar.f(new com.aliexpress.android.placeorder.ui.floors.shipping.a());
        cVar.f(new ShopTitleViewModelWithAHE.a());
        cVar.f(new com.aliexpress.android.placeorder.ui.floors.shipping.c.a());
        cVar.f(new r80.a.C0192a());
        cVar.f(new j80.a.C0147a());
        cVar.f(new l80.b());
        cVar.f(new m80.d());
        cVar.f(new t80.b());
        cVar.f(new p80.b());
        cVar.f(new q80.b());
        cVar.f(new a());
        cVar.f(new com.aliexpress.android.placeorder.ui.floors.semiaddress.b());
        cVar.f(new s80.b());
        cVar.f(new com.aliexpress.android.placeorder.ui.floors.semitotal.g());
        cVar.f(new com.aliexpress.android.placeorder.ui.floors.semipaynow.e());
    }

    @NotNull
    public final k g(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "992785091")) {
            return (k) iSurgeon.surgeon$dispatch("992785091", new Object[]{this, jSONObject});
        }
        kotlin.jvm.internal.i.f(jSONObject, "response");
        jt.a aVarE = this.a.e(jSONObject);
        d(aVarE.e());
        d(aVarE.c());
        d(aVarE.d());
        return c(aVarE, aVarE.a());
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648230492")) {
            iSurgeon.surgeon$dispatch("648230492", new Object[]{this});
        } else {
            this.a.g();
        }
    }

    public final List<IAncItemModel> i(List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-407409020")) {
            return (List) iSurgeon.surgeon$dispatch("-407409020", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iE = gt.a.e(((IAncItemModel) obj).getData());
            if (iE != 0 && iE != 3) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
