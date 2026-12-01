package com.aliexpress.android.moduleaidetail.ui.sku.base;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import c60.e;
import c60.f;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewholder2.m;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.ui.sku.base.BaseSkuProvider;
import com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuPropertyRowView;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager;
import com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.d;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jt.b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.d0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.ranges.IntRange;
import kotlin.ranges.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p60.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class BaseSkuProvider extends st.a<b> implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a c = new a();

    @NotNull
    public final AIProductDetailViewModel a;

    @Nullable
    public final j50.a b;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/sku/base/BaseSkuProvider$BaseSkuHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Ljt/b;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BaseSkuHolder extends AIDetailBaseHolder<b> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final /* synthetic */ int j = 0;

        @NotNull
        public final BaseSkuProvider e;

        @Nullable
        public com.aliexpress.adc.ui.impl.page.c f;

        @Nullable
        public m g;

        @Nullable
        public p60.a h;

        @Nullable
        public ArrayList i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaseSkuHolder(@NotNull View view, @NotNull BaseSkuProvider baseSkuProvider, @Nullable j50.a aVar) {
            super(view, aVar);
            i.f(view, "itemView");
            this.e = baseSkuProvider;
            view.addOnAttachStateChangeListener(new com.aliexpress.android.moduleaidetail.ui.sku.base.a(this));
        }

        public static void X(BaseSkuHolder baseSkuHolder, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "378634574")) {
                iSurgeon.surgeon$dispatch("378634574", new Object[]{baseSkuHolder, list});
                return;
            }
            i.f(baseSkuHolder, "this$0");
            if (list.isEmpty()) {
                return;
            }
            Map<String, SkuPropertyRowView> mapC = baseSkuHolder.e.c();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SkuPropertyRowView skuPropertyRowView = mapC.get((String) it.next());
                if (skuPropertyRowView != null) {
                    skuPropertyRowView.shake();
                }
            }
        }

        public static void Y(BaseSkuHolder baseSkuHolder, List list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1685776972")) {
                iSurgeon.surgeon$dispatch("1685776972", new Object[]{baseSkuHolder, list});
                return;
            }
            i.f(baseSkuHolder, "this$0");
            i.e(list, "allProperties");
            BaseSkuProvider baseSkuProvider = baseSkuHolder.e;
            List<e> listH = baseSkuProvider.h(list);
            List<e> list2 = listH;
            ArrayList arrayList = new ArrayList(s.m(list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((e) it.next()).j());
            }
            if (BaseSkuProvider.c.a(baseSkuHolder.i, arrayList)) {
                View view = ((RecyclerView.ViewHolder) baseSkuHolder).itemView;
                i.e(view, "itemView");
                baseSkuProvider.i(view, listH);
            } else {
                View view2 = ((RecyclerView.ViewHolder) baseSkuHolder).itemView;
                i.e(view2, "itemView");
                baseSkuProvider.j(view2, listH);
            }
            baseSkuHolder.i = arrayList;
        }

        public static void Z(SkuStateManager skuStateManager, BaseSkuHolder baseSkuHolder, Boolean bool) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2018215923")) {
                iSurgeon.surgeon$dispatch("2018215923", new Object[]{skuStateManager, baseSkuHolder, bool});
                return;
            }
            i.f(baseSkuHolder, "this$0");
            List<e> list = (List) skuStateManager.C().d();
            if (list == null) {
                return;
            }
            BaseSkuProvider baseSkuProvider = baseSkuHolder.e;
            List<e> listH = baseSkuProvider.h(list);
            if (listH.isEmpty()) {
                return;
            }
            View view = ((RecyclerView.ViewHolder) baseSkuHolder).itemView;
            i.e(view, "itemView");
            baseSkuProvider.j(view, listH);
        }

        public static boolean a0(BaseSkuProvider$BaseSkuHolder$setClickIntercepted$1 baseSkuProvider$BaseSkuHolder$setClickIntercepted$1, View view, MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1660201986") ? ((Boolean) iSurgeon.surgeon$dispatch("-1660201986", new Object[]{baseSkuProvider$BaseSkuHolder$setClickIntercepted$1, view, motionEvent})).booleanValue() : ((Boolean) baseSkuProvider$BaseSkuHolder$setClickIntercepted$1.invoke(view, motionEvent)).booleanValue();
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void U(dt.a aVar) {
            b bVar = (b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "616821934")) {
                iSurgeon.surgeon$dispatch("616821934", new Object[]{this, bVar});
            } else {
                b0();
                this.i = null;
            }
        }

        /* JADX WARN: Type inference failed for: r9v6, types: [androidx.lifecycle.f0, p60.a] */
        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            IGalaxyComponent data;
            b bVar = (b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-306932317")) {
                iSurgeon.surgeon$dispatch("-306932317", new Object[]{this, bVar});
                return;
            }
            BaseSkuProvider baseSkuProvider = this.e;
            final SkuStateManager skuStateManagerV = baseSkuProvider.v();
            JSONObject fields = (bVar == null || (data = bVar.getData()) == null) ? null : data.getFields();
            baseSkuProvider.e(fields);
            if (i.a(fields != null ? fields.getString("localFake") : null, "true") && z.a.i1()) {
                c0(true);
                View view = ((RecyclerView.ViewHolder) this).itemView;
                i.e(view, "itemView");
                baseSkuProvider.n(view, fields != null ? fields.getString("localFakeSkuData") : null);
                return;
            }
            c0(false);
            com.aliexpress.adc.ui.impl.page.c cVar = new com.aliexpress.adc.ui.impl.page.c(this, 3);
            this.f = cVar;
            skuStateManagerV.C().g(cVar);
            m mVar = new m(this, 3);
            this.g = mVar;
            skuStateManagerV.y().g(mVar);
            ?? r9 = new f0() { // from class: p60.a
                public final void onChanged(Object obj) {
                    BaseSkuProvider.BaseSkuHolder.Z(skuStateManagerV, this, (Boolean) obj);
                }
            };
            this.h = r9;
            baseSkuProvider.u().g((f0) r9);
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void W(dt.a aVar) {
            b bVar = (b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "138025359")) {
                iSurgeon.surgeon$dispatch("138025359", new Object[]{this, bVar});
            } else {
                this.e.a();
            }
        }

        public final void b0() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1757594470")) {
                iSurgeon.surgeon$dispatch("1757594470", new Object[]{this});
                return;
            }
            com.aliexpress.adc.ui.impl.page.c cVar = this.f;
            BaseSkuProvider baseSkuProvider = this.e;
            if (cVar != null) {
                baseSkuProvider.v().C().k(cVar);
            }
            this.f = null;
            m mVar = this.g;
            if (mVar != null) {
                baseSkuProvider.v().y().k(mVar);
            }
            this.g = null;
            p60.a aVar = this.h;
            if (aVar != null) {
                baseSkuProvider.u().k(aVar);
            }
            this.h = null;
        }

        @SuppressLint({"ClickableViewAccessibility"})
        public final void c0(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1363763035")) {
                iSurgeon.surgeon$dispatch("-1363763035", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            View view = ((RecyclerView.ViewHolder) this).itemView;
            final BaseSkuProvider$BaseSkuHolder$setClickIntercepted$1 baseSkuProvider$BaseSkuHolder$setClickIntercepted$1 = z ? BaseSkuProvider$BaseSkuHolder$setClickIntercepted$1.INSTANCE : null;
            view.setOnTouchListener(baseSkuProvider$BaseSkuHolder$setClickIntercepted$1 != null ? new View.OnTouchListener() { // from class: p60.b
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return BaseSkuProvider.BaseSkuHolder.a0(baseSkuProvider$BaseSkuHolder$setClickIntercepted$1, view2, motionEvent);
                }
            } : null);
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a(@Nullable ArrayList arrayList, @NotNull ArrayList arrayList2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1571453097")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1571453097", new Object[]{this, arrayList, arrayList2})).booleanValue();
            }
            return arrayList == null || !arrayList.equals(arrayList2);
        }

        @NotNull
        public final List<e> b(@NotNull String str) {
            ArrayList arrayList;
            boolean z;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1981134784")) {
                return (List) iSurgeon.surgeon$dispatch("1981134784", new Object[]{this, str});
            }
            i.f(str, "localFakeSkuData");
            JSONArray array = JSON.parseArray(str);
            if (array == null) {
                return EmptyList.INSTANCE;
            }
            IntRange intRangeE = h.e(0, array.size());
            ArrayList arrayList2 = new ArrayList();
            d0 it = intRangeE.iterator();
            while (it.hasNext()) {
                int iC = it.c();
                JSONObject jSONObject = array.getJSONObject(iC);
                e eVar = null;
                if (jSONObject != null) {
                    JSONArray array2 = JSON.parseArray(jSONObject.getString("propValues"));
                    if (array2 != null) {
                        IntRange intRangeE2 = h.e(0, array2.size());
                        arrayList = new ArrayList();
                        d0 it2 = intRangeE2.iterator();
                        while (it2.hasNext()) {
                            int iC2 = it2.c();
                            JSONObject jSONObject2 = array2.getJSONObject(iC2);
                            f fVar = jSONObject2 == null ? null : new f(String.valueOf(iC2), String.valueOf(iC), InitSecurityBridge.BLANK_STRING, jSONObject2.getString("imgPath"), null, null, false, null, null, null, null, 32752);
                            if (fVar != null) {
                                arrayList.add(fVar);
                            }
                        }
                    } else {
                        arrayList = EmptyList.INSTANCE;
                    }
                    String strValueOf = String.valueOf(iC);
                    ArrayList arrayList3 = arrayList;
                    if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                        Iterator it3 = arrayList3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z = false;
                                break;
                            }
                            if (((f) it3.next()).l()) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    eVar = new e(16362, strValueOf, z, arrayList);
                }
                if (eVar != null) {
                    arrayList2.add(eVar);
                }
            }
            return arrayList2;
        }
    }

    public BaseSkuProvider(@NotNull AIProductDetailViewModel aIProductDetailViewModel, @Nullable j50.a aVar) {
        i.f(aIProductDetailViewModel, "detailViewModel");
        this.a = aIProductDetailViewModel;
        this.b = aVar;
    }

    public static void s(Ref.LongRef longRef, kv1.a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127028371")) {
            iSurgeon.surgeon$dispatch("1127028371", new Object[]{longRef, aVar, view});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - longRef.element > 300) {
            longRef.element = jCurrentTimeMillis;
            aVar.invoke();
        }
    }

    public final void A(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1124769951")) {
            iSurgeon.surgeon$dispatch("1124769951", new Object[]{this, str, str2});
            return;
        }
        try {
            ke.i.E("Page_Detail", "BDG_SKU_Click", "a1z65.detail.sku.0", i0.i(new Pair[]{new Pair("propertyId", str), new Pair("valueId", str2)}));
            ke.i.E("Page_Detail", "topskubtn_sku_Click", "a1z65.detail.topsku.skubtn", (Map) null);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // p60.c
    public void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-517532946")) {
            iSurgeon.surgeon$dispatch("-517532946", new Object[]{this});
            return;
        }
        try {
            ke.i.e("Page_Detail", "Page_Detail_BDG_SKU_Exposure", "a1z65.detail.sku.0", (Map) null);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @Override // p60.c
    @NotNull
    public Map<String, SkuPropertyRowView> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2094551962") ? (Map) iSurgeon.surgeon$dispatch("2094551962", new Object[]{this}) : c.a.a(this);
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<b> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1811001261")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1811001261", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        return new BaseSkuHolder(x(viewGroup), this, this.b);
    }

    @Override // p60.c
    public void e(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1806005571")) {
            iSurgeon.surgeon$dispatch("1806005571", new Object[]{this, jSONObject});
        } else {
            c.a.b(this, jSONObject);
        }
    }

    @Override // p60.c
    public void j(@NotNull View view, @NotNull List<e> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290551532")) {
            iSurgeon.surgeon$dispatch("290551532", new Object[]{this, view, list});
            return;
        }
        i.f(view, "contentView");
        i.f(list, "properties");
        i(view, list);
    }

    @Override // p60.c
    public void n(@NotNull View view, @Nullable String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978889027")) {
            iSurgeon.surgeon$dispatch("-978889027", new Object[]{this, view, str});
            return;
        }
        i.f(view, "contentView");
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            obj = Result.constructor-impl(c.b(str));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        List<e> list = (List) obj;
        List<e> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        i(view, list);
    }

    @NotNull
    public final AIProductDetailViewModel t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "144580380") ? (AIProductDetailViewModel) iSurgeon.surgeon$dispatch("144580380", new Object[]{this}) : this.a;
    }

    @NotNull
    public final LiveData<Boolean> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "634904177") ? (LiveData) iSurgeon.surgeon$dispatch("634904177", new Object[]{this}) : this.a.z2();
    }

    @NotNull
    public final SkuStateManager v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-819318431") ? (SkuStateManager) iSurgeon.surgeon$dispatch("-819318431", new Object[]{this}) : this.a.X2();
    }

    public final void w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10062634")) {
            iSurgeon.surgeon$dispatch("10062634", new Object[]{this});
            return;
        }
        z zVar = z.a;
        AIProductDetailViewModel aIProductDetailViewModel = this.a;
        aIProductDetailViewModel.j3(0, zVar.b0((JSONObject) aIProductDetailViewModel.r2().d()) ? "from_group_buy" : "from_detail");
    }

    @NotNull
    public abstract View x(@NotNull ViewGroup viewGroup);

    public void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149339633")) {
            iSurgeon.surgeon$dispatch("-149339633", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1509612797")) {
            iSurgeon2.surgeon$dispatch("1509612797", new Object[]{this});
        } else {
            try {
                ke.i.E("Page_Detail", "BDG_SKU_Click", "a1z65.detail.sku.0", (Map) null);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        w();
    }

    public final void z(@NotNull View view, @NotNull kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "210003934")) {
            iSurgeon.surgeon$dispatch("210003934", new Object[]{this, view, aVar});
        } else {
            view.setOnClickListener(new d(new Ref.LongRef(), aVar));
        }
    }
}
