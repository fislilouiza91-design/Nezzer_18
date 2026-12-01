package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.repo.AISkuLinkParamsStub;
import com.aliexpress.android.moduleaisku.ui.component.AISkuPropertyValueItem;
import com.aliexpress.android.moduleaisku.usecase.AISkuSelectHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o2 extends q0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent d;
    public final JSONObject e;

    @Nullable
    public final List<GalaxyProductDetail.GalaxySkuProperty> f;
    public final boolean g;
    public final int h;

    @Nullable
    public final List<GalaxySKUPropertyValue> i;
    public final boolean j;

    @Nullable
    public final String k;

    @Nullable
    public final JSONObject l;

    @Nullable
    public final List<AISkuPropertyValueItem> m;

    @NotNull
    public final Map<String, String> n;

    @NotNull
    public List<String> o;

    @Nullable
    public final Set<String> p;

    @NotNull
    public final androidx.lifecycle.e0<List<GalaxySKUProperty>> q;

    public static final class a<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1005858527")) {
                iSurgeon.surgeon$dispatch("-1005858527", new Object[]{this, t});
            }
        }
    }

    public static final class b<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final b a = new b();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-882921604")) {
                iSurgeon.surgeon$dispatch("-882921604", new Object[]{this, t});
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:118:0x01e4  */
    public o2(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AISkuPanelViewModel aISkuPanelViewModel) {
        String string;
        Object obj;
        Object objD;
        kotlin.l lVar;
        List<GalaxySKUPropertyValue> propValues;
        Object obj2;
        Object obj3;
        AISkuPropertyValueItem aISkuPropertyValueItem;
        String skuPath;
        Object next;
        Map<String, String> linkedHashMap;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        super(iGalaxyComponent, aISkuPanelViewModel);
        kotlin.jvm.internal.i.f(aISkuPanelViewModel, "skuViewModel");
        this.d = iGalaxyComponent;
        JSONObject fields = iGalaxyComponent.getFields();
        if (fields != null) {
            fields.getString("selectedSkuId");
        }
        JSONObject fields2 = iGalaxyComponent.getFields();
        this.e = fields2;
        if (fields2 != null) {
            try {
                string = fields2.getString("skuProperties");
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            string = null;
        }
        obj = Result.constructor-impl(JSON.parseArray(string, GalaxyProductDetail.GalaxySkuProperty.class));
        List<GalaxyProductDetail.GalaxySkuProperty> list = (List) (Result.isFailure-impl(obj) ? null : obj);
        this.f = list;
        JSONObject jSONObject5 = this.e;
        Boolean bool = jSONObject5 != null ? jSONObject5.getBoolean("showLongImage") : null;
        this.g = bool == null ? false : bool.booleanValue();
        JSONObject jSONObject6 = this.e;
        Integer integer = (jSONObject6 == null || (jSONObject4 = jSONObject6.getJSONObject("extraInfo")) == null) ? null : jSONObject4.getInteger("skuCountThreshold4ShowSmallImage");
        this.h = integer == null ? 20 : integer.intValue();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "567444137")) {
            propValues = (List) iSurgeon.surgeon$dispatch("567444137", new Object[]{this});
        } else {
            if (list != null) {
                try {
                    com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
                    androidx.lifecycle.e0<JSONObject> e0VarO2 = N0().o2();
                    if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                        objD = e0VarO2.d();
                    } else {
                        LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                        Object obj4 = linkedHashMap2.get(JSONObject.class);
                        if (obj4 == null) {
                            obj4 = p2.a;
                            linkedHashMap2.put(JSONObject.class, obj4);
                        }
                        androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj4;
                        e0VarO2.g(f0Var);
                        objD = e0VarO2.d();
                        e0VarO2.k(f0Var);
                    }
                    Iterator it = com.aliexpress.android.moduleaisku.util.x.a.b(list, tVar.b((JSONObject) objD), (JSONObject) N0().o2().d()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            GalaxySKUProperty galaxySKUProperty = (GalaxySKUProperty) it.next();
                            Iterator<GalaxySKUPropertyValue> it2 = galaxySKUProperty.getPropValues().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (it2.next().useImageType()) {
                                        propValues = galaxySKUProperty.getPropValues();
                                    }
                                }
                            }
                        } else {
                            lVar = kotlin.l.a;
                        }
                    }
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
            propValues = null;
        }
        this.i = propValues;
        this.j = (propValues != null ? propValues.size() : 0) <= this.h;
        JSONObject jSONObject7 = this.e;
        if (jSONObject7 != null && (jSONObject3 = jSONObject7.getJSONObject("materialMap")) != null) {
            jSONObject3.getString("cautionIcon");
        }
        JSONObject jSONObject8 = this.e;
        if (jSONObject8 != null && (jSONObject2 = jSONObject8.getJSONObject("materialMap")) != null) {
            jSONObject2.getString("cautionText");
        }
        JSONObject jSONObject9 = this.e;
        this.k = (jSONObject9 == null || (jSONObject = jSONObject9.getJSONObject("materialMap")) == null) ? null : jSONObject.getString("unfoldIcon");
        try {
            JSONObject jSONObject10 = this.e;
            obj2 = Result.constructor-impl(jSONObject10 != null ? jSONObject10.getJSONObject("extraInfo") : null);
        } catch (Throwable th3) {
            obj2 = Result.constructor-impl(kotlin.g.a(th3));
        }
        this.l = (JSONObject) (Result.isFailure-impl(obj2) ? null : obj2);
        try {
            JSONObject fields3 = this.d.getFields();
            obj3 = Result.constructor-impl(JSON.parseArray(fields3 != null ? fields3.getString("linkProductRelationInfo") : null, AISkuPropertyValueItem.class));
        } catch (Throwable th4) {
            obj3 = Result.constructor-impl(kotlin.g.a(th4));
        }
        List<AISkuPropertyValueItem> list2 = (List) (Result.isFailure-impl(obj3) ? null : obj3);
        this.m = list2;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1949037995")) {
            skuPath = (String) iSurgeon2.surgeon$dispatch("1949037995", new Object[]{this});
        } else if (this.f != null) {
            JSONObject jSONObject11 = this.e;
            String string2 = jSONObject11 != null ? jSONObject11.getString("selectedSkuId") : null;
            if (list2 != null) {
                Iterator<T> it3 = list2.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!String.valueOf(((AISkuPropertyValueItem) next).getSkuId()).equals(string2));
                aISkuPropertyValueItem = (AISkuPropertyValueItem) next;
            } else {
                aISkuPropertyValueItem = null;
            }
            if (aISkuPropertyValueItem != null) {
                skuPath = aISkuPropertyValueItem.getSkuPath();
            } else {
                skuPath = null;
            }
        } else {
            skuPath = null;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "453315958")) {
            linkedHashMap = (Map) iSurgeon3.surgeon$dispatch("453315958", new Object[]{this});
        } else if (skuPath == null || skuPath.length() <= 0) {
            linkedHashMap = new LinkedHashMap<>();
            List<GalaxyProductDetail.GalaxySkuProperty> list3 = this.f;
            if (list3 != null) {
                Iterator<T> it4 = list3.iterator();
                while (it4.hasNext()) {
                    linkedHashMap.put(String.valueOf(((GalaxyProductDetail.GalaxySkuProperty) it4.next()).skuPropertyId), null);
                }
            }
        } else {
            List<String> listM = kotlin.text.w.M(skuPath, new String[]{";"}, 0, 6);
            int iA = kotlin.collections.h0.a(kotlin.collections.s.m(listM));
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA < 16 ? 16 : iA);
            for (String str : listM) {
                Pair pair = new Pair(kotlin.text.w.M(str, new String[]{":"}, 0, 6).get(0), kotlin.text.w.M(str, new String[]{":"}, 0, 6).get(1));
                linkedHashMap3.put(pair.getFirst(), pair.getSecond());
            }
            linkedHashMap = kotlin.collections.i0.s(linkedHashMap3);
        }
        this.n = linkedHashMap;
        this.o = P0();
        List<AISkuPropertyValueItem> list4 = this.m;
        this.p = list4 != null ? AISkuSelectHelper.a.b(list4, this.f) : null;
        this.q = new androidx.lifecycle.e0<>(S0());
    }

    public final void O0(@NotNull GalaxySKUPropertyValue galaxySKUPropertyValue) {
        List list;
        List<AISkuPropertyValueItem> list2;
        LinkedHashMap linkedHashMapS;
        AISkuLinkParamsStub linkParams;
        String productId;
        Map<String, String> map = this.n;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564312398")) {
            iSurgeon.surgeon$dispatch("-564312398", new Object[]{this, galaxySKUPropertyValue});
            return;
        }
        try {
            String parentId = galaxySKUPropertyValue.getParentId();
            String propertyValueId = galaxySKUPropertyValue.getPropertyValueId();
            if (kotlin.jvm.internal.i.a(map.get(parentId), propertyValueId)) {
                return;
            }
            map.put(parentId, propertyValueId);
            this.o = P0();
            androidx.lifecycle.e0<List<GalaxySKUProperty>> e0Var = this.q;
            e0Var.m(S0());
            if (e0Var.d() != null && (list = (List) e0Var.d()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (linkedHashMap.size() == list.size() && (list2 = this.m) != null) {
                    for (AISkuPropertyValueItem aISkuPropertyValueItem : list2) {
                        String skuPath = aISkuPropertyValueItem.getSkuPath();
                        if (skuPath != null) {
                            List<String> listM = kotlin.text.w.M(skuPath, new String[]{";"}, 0, 6);
                            int iA = kotlin.collections.h0.a(kotlin.collections.s.m(listM));
                            if (iA < 16) {
                                iA = 16;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
                            for (String str : listM) {
                                Pair pair = new Pair(kotlin.text.w.M(str, new String[]{":"}, 0, 6).get(0), kotlin.text.w.M(str, new String[]{":"}, 0, 6).get(1));
                                linkedHashMap2.put(pair.getFirst(), pair.getSecond());
                            }
                            linkedHashMapS = kotlin.collections.i0.s(linkedHashMap2);
                        } else {
                            linkedHashMapS = null;
                        }
                        if (linkedHashMapS != null && linkedHashMapS.equals(map) && (linkParams = aISkuPropertyValueItem.getLinkParams()) != null && (productId = linkParams.getProductId()) != null) {
                            N0().F3(productId, aISkuPropertyValueItem.getLinkParams());
                        }
                    }
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final List<String> P0() {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784086761")) {
            return (List) iSurgeon.surgeon$dispatch("1784086761", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        try {
            List<GalaxyProductDetail.GalaxySkuProperty> list = this.f;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(this.n.get(String.valueOf(((GalaxyProductDetail.GalaxySkuProperty) it.next()).skuPropertyId)));
                }
                lVar = kotlin.l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return arrayList;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List<GalaxySKUProperty> S0() {
        List listB;
        char c;
        Object objD;
        int iIntValue;
        Object objD2;
        o2 o2Var = this;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327401151")) {
            return (List) iSurgeon.surgeon$dispatch("1327401151", new Object[]{o2Var});
        }
        com.aliexpress.android.moduleaisku.util.t tVar = com.aliexpress.android.moduleaisku.util.t.a;
        List list = o2Var.f;
        if (list != null) {
            androidx.lifecycle.e0<JSONObject> e0VarO2 = o2Var.N0().o2();
            if (!(e0VarO2 instanceof androidx.lifecycle.d0) || e0VarO2.e()) {
                objD2 = e0VarO2.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(JSONObject.class);
                if (obj == null) {
                    obj = a.a;
                    linkedHashMap.put(JSONObject.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD2 = android.taobao.windvane.extra.uc.v.a(e0VarO2, f0Var, f0Var);
            }
            listB = com.aliexpress.android.moduleaisku.util.x.a.b(list, tVar.b((JSONObject) objD2), (JSONObject) o2Var.N0().o2().d());
            if (listB == null) {
                listB = EmptyList.INSTANCE;
            }
        } else {
            listB = EmptyList.INSTANCE;
        }
        List list2 = listB;
        List<String> list3 = o2Var.o;
        if (list3.size() == list2.size()) {
            int i = 0;
            for (Object obj2 : list3) {
                int i2 = i + 1;
                if (i < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                String str = (String) obj2;
                String str2 = list3.get(i);
                for (GalaxySKUPropertyValue galaxySKUPropertyValue : list2.get(i).getPropValues()) {
                    if (kotlin.jvm.internal.i.a(galaxySKUPropertyValue.getPropertyValueId(), str)) {
                        galaxySKUPropertyValue.setSelected(z);
                    }
                    list3.set(i, galaxySKUPropertyValue.getPropertyValueId());
                    androidx.lifecycle.e0<JSONObject> e0VarO3 = o2Var.N0().o2();
                    if (!(e0VarO3 instanceof androidx.lifecycle.d0) || e0VarO3.e()) {
                        c = 1;
                        objD = e0VarO3.d();
                    } else {
                        LinkedHashMap linkedHashMap2 = com.alibaba.arch.lifecycle.d.a;
                        Object obj3 = linkedHashMap2.get(JSONObject.class);
                        if (obj3 == null) {
                            c = 1;
                            b bVar = b.a;
                            linkedHashMap2.put(JSONObject.class, bVar);
                            obj3 = bVar;
                        } else {
                            c = 1;
                        }
                        androidx.lifecycle.f0 f0Var2 = (androidx.lifecycle.f0) obj3;
                        objD = android.taobao.windvane.extra.uc.v.a(e0VarO3, f0Var2, f0Var2);
                    }
                    boolean zB = tVar.b((JSONObject) objD);
                    AISkuSelectHelper aISkuSelectHelper = AISkuSelectHelper.a;
                    Set<String> set = o2Var.p;
                    if (zB) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(list3);
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1175616418")) {
                            Object[] objArr = new Object[2];
                            objArr[0] = this;
                            objArr[c] = list2;
                            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("-1175616418", objArr)).intValue();
                        } else {
                            try {
                                Iterator<GalaxySKUProperty> it = list2.iterator();
                                int i3 = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        iIntValue = -1;
                                        break;
                                    }
                                    Iterator<GalaxySKUProperty> it2 = it;
                                    if (kotlin.jvm.internal.i.a(it.next().getSkuPropertyId(), "200007763")) {
                                        iIntValue = i3;
                                        break;
                                    }
                                    i3++;
                                    it = it2;
                                }
                            } catch (Throwable th) {
                                Result.constructor-impl(kotlin.g.a(th));
                            }
                        }
                        if (iIntValue != -1) {
                            arrayList.set(iIntValue, null);
                        }
                        galaxySKUPropertyValue.setEnable(aISkuSelectHelper.f(arrayList, set));
                    } else {
                        galaxySKUPropertyValue.setEnable(aISkuSelectHelper.f(list3, set));
                    }
                    list3.set(i, str2);
                    o2Var = this;
                    tVar = tVar;
                    z = true;
                }
                o2Var = this;
                i = i2;
            }
        }
        return list2;
    }

    @Nullable
    public final JSONObject T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1316661608") ? (JSONObject) iSurgeon.surgeon$dispatch("1316661608", new Object[]{this}) : this.l;
    }

    public final boolean U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1158844400") ? ((Boolean) iSurgeon.surgeon$dispatch("-1158844400", new Object[]{this})).booleanValue() : this.j;
    }

    public final boolean V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1345295976") ? ((Boolean) iSurgeon.surgeon$dispatch("1345295976", new Object[]{this})).booleanValue() : this.g;
    }

    @NotNull
    public final androidx.lifecycle.e0<List<GalaxySKUProperty>> W0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2011262795") ? (androidx.lifecycle.e0) iSurgeon.surgeon$dispatch("-2011262795", new Object[]{this}) : this.q;
    }

    @Nullable
    public final String X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1484024273") ? (String) iSurgeon.surgeon$dispatch("-1484024273", new Object[]{this}) : this.k;
    }

    @NotNull
    public final IGalaxyComponent getComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1511024892") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("1511024892", new Object[]{this}) : this.d;
    }
}
