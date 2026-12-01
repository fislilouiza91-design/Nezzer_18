package com.aliexpress.android.placeorder.ui.floors.productitem;

import android.content.Context;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.productitem.GroupDetail;
import com.aliexpress.android.placeorder.types.productitem.Price;
import com.aliexpress.android.placeorder.types.productitem.Product;
import com.aliexpress.android.placeorder.types.productitem.ProductPriceContainer;
import com.aliexpress.android.placeorder.types.productitem.Quantity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ProductItemListViewModelWithAHE extends com.aliexpress.android.placeorder.viewmodel.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<Boolean> d;

    @NotNull
    public final e0 e;

    @Nullable
    public com.aliexpress.android.placeorder.usecase.floors.h f;

    @NotNull
    public final LinkedHashSet g;

    public ProductItemListViewModelWithAHE(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent);
        e0<Boolean> e0Var = new e0<>();
        this.d = e0Var;
        this.e = e0Var;
        this.g = new LinkedHashSet();
    }

    public static void a1(ProductItemListViewModelWithAHE productItemListViewModelWithAHE, FragmentActivity fragmentActivity, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877197743")) {
            iSurgeon.surgeon$dispatch("1877197743", new Object[]{productItemListViewModelWithAHE, fragmentActivity, bool});
            return;
        }
        kotlin.jvm.internal.i.f(productItemListViewModelWithAHE, "this$0");
        if (kotlin.jvm.internal.i.a(bool, Boolean.TRUE)) {
            com.aliexpress.android.placeorder.usecase.floors.h hVar = productItemListViewModelWithAHE.f;
            String strA = hVar != null ? hVar.a() : null;
            if (strA != null && !w.E(strA)) {
                Toast.makeText((Context) fragmentActivity, (CharSequence) strA, 1).show();
            }
            productItemListViewModelWithAHE.d1(fragmentActivity);
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        Product product;
        Quantity quantity;
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-151785330")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-151785330", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (!(aVar instanceof e80.a.j)) {
            return super.G0(aVar);
        }
        e80.a.j jVar = (e80.a.j) aVar;
        if (!kotlin.jvm.internal.i.a(jVar.c(), "quantity_change")) {
            return super.G0(aVar);
        }
        Object objA = jVar.a();
        Map map = objA instanceof Map ? (Map) objA : null;
        if (map != null) {
            Object obj = map.get("componentKey");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || str.equals(getData().getKey())) {
                int iB = jVar.b();
                Object obj2 = map.get("count");
                Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "253743010")) {
                        iSurgeon2.surgeon$dispatch("253743010", new Object[]{this, Integer.valueOf(iB), num});
                    } else {
                        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
                        ke.f fVarE = gVarT0 != null ? gVarT0.e() : null;
                        if (fVarE == null) {
                            fVarE = null;
                        }
                        if (fVarE != null && (product = (Product) y.J(iB, f1())) != null && (quantity = product.quantity) != null && iIntValue != (i = quantity.current)) {
                            String str2 = iIntValue < i ? "QuantityMinus" : "QuantityPlus";
                            ke.i.E(fVarE.getPage(), str2, ke.i.j(fVarE, "placeorder", str2, (String) null), (Map) null);
                        }
                    }
                    h1(iB, iIntValue);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        String key;
        com.aliexpress.android.placeorder.viewmodel.g gVarT0;
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1920473403")) {
            iSurgeon.surgeon$dispatch("1920473403", new Object[]{this, gVar});
            return;
        }
        super.W0(gVar);
        this.f = new com.aliexpress.android.placeorder.usecase.floors.h(gVar);
        List<Product> listF1 = f1();
        ArrayList arrayList = new ArrayList(s.m(listF1));
        Iterator<T> it = listF1.iterator();
        while (it.hasNext()) {
            arrayList.add(new a((Product) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int iB1 = b1((a) it2.next());
        while (it2.hasNext()) {
            int iB2 = b1((a) it2.next());
            if (iB1 < iB2) {
                iB1 = iB2;
            }
        }
        gVar.a().t().put("priceLines", Integer.valueOf(iB1 <= 10 ? 1 : 2));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1540152624")) {
            iSurgeon2.surgeon$dispatch("1540152624", new Object[]{this});
        } else {
            String strC1 = c1();
            if (strC1 != null && (key = getData().getKey()) != null && (gVarT0 = T0()) != null && (gVarB = gVarT0.b()) != null) {
                gVarB.a(new e80.a.k(strC1, key));
            }
        }
        if (V0()) {
            return;
        }
        FragmentActivity activity = gVar.getActivity();
        String str = null;
        final FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? activity : null;
        if (fragmentActivity == null) {
            return;
        }
        com.aliexpress.android.placeorder.usecase.floors.h hVar = this.f;
        if (hVar != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-324911511")) {
                str = (String) iSurgeon3.surgeon$dispatch("-324911511", new Object[]{this});
            } else {
                GroupDetail groupDetailE1 = e1();
                if (groupDetailE1 != null) {
                    str = groupDetailE1.groupTag;
                }
            }
            if (hVar.b(str)) {
                d1(fragmentActivity);
            }
        }
        this.e.f(fragmentActivity, new f0() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.c
            public final void onChanged(Object obj) {
                ProductItemListViewModelWithAHE.a1(this.a, fragmentActivity, (Boolean) obj);
            }
        });
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1204142195") ? (d80.c) iSurgeon.surgeon$dispatch("-1204142195", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Z0(boolean z) {
        PageConfig pageConfigC;
        PageConfig.LimitInfo limitInfo;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212582519")) {
            return (d80.c) iSurgeon.surgeon$dispatch("-1212582519", new Object[]{this, Boolean.valueOf(z)});
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        if (gVarT0 == null || (pageConfigC = gVarT0.c()) == null || (limitInfo = pageConfigC.getLimitInfo()) == null) {
            return d80.c.b.a;
        }
        Integer placeLimit = limitInfo.getPlaceLimit();
        if (placeLimit == null || placeLimit.intValue() != 1) {
            return d80.c.b.a;
        }
        String groupTag = limitInfo.getGroupTag();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-324911511")) {
            str = (String) iSurgeon2.surgeon$dispatch("-324911511", new Object[]{this});
        } else {
            GroupDetail groupDetailE1 = e1();
            str = groupDetailE1 != null ? groupDetailE1.groupTag : null;
        }
        if (!kotlin.jvm.internal.i.a(groupTag, str)) {
            return d80.c.b.a;
        }
        if (z) {
            e0<Boolean> e0Var = this.d;
            Boolean bool = (Boolean) e0Var.d();
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            e0Var.m(Boolean.valueOf(!bool.booleanValue()));
        }
        return new d80.c.a("ITEM_COUNT_LIMIT_CLIENT");
    }

    public final int b1(a aVar) {
        List<String> list;
        Price price;
        String str;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "884620806")) {
            return ((Integer) iSurgeon.surgeon$dispatch("884620806", new Object[]{this, aVar})).intValue();
        }
        ProductPriceContainer productPriceContainerG = aVar.g();
        if (productPriceContainerG == null || (list = productPriceContainerG.displayPriceKeys) == null) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        for (String str3 : list) {
            Map<String, Price> map = productPriceContainerG.children;
            Integer numValueOf = null;
            if (map != null && (price = map.get(str3)) != null && (str = price.formattedAmount) != null && (str2 = price.formattedOriginalAmount) != null) {
                numValueOf = Integer.valueOf(str2.length() + str.length());
            }
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        Integer num = (Integer) y.R(arrayList);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Nullable
    public final String c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-817376588")) {
            return (String) iSurgeon.surgeon$dispatch("-817376588", new Object[]{this});
        }
        JSONObject fields = getData().getFields();
        if (fields != null) {
            return fields.getString("intentionOrderList");
        }
        return null;
    }

    public final void d1(@NotNull Context context) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "199616491")) {
            iSurgeon.surgeon$dispatch("199616491", new Object[]{this, context});
            return;
        }
        GroupDetail groupDetailE1 = e1();
        Bundle bundle = new Bundle();
        bundle.putString("productList", c1());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1340967420")) {
            str = (String) iSurgeon2.surgeon$dispatch("-1340967420", new Object[]{this});
        } else {
            GroupDetail groupDetailE2 = e1();
            str = groupDetailE2 != null ? groupDetailE2.detailsTitle : null;
            if (str == null) {
                str = "Details";
            }
        }
        bundle.putString("title", str);
        bundle.putString("componentKey", getData().getKey());
        bundle.putString("deleteDialogTitle", groupDetailE1 != null ? groupDetailE1.deleteDialogTitle : null);
        bundle.putString("deleteDialogContent", groupDetailE1 != null ? groupDetailE1.deleteDialogContent : null);
        bundle.putString("deleteConfirmText", groupDetailE1 != null ? groupDetailE1.deleteConfirmText : null);
        bundle.putString("deleteCancelText", groupDetailE1 != null ? groupDetailE1.deleteCancelText : null);
        Nav.d(context).C(bundle).z("https://m.aliexpress.com/app/placeorder/popup/product/groupDetail.html");
    }

    @Nullable
    public final GroupDetail e1() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867766178")) {
            return (GroupDetail) iSurgeon.surgeon$dispatch("1867766178", new Object[]{this});
        }
        JSONObject fields = getData().getFields();
        JSONObject jSONObject = fields != null ? fields.getJSONObject("viewGroupDetail") : null;
        if (jSONObject == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl((GroupDetail) JSON.toJavaObject(jSONObject, GroupDetail.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (GroupDetail) (Result.isFailure-impl(obj) ? null : obj);
    }

    @NotNull
    public final List<Product> f1() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248647423")) {
            return (List) iSurgeon.surgeon$dispatch("1248647423", new Object[]{this});
        }
        String strC1 = c1();
        if (strC1 == null) {
            return EmptyList.INSTANCE;
        }
        try {
            obj = Result.constructor-impl(JSON.parseArray(strC1, Product.class));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        List<Product> list = (List) obj;
        return list == null ? EmptyList.INSTANCE : list;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    public final void g1() {
        Map mapA;
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2041607889")) {
            iSurgeon.surgeon$dispatch("-2041607889", new Object[]{this});
            return;
        }
        String key = getData().getKey();
        if (key != null && this.g.add(key)) {
            com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
            ke.f fVarE = gVarT0 != null ? gVarT0.e() : null;
            if (fVarE == null) {
                fVarE = null;
            }
            if (fVarE == null) {
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1948924876")) {
                mapA = (Map) iSurgeon2.surgeon$dispatch("-1948924876", new Object[]{this});
            } else {
                List<Product> listF1 = f1();
                if (listF1.isEmpty()) {
                    mapA = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Product product : listF1) {
                        String str = product.itemId;
                        if (str == null) {
                            strA = null;
                        } else {
                            String str2 = product.skuId;
                            if (str2 == null) {
                                str2 = InitSecurityBridge.BLANK_STRING;
                            }
                            strA = ah1.e.a(':', str, str2);
                        }
                        if (strA != null) {
                            arrayList.add(strA);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        mapA = null;
                    } else {
                        mapA = com.alibaba.global.payment.cards.d.a("items", y.N(arrayList, ",", (String) null, (String) null, (l) null, 62));
                    }
                }
            }
            try {
                ke.i.e(fVarE.getPage(), "groups_order", ke.i.j(fVarE, "placeorder", "groups_order", (String) null), mapA);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final void h1(int i, int i2) {
        String strC1;
        final JSONArray array;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052866525")) {
            iSurgeon.surgeon$dispatch("-2052866525", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        d80.h hVarU0 = U0();
        if (hVarU0 == null || !hVarU0.z() || (strC1 = c1()) == null || (array = JSON.parseArray(strC1)) == null || i < 0 || i >= array.size()) {
            return;
        }
        JSONObject jSONObject2 = array.getJSONObject(i);
        if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("quantity")) != null) {
            jSONObject.put("current", Integer.valueOf(i2));
        }
        P0("EditProductCount", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.placeorder.ui.floors.productitem.ProductItemListViewModelWithAHE$triggerAsyncQuantityChange$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m882invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m882invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "904013054")) {
                    iSurgeon2.surgeon$dispatch("904013054", new Object[]{this});
                } else {
                    this.this$0.getData().writeFields("intentionOrderList", array);
                }
            }
        });
    }
}
