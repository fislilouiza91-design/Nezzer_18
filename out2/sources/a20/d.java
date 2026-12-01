package a20;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.base.LayoutAreaType;
import com.aliexpress.android.aesearch.srp.module.appbar.couponfloor.repo.CouponFloorFatigueRepoImpl;
import com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c00.b a = new c00.b(new CouponFloorFatigueRepoImpl(), new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.srp.parse.XSearchParser$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1179802196")) {
                return (String) iSurgeon.surgeon$dispatch("1179802196", new Object[]{this});
            }
            String str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date());
            i.e(str, "SimpleDateFormat(\"yyyyMM…Locale.US).format(Date())");
            return str;
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinkedHashMap<String, wx.a> a;

        @NotNull
        public final ArrayList b;

        @NotNull
        public final ArrayList c;

        public a(@NotNull LinkedHashMap linkedHashMap, @NotNull ArrayList arrayList, @NotNull ArrayList arrayList2) {
            this.a = linkedHashMap;
            this.b = arrayList;
            this.c = arrayList2;
        }

        @NotNull
        public final LinkedHashMap<String, wx.a> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-721308501") ? (LinkedHashMap) iSurgeon.surgeon$dispatch("-721308501", new Object[]{this}) : this.a;
        }

        @NotNull
        public final List<wx.a> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2000674168") ? (List) iSurgeon.surgeon$dispatch("-2000674168", new Object[]{this}) : this.c;
        }

        @NotNull
        public final List<wx.a> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-997975883") ? (List) iSurgeon.surgeon$dispatch("-997975883", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-361750096")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-361750096", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a.equals(aVar.a) && this.b.equals(aVar.b) && this.c.equals(aVar.c)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "458585447") ? ((Integer) iSurgeon.surgeon$dispatch("458585447", new Object[]{this})).intValue() : this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1512642179")) {
                return (String) iSurgeon.surgeon$dispatch("-1512642179", new Object[]{this});
            }
            return "FloorParseResult(floorModels=" + this.a + ", noResultCells=" + this.b + ", listHeaderCells=" + this.c + ')';
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0177  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e8 A[PHI: r2
      0x01e8: PHI (r2v16 wx.a) = (r2v15 wx.a), (r2v23 wx.a) binds: [B:72:0x01ab, B:85:0x01e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f9  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final c a(@Nullable JSONObject jSONObject) {
        c cVar;
        char c;
        char c2;
        a aVar;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        JSONObject jSONObject3;
        int i;
        p10.b bVar;
        int i2;
        wx.b bVarB;
        LinkedHashMap linkedHashMap;
        JSONObject jSONObject4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-260418307")) {
            return (c) iSurgeon.surgeon$dispatch("-260418307", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return new c(new LinkedHashMap(), EmptyList.INSTANCE, new LinkedHashMap(), null, null, new b(-1, "response is null", 8));
        }
        JSONObject jSONObject5 = jSONObject.getJSONObject("body");
        JSONObject jSONObject6 = jSONObject5 == null ? jSONObject : jSONObject5;
        JSONObject jSONObject7 = jSONObject6.getJSONObject("mods");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "500947525")) {
            cVar = (c) iSurgeon2.surgeon$dispatch("500947525", new Object[]{this, jSONObject6, jSONObject7});
        } else {
            JSONObject jSONObject8 = jSONObject7 != null ? jSONObject7.getJSONObject("direct") : null;
            if (jSONObject8 == null) {
                cVar = null;
            } else {
                wx.b bVarB2 = FloorViewModelFactory.a.b(jSONObject8, "direct");
                t00.a aVar2 = bVarB2 instanceof t00.a ? (t00.a) bVarB2 : null;
                if (aVar2 == null) {
                    cVar = null;
                } else {
                    aVar2.C(jSONObject8);
                    if (aVar2.T0()) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("direct", aVar2);
                        cVar = new c(new LinkedHashMap(), EmptyList.INSTANCE, linkedHashMap2, null, jSONObject6, null);
                    } else {
                        cVar = null;
                    }
                }
            }
        }
        if (cVar != null) {
            return cVar;
        }
        fy.a aVarB = e.b(jSONObject6);
        JSONObject jSONObject9 = jSONObject6.getJSONObject("layoutInfo");
        if (jSONObject9 == null || jSONObject7 == null) {
            return new c(new LinkedHashMap(), EmptyList.INSTANCE, new LinkedHashMap(), aVarB, jSONObject6, new b(-2, "layoutInfo or mods is null", 12));
        }
        Set setA = e.a(jSONObject9);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1402423407")) {
            aVar = (a) iSurgeon3.surgeon$dispatch("-1402423407", new Object[]{this, jSONObject9, jSONObject7, aVarB});
            c = 1;
            c2 = 3;
        } else {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry<String, LayoutAreaType> entry : e.c.entrySet()) {
                String key = entry.getKey();
                LayoutAreaType value = entry.getValue();
                JSONArray jSONArray2 = jSONObject9.getJSONArray(key);
                if (jSONArray2 != null) {
                    int size = jSONArray2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        String string = jSONArray2.getString(i3);
                        if (string == null || (jSONObject2 = jSONObject7.getJSONObject(string)) == null) {
                            jSONArray = jSONArray2;
                            jSONObject3 = jSONObject9;
                            i = i3;
                        } else {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            jSONArray = jSONArray2;
                            if (InstrumentAPI.support(iSurgeon4, "-422120749")) {
                                jSONObject3 = jSONObject9;
                                i = i3;
                                bVar = (p10.b) iSurgeon4.surgeon$dispatch("-422120749", new Object[]{this, string, jSONObject2, aVarB});
                            } else {
                                jSONObject3 = jSONObject9;
                                i = i3;
                                if (string.equals("searchTips")) {
                                    JSONObject jSONObject10 = jSONObject2.getJSONObject("content");
                                    if (q10.b.a.a(jSONObject10 != null ? jSONObject10.getString("tipsType") : null)) {
                                        bVar = new p10.b();
                                        bVar.F0(aVarB);
                                        bVar.C(jSONObject2);
                                    } else {
                                        bVar = null;
                                    }
                                } else {
                                    bVar = null;
                                }
                            }
                            if (bVar != null) {
                                arrayList.add(bVar);
                            } else {
                                wx.a aVarA = FloorViewModelFactory.a.a(jSONObject2, string);
                                if (aVarA == null) {
                                    ISurgeon iSurgeon5 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon5, "-593853316")) {
                                        aVarA = (sz.b) iSurgeon5.surgeon$dispatch("-593853316", new Object[]{this, jSONObject2});
                                    } else {
                                        String string2 = jSONObject2.getString("tItemType");
                                        aVarA = (string2 == null || string2.length() == 0 || !t.t(string2, "ahe_", false)) ? null : new sz.b();
                                    }
                                    if (aVarA != null) {
                                        aVarA.S0(value);
                                        aVarA.F0(aVarB);
                                        aVarA.C(jSONObject2);
                                        if (value == LayoutAreaType.LIST_HEADER) {
                                            arrayList2.add(aVarA);
                                        } else {
                                            linkedHashMap3.put(string, aVarA);
                                        }
                                    }
                                } else {
                                    aVarA.S0(value);
                                    aVarA.F0(aVarB);
                                    aVarA.C(jSONObject2);
                                    if (value == LayoutAreaType.LIST_HEADER) {
                                        arrayList2.add(aVarA);
                                    } else {
                                        linkedHashMap3.put(string, aVarA);
                                    }
                                }
                            }
                        }
                        i3 = i + 1;
                        jSONArray2 = jSONArray;
                        jSONObject9 = jSONObject3;
                    }
                }
            }
            c = 1;
            c2 = 3;
            aVar = new a(linkedHashMap3, arrayList, arrayList2);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1939581772")) {
            Object[] objArr = new Object[2];
            i2 = 0;
            objArr[0] = this;
            objArr[c] = jSONObject7;
            iSurgeon6.surgeon$dispatch("-1939581772", objArr);
        } else {
            i2 = 0;
            if (jSONObject7.getJSONObject("couponFloor") != null) {
                this.a.b();
            }
        }
        List<wx.a> listB = b(jSONObject7, aVarB, i2);
        listB.addAll(aVar.c());
        b bVar2 = (listB.isEmpty() && aVar.b().isEmpty()) ? new b(-3, "cells is empty", 12) : null;
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1338955860")) {
            Object[] objArr2 = new Object[4];
            objArr2[0] = this;
            objArr2[c] = jSONObject7;
            objArr2[2] = setA;
            objArr2[c2] = aVarB;
            linkedHashMap = (LinkedHashMap) iSurgeon7.surgeon$dispatch("1338955860", objArr2);
        } else {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (String str : jSONObject7.keySet()) {
                if (!i.a(str, "itemList") && !setA.contains(str) && (jSONObject4 = jSONObject7.getJSONObject(str)) != null) {
                    FloorViewModelFactory floorViewModelFactory = FloorViewModelFactory.a;
                    i.e(str, "key");
                    wx.b bVarB3 = floorViewModelFactory.b(jSONObject4, str);
                    if (bVarB3 != null) {
                        bVarB3.F0(aVarB);
                        bVarB3.C(jSONObject4);
                        linkedHashMap4.put(str, bVarB3);
                    }
                }
            }
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "2095223887")) {
                Object[] objArr3 = new Object[4];
                objArr3[0] = this;
                objArr3[c] = jSONObject7;
                objArr3[2] = aVarB;
                objArr3[c2] = linkedHashMap4;
                iSurgeon8.surgeon$dispatch("2095223887", objArr3);
            } else {
                for (String str2 : e.b) {
                    JSONObject jSONObject11 = jSONObject7.getJSONObject(str2);
                    if (jSONObject11 != null && (bVarB = FloorViewModelFactory.a.b(jSONObject11, str2)) != null) {
                        bVarB.F0(aVarB);
                        bVarB.C(jSONObject11);
                        linkedHashMap4.put(str2, bVarB);
                    }
                }
            }
            linkedHashMap = linkedHashMap4;
        }
        return new c(aVar.a(), listB, aVar.b(), linkedHashMap, aVarB, jSONObject6, bVar2);
    }

    public final List<wx.a> b(JSONObject jSONObject, fy.a aVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326474181")) {
            return (List) iSurgeon.surgeon$dispatch("326474181", new Object[]{this, jSONObject, aVar, Integer.valueOf(i)});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("itemList");
        if (jSONObject2 == null) {
            return new ArrayList();
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("style");
        aVar.k(jSONObject3);
        JSONObject jSONObject4 = jSONObject3 != null ? jSONObject3.getJSONObject("antiAddiction") : null;
        if (jSONObject4 != null) {
            boolean zA = i.a(jSONObject4.getString("anti_addiction"), "true");
            Integer integer = jSONObject4.getInteger("addiction_start_page");
            ux.b.b(aVar, new ux.a(zA, integer == null ? 0 : integer.intValue()));
        }
        JSONArray jSONArray = jSONObject2.getJSONArray("content");
        if (jSONArray == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        int size = jSONArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            JSONObject jSONObject5 = jSONArray.getJSONObject(i2);
            if (jSONObject5 != null) {
                com.aliexpress.android.aesearch.common.floor.product.d dVar = new com.aliexpress.android.aesearch.common.floor.product.d();
                dVar.F0(aVar);
                dVar.C(jSONObject5);
                if (dVar.getTItemType().length() != 0) {
                    dVar.u1(i2);
                    dVar.t1(i + i2);
                    arrayList.add(dVar);
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<wx.a> c(@NotNull JSONObject jSONObject, @NotNull fy.a aVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1277718137")) {
            return (List) iSurgeon.surgeon$dispatch("1277718137", new Object[]{this, jSONObject, aVar, Integer.valueOf(i)});
        }
        i.f(jSONObject, "response");
        i.f(aVar, "pageData");
        JSONObject jSONObject2 = jSONObject.getJSONObject("body");
        if (jSONObject2 != null) {
            jSONObject = jSONObject2;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("mods");
        return jSONObject3 == null ? EmptyList.INSTANCE : b(jSONObject3, aVar, i);
    }
}
