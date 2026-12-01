package com.aliexpress.android.moduleaidetail.viewmodel.sku;

import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import c60.b;
import c60.c;
import c60.d;
import c60.e;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.content.h;
import com.aliexpress.android.moduleaidetail.usecase.sku.f;
import com.aliexpress.android.moduleaidetail.usecase.sku.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SkuStateManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public List<e> A;

    @NotNull
    public Map<String, String> B;

    @Nullable
    public String C;

    @Nullable
    public String D;

    @NotNull
    public Map<String, String> E;

    @Nullable
    public String F;

    @NotNull
    public Map<String, d> G;

    @Nullable
    public JSONObject H;

    @Nullable
    public JSONObject I;

    @NotNull
    public Map<String, ? extends JSONObject> J;

    @NotNull
    public Set<String> K;

    @Nullable
    public String L;

    @Nullable
    public String M;
    public boolean N;
    public boolean O;
    public boolean P;

    @NotNull
    public Map<String, String> Q;

    @Nullable
    public String R;
    public boolean S;

    @NotNull
    public final e0<String> T;

    @NotNull
    public final com.aliexpress.android.moduleaidetail.usecase.sku.d a;

    @NotNull
    public final f b;

    @NotNull
    public final com.aliexpress.android.moduleaidetail.usecase.sku.e c;

    @NotNull
    public final g d;

    @NotNull
    public final e0<List<c>> e;

    @NotNull
    public final e0<List<e>> f;

    @NotNull
    public final e0<c> g;

    @NotNull
    public final e0<Map<String, String>> h;

    @NotNull
    public final e0<List<e>> i;

    @NotNull
    public final e0<Integer> j;

    @NotNull
    public final e0<Integer> k;

    @NotNull
    public final e0<Boolean> l;

    @NotNull
    public final e0<a60.g> m;

    @NotNull
    public final e0<List<c60.f>> n;

    @NotNull
    public final e0<String> o;

    @NotNull
    public final e0<c60.g> p;

    @NotNull
    public final e0<String> q;

    @NotNull
    public final e0<String> r;

    @NotNull
    public final e0<Integer> s;

    @NotNull
    public final e0<List<String>> t;

    @NotNull
    public final d0<Integer> u;

    @NotNull
    public final e0<Boolean> v;

    @NotNull
    public final e0<Boolean> w;

    @NotNull
    public final e0<Boolean> x;

    @NotNull
    public final e0<b> y;

    @NotNull
    public List<c> z;

    public SkuStateManager(@NotNull com.aliexpress.android.moduleaidetail.usecase.sku.d dVar, @NotNull f fVar, @NotNull com.aliexpress.android.moduleaidetail.usecase.sku.e eVar, @NotNull g gVar) {
        this.a = dVar;
        this.b = fVar;
        this.c = eVar;
        this.d = gVar;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.e = new e0<>(emptyList);
        this.f = new e0<>(emptyList);
        this.g = new e0<>();
        this.h = new e0<>(i0.e());
        this.i = new e0<>(emptyList);
        this.j = new e0<>(0);
        e0<Integer> e0Var = new e0<>(0);
        this.k = e0Var;
        Boolean bool = Boolean.FALSE;
        this.l = new e0<>(bool);
        this.m = new e0<>();
        this.n = new e0<>(emptyList);
        this.o = new e0<>((Object) null);
        this.p = new e0<>(c60.g.b.a);
        this.q = new e0<>();
        this.r = new e0<>();
        this.s = new e0<>();
        this.t = new e0<>(emptyList);
        d0<Integer> d0Var = new d0<>();
        d0Var.m(1);
        d0Var.n(e0Var, new h(d0Var, 2));
        this.u = d0Var;
        this.v = new e0<>();
        this.w = new e0<>(bool);
        this.x = new e0<>(bool);
        this.y = new e0<>();
        this.z = emptyList;
        this.A = emptyList;
        this.B = i0.e();
        this.E = i0.e();
        this.G = i0.e();
        this.J = i0.e();
        this.K = EmptySet.INSTANCE;
        this.Q = i0.e();
        this.S = true;
        this.T = new e0<>();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x020c  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b1  */
    public static c M(SkuStateManager skuStateManager, int i) {
        c cVar;
        Object next;
        Object next2;
        EmptyList emptyList;
        String strG;
        Object next3;
        Object next4;
        String str;
        Object next5;
        a60.g gVar;
        Object aVar;
        String strA;
        String str2;
        Object next6;
        String strG2;
        boolean z = (i & 1) == 0;
        boolean z2 = (i & 2) == 0;
        skuStateManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1956670648")) {
            return (c) iSurgeon.surgeon$dispatch("-1956670648", new Object[]{skuStateManager, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        boolean z3 = skuStateManager.A.isEmpty() && !skuStateManager.z.isEmpty();
        skuStateManager.x.m(Boolean.valueOf(z3));
        List<c> list = skuStateManager.z;
        List<e> list2 = skuStateManager.A;
        Map<String, String> map = skuStateManager.B;
        boolean z4 = skuStateManager.S;
        g gVar2 = skuStateManager.d;
        List<e> listB = gVar2.b(list, list2, map, z4);
        c cVarC = z3 ? (c) y.I(skuStateManager.z) : gVar2.c(skuStateManager.z, skuStateManager.B);
        skuStateManager.e.m(skuStateManager.z);
        skuStateManager.f.m(skuStateManager.A);
        skuStateManager.h.m(skuStateManager.B);
        skuStateManager.i.m(listB);
        skuStateManager.g.m(cVarC);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1826982525")) {
            iSurgeon2.surgeon$dispatch("-1826982525", new Object[]{skuStateManager, cVarC});
        } else {
            if (cVarC != null) {
                cVar = cVarC;
            } else if (!skuStateManager.P || skuStateManager.R == null) {
                cVar = null;
            } else {
                Iterator<T> it = skuStateManager.z.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!i.a(((c) next).f(), skuStateManager.R));
                cVar = (c) next;
            }
            if (cVar != null) {
                int iH = cVar.h();
                int iB = cVar.b();
                skuStateManager.j.m(Integer.valueOf(iH));
                skuStateManager.k.m(iB <= 0 ? Integer.valueOf(iH) : iH <= 0 ? 0 : Integer.valueOf(Math.min(iH, iB)));
            }
        }
        if (skuStateManager.P && cVarC != null) {
            skuStateManager.Q = i0.q(skuStateManager.B);
            skuStateManager.R = cVarC.f();
        }
        e0<Boolean> e0Var = skuStateManager.l;
        if (z2) {
            e0Var.m(Boolean.FALSE);
        } else if (z) {
            e0Var.m(Boolean.TRUE);
        }
        e0<List<c60.f>> e0Var2 = skuStateManager.n;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "518303708")) {
            emptyList = (List) iSurgeon3.surgeon$dispatch("518303708", new Object[]{skuStateManager});
        } else {
            Iterator<T> it2 = skuStateManager.A.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((e) next2).d());
            e eVar = (e) next2;
            if (eVar == null) {
                emptyList = EmptyList.INSTANCE;
            } else {
                List<c60.f> listF = eVar.f();
                EmptyList arrayList = new ArrayList();
                for (Object obj : listF) {
                    c60.f fVar = (c60.f) obj;
                    if (!fVar.h().isEmpty() || ((strG = fVar.g()) != null && strG.length() != 0)) {
                        arrayList.add(obj);
                    }
                }
                emptyList = arrayList;
            }
        }
        e0Var2.m(emptyList);
        e0<String> e0Var3 = skuStateManager.o;
        Iterator<T> it3 = skuStateManager.A.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!((e) next3).d());
        e eVar2 = (e) next3;
        e0Var3.m(eVar2 != null ? eVar2.k() : null);
        e0<a60.g> e0Var4 = skuStateManager.m;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-83897705")) {
            gVar = (a60.g) iSurgeon4.surgeon$dispatch("-83897705", new Object[]{skuStateManager});
        } else {
            Iterator<T> it4 = skuStateManager.A.iterator();
            do {
                if (!it4.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it4.next();
            } while (!((e) next4).d());
            e eVar3 = (e) next4;
            if (eVar3 == null || (str = skuStateManager.B.get(eVar3.j())) == null) {
                gVar = null;
            } else {
                Iterator<T> it5 = eVar3.f().iterator();
                do {
                    if (!it5.hasNext()) {
                        next5 = null;
                        break;
                    }
                    next5 = it5.next();
                } while (!i.a(((c60.f) next5).k(), str));
                c60.f fVar2 = (c60.f) next5;
                if (fVar2 == null) {
                    gVar = null;
                } else {
                    gVar = new a60.g(fVar2.k(), fVar2.i(), fVar2.g(), fVar2.h());
                }
            }
        }
        e0Var4.m(gVar);
        e0<c60.g> e0Var5 = skuStateManager.p;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1793872037")) {
            aVar = (c60.g) iSurgeon5.surgeon$dispatch("1793872037", new Object[]{skuStateManager, cVarC});
        } else if (cVarC == null) {
            aVar = c60.g.b.a;
        } else if (cVarC.c()) {
            int iH2 = cVarC.h();
            aVar = iH2 <= 0 ? c60.g.d.a : new c60.g.a(iH2);
        } else {
            aVar = c60.g.c.a;
        }
        e0Var5.m(aVar);
        e0<String> e0Var6 = skuStateManager.q;
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "2119345630")) {
            strA = (String) iSurgeon6.surgeon$dispatch("2119345630", new Object[]{skuStateManager, cVarC});
        } else if (cVarC != null) {
            c.a aVarA = cVarC.a();
            strA = aVarA != null ? aVarA.a() : null;
            if ((strA == null || strA.length() == 0) && ((strA = cVarC.e()) == null || strA.length() <= 0)) {
                strA = null;
            }
        } else {
            strA = null;
        }
        e0Var6.m(strA);
        e0<String> e0Var7 = skuStateManager.r;
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon7, "286222490")) {
            Iterator<e> it6 = skuStateManager.A.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    str2 = skuStateManager.M;
                    break;
                }
                e next7 = it6.next();
                String str3 = skuStateManager.B.get(next7.j());
                if (str3 != null) {
                    Iterator<T> it7 = next7.f().iterator();
                    do {
                        if (!it7.hasNext()) {
                            next6 = null;
                            break;
                        }
                        next6 = it7.next();
                    } while (!i.a(((c60.f) next6).k(), str3));
                    c60.f fVar3 = (c60.f) next6;
                    if (fVar3 != null && (strG2 = fVar3.g()) != null && strG2.length() != 0) {
                        str2 = strG2;
                        break;
                    }
                }
            }
        } else {
            str2 = (String) iSurgeon7.surgeon$dispatch("286222490", new Object[]{skuStateManager});
        }
        e0Var7.m(str2);
        if (!i.a(skuStateManager.B, skuStateManager.E)) {
            skuStateManager.v.m(Boolean.TRUE);
        }
        skuStateManager.E = i0.q(skuStateManager.B);
        if (!skuStateManager.N) {
            skuStateManager.N = true;
        }
        return cVarC;
    }

    public static void a(d0 d0Var, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-547151029")) {
            iSurgeon.surgeon$dispatch("-547151029", new Object[]{d0Var, num});
            return;
        }
        Integer num2 = (Integer) d0Var.d();
        if (num2 == null) {
            num2 = 1;
        }
        int iIntValue = num2.intValue();
        i.e(num, "maxLimit");
        if (num.intValue() <= 0 || iIntValue <= num.intValue()) {
            return;
        }
        d0Var.m(num);
    }

    @NotNull
    public final List<c> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-487691527") ? (List) iSurgeon.surgeon$dispatch("-487691527", new Object[]{this}) : this.z;
    }

    @Nullable
    public final JSONObject B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2057675367") ? (JSONObject) iSurgeon.surgeon$dispatch("2057675367", new Object[]{this}) : this.H;
    }

    @NotNull
    public final e0<List<e>> C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1185514502") ? (e0) iSurgeon.surgeon$dispatch("-1185514502", new Object[]{this}) : this.i;
    }

    @NotNull
    public final e0<c60.g> D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-248429365") ? (e0) iSurgeon.surgeon$dispatch("-248429365", new Object[]{this}) : this.p;
    }

    @NotNull
    public final e0<Integer> E() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-818563286") ? (e0) iSurgeon.surgeon$dispatch("-818563286", new Object[]{this}) : this.s;
    }

    public final void F(@Nullable JSONObject jSONObject, @Nullable String str, @Nullable JSONArray jSONArray, @Nullable JSONObject jSONObject2) {
        int iH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622993020")) {
            iSurgeon.surgeon$dispatch("-622993020", new Object[]{this, jSONObject, str, jSONArray, jSONObject2});
            return;
        }
        this.D = str;
        if (jSONObject2 != null) {
            e0<Integer> e0Var = this.j;
            String string = jSONObject2.getString("skuStock");
            if (string == null || (iH = s.h(string)) == null) {
                iH = 0;
            }
            e0Var.m(iH);
        }
        com.aliexpress.android.moduleaidetail.usecase.sku.d dVar = this.a;
        this.G = dVar.g(jSONObject);
        this.H = dVar.h(jSONObject);
        this.I = dVar.j(jSONObject);
        this.J = dVar.d(jSONObject);
        this.K = dVar.f(jSONObject);
        JSONArray jSONArrayC = dVar.c(jSONObject);
        List<e> listC = c(dVar.i(this.L, this.K, jSONArray));
        this.z = dVar.a(jSONArrayC, this.G, listC, this.I);
        this.A = listC;
        L();
        M(this, 3);
    }

    public final void G(@Nullable String str) {
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999075945")) {
            iSurgeon.surgeon$dispatch("1999075945", new Object[]{this, str});
        } else {
            int iIntValue = (str == null || (numH = s.h(str)) == null) ? 1 : numH.intValue();
            this.u.m(iIntValue > 0 ? Integer.valueOf(iIntValue) : 1);
        }
    }

    public final void H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1245018000")) {
            iSurgeon.surgeon$dispatch("1245018000", new Object[]{this});
            return;
        }
        this.O = true;
        e0<Boolean> e0Var = this.w;
        Object objD = e0Var.d();
        Boolean bool = Boolean.TRUE;
        if (i.a(objD, bool)) {
            return;
        }
        e0Var.m(bool);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    @NotNull
    public final void I(@Nullable JSONObject jSONObject, @Nullable String str, @Nullable JSONArray jSONArray) {
        String strN;
        Map<String, ? extends JSONObject> map;
        LinkedHashMap linkedHashMap;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075141508")) {
            return;
        }
        com.aliexpress.android.moduleaidetail.usecase.sku.d dVar = this.a;
        Map<String, d> mapG = dVar.g(jSONObject);
        JSONObject jSONObjectH = dVar.h(jSONObject);
        JSONObject jSONObjectJ = dVar.j(jSONObject);
        JSONArray jSONArrayC = dVar.c(jSONObject);
        if (jSONObject != null && jSONObject.containsKey("skuHotInfo")) {
            z = true;
        }
        Set<String> setF = dVar.f(jSONObject);
        if (z) {
            this.K = setF;
        }
        List<e> listC = c(dVar.i(this.L, this.K, jSONArray));
        if (str == null) {
            strN = n();
        } else {
            strN = str.length() > 0 ? str : null;
            if (strN == null) {
                strN = n();
            }
        }
        Map<String, d> map2 = this.G;
        f fVar = this.b;
        this.G = fVar.e(strN, map2, mapG);
        this.H = fVar.b(this.H, jSONObjectH, strN);
        this.I = fVar.b(this.I, jSONObjectJ, strN);
        if (strN == null || strN.length() == 0) {
            map = this.J;
        } else {
            Map<String, JSONObject> mapD = dVar.d(jSONObject);
            linkedHashMap = new LinkedHashMap(this.J);
            JSONObject jSONObject2 = mapD.get(strN);
            if (jSONObject2 != null) {
                map = linkedHashMap;
                linkedHashMap.put(strN, jSONObject2);
                map = linkedHashMap;
            }
        }
        map = linkedHashMap;
        this.J = map;
        List<e> list = listC;
        this.z = fVar.c(this.z, dVar.a(jSONArrayC, this.G, !list.isEmpty() ? listC : this.A, this.I));
        if (!list.isEmpty()) {
            this.A = fVar.f(this.A, listC);
        }
        b();
        if (str != null && str.length() != 0) {
            this.D = str;
        }
        M(this, 1);
        if (jSONObject != null) {
            jSONObject.getJSONArray("skuPathList");
        }
        if (jSONObject != null) {
            jSONObject.getJSONArray("priceList");
        }
    }

    public final void J(@Nullable JSONObject jSONObject, @Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "182520985")) {
            iSurgeon.surgeon$dispatch("182520985", new Object[]{this, jSONObject, jSONArray});
            return;
        }
        com.aliexpress.android.moduleaidetail.usecase.sku.d dVar = this.a;
        Map<String, d> mapG = dVar.g(jSONObject);
        JSONObject jSONObjectH = dVar.h(jSONObject);
        JSONObject jSONObjectJ = dVar.j(jSONObject);
        JSONArray jSONArrayC = dVar.c(jSONObject);
        Set<String> setF = dVar.f(jSONObject);
        if (!setF.isEmpty()) {
            this.K = setF;
        }
        List<e> listC = c(dVar.i(this.L, this.K, jSONArray));
        Map<String, d> map = this.G;
        f fVar = this.b;
        this.G = fVar.d(map, mapG);
        this.H = fVar.a(this.H, jSONObjectH);
        this.I = fVar.a(this.I, jSONObjectJ);
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.J);
        linkedHashMap.putAll(dVar.d(jSONObject));
        this.J = linkedHashMap;
        this.z = fVar.c(this.z, dVar.a(jSONArrayC, this.G, listC, this.I));
        this.A = fVar.f(this.A, listC);
        b();
        if (this.B.isEmpty()) {
            L();
            if (this.P && this.B.isEmpty() && !this.Q.isEmpty()) {
                Map<String, String> mapH = h(this.A, this.Q);
                if (!mapH.isEmpty()) {
                    this.B = mapH;
                }
            }
        }
        M(this, 3);
    }

    public final void K(int i, @NotNull String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759765789")) {
            iSurgeon.surgeon$dispatch("759765789", new Object[]{this, str, Integer.valueOf(i), str2, str3});
        } else {
            this.y.m(new b(str, i, str2, str3));
        }
    }

    public final void L() {
        String strF;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054793533")) {
            iSurgeon.surgeon$dispatch("1054793533", new Object[]{this});
            return;
        }
        c cVarA = this.c.a(this.C, this.D, this.z);
        g gVar = this.d;
        Map<String, String> mapA = gVar.a(cVarA);
        if (mapA.isEmpty() && (str = this.F) != null && str.length() != 0) {
            String str2 = this.F;
            i.c(str2);
            mapA = d(str2, this.A);
        }
        if (!this.P) {
            this.B = mapA;
            return;
        }
        this.Q = mapA;
        if (cVarA == null || (strF = cVarA.f()) == null) {
            c cVarC = gVar.c(this.z, mapA);
            strF = cVarC != null ? cVarC.f() : null;
        }
        this.R = strF;
        this.B = h(this.A, mapA);
    }

    public final void N() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920434214")) {
            iSurgeon.surgeon$dispatch("-920434214", new Object[]{this});
            return;
        }
        this.G = i0.e();
        this.H = null;
        this.I = null;
        this.J = i0.e();
        EmptyList emptyList = EmptyList.INSTANCE;
        this.z = emptyList;
        this.A = emptyList;
        this.B = i0.e();
        this.E = i0.e();
        this.C = null;
        this.D = null;
        this.F = null;
        this.Q = i0.e();
        this.R = null;
        this.K = EmptySet.INSTANCE;
        this.L = null;
        this.M = null;
        this.N = false;
        this.O = false;
        this.u.m(1);
    }

    @Nullable
    public final c O(@NotNull String str) {
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219608041")) {
            return (c) iSurgeon.surgeon$dispatch("-219608041", new Object[]{this, str});
        }
        i.f(str, "valueId");
        Iterator<T> it = this.A.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((e) next).d());
        e eVar = (e) next;
        if (eVar == null || i.a(this.B.get(eVar.j()), str)) {
            return null;
        }
        H();
        LinkedHashMap linkedHashMapS = i0.s(this.B);
        linkedHashMapS.put(eVar.j(), str);
        this.B = linkedHashMapS;
        if (this.P) {
            LinkedHashMap linkedHashMapS2 = i0.s(this.Q);
            linkedHashMapS2.put(eVar.j(), str);
            this.Q = linkedHashMapS2;
            c cVarC = this.d.c(this.z, linkedHashMapS2);
            this.R = cVarC != null ? cVarC.f() : null;
        }
        return M(this, 2);
    }

    public final void P(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1788703896")) {
            iSurgeon.surgeon$dispatch("1788703896", new Object[]{this, str});
        } else {
            this.M = str;
        }
    }

    public final void Q(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494017067")) {
            iSurgeon.surgeon$dispatch("494017067", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.S = z;
        }
    }

    public final void R(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646979784")) {
            iSurgeon.surgeon$dispatch("646979784", new Object[]{this, str});
        } else {
            this.L = str;
        }
    }

    public final void S(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1018065024")) {
            iSurgeon.surgeon$dispatch("-1018065024", new Object[]{this, str});
        } else {
            this.T.m(str);
        }
    }

    public final void T(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759257592")) {
            iSurgeon.surgeon$dispatch("759257592", new Object[]{this, str});
        } else {
            this.C = str;
        }
    }

    public final void U(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140703404")) {
            iSurgeon.surgeon$dispatch("2140703404", new Object[]{this, str});
        } else {
            this.F = str;
        }
    }

    public final void V(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1458805367")) {
            iSurgeon.surgeon$dispatch("-1458805367", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.P = z;
        }
    }

    @Nullable
    public final void W(@NotNull String str, @NotNull String str2, boolean z, boolean z2) {
        Object next;
        c60.f fVar;
        List<c60.f> listF;
        Object next2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61302219")) {
            return;
        }
        H();
        Iterator<T> it = this.A.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!i.a(((e) next).j(), str));
        e eVar = (e) next;
        if (eVar == null || (listF = eVar.f()) == null) {
            fVar = null;
        } else {
            Iterator<T> it2 = listF.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!i.a(((c60.f) next2).k(), str2));
            fVar = (c60.f) next2;
        }
        boolean z3 = fVar != null && fVar.d();
        if (!i.a(this.B.get(str), str2)) {
            LinkedHashMap linkedHashMapS = i0.s(this.B);
            linkedHashMapS.put(str, str2);
            this.B = linkedHashMapS;
            if (this.P) {
                LinkedHashMap linkedHashMapS2 = i0.s(this.Q);
                linkedHashMapS2.put(str, str2);
                this.Q = linkedHashMapS2;
                c cVarC = this.d.c(this.z, linkedHashMapS2);
                this.R = cVarC != null ? cVarC.f() : null;
            }
            M(this, 2);
            return;
        }
        if (z3 || z2) {
            M(this, 2);
            return;
        }
        if ((!z || this.P) && this.P) {
            LinkedHashMap linkedHashMapS3 = i0.s(this.B);
            linkedHashMapS3.remove(str);
            this.B = linkedHashMapS3;
            M(this, 2);
        }
    }

    public final void X(@NotNull LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849662534")) {
            iSurgeon.surgeon$dispatch("-1849662534", new Object[]{this, linkedHashMap});
            return;
        }
        this.Q = linkedHashMap;
        c cVarC = this.d.c(this.z, linkedHashMap);
        this.R = cVarC != null ? cVarC.f() : null;
    }

    public final void Y(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137465270")) {
            iSurgeon.surgeon$dispatch("137465270", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        Integer num = (Integer) this.k.d();
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        if (iIntValue > 0 && i > iIntValue) {
            i = iIntValue;
        }
        this.u.m(i > 0 ? Integer.valueOf(i) : 1);
    }

    public final void Z(@NotNull JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331018283")) {
            iSurgeon.surgeon$dispatch("1331018283", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("localSyncInfo");
        JSONObject jSONObject4 = this.H;
        if (jSONObject4 != null && jSONObject3 != null) {
            jSONObject3.put("skuPriceMap", jSONObject4);
        }
        JSONObject jSONObject5 = this.I;
        if (jSONObject5 != null && jSONObject3 != null) {
            jSONObject3.put("skuQuantityMap", jSONObject5);
        }
        String strN = n();
        JSONObject jSONObjectW = w();
        JSONObject jSONObject6 = null;
        if (strN != null && strN.length() != 0 && (jSONObject2 = this.H) != null) {
            jSONObject6 = jSONObject2.getJSONObject(strN);
        }
        jSONObject.put("selectSKUPriceInfo", jSONObjectW);
        jSONObject.put("selectSkuPriceCo", jSONObject6);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205291636")) {
            iSurgeon.surgeon$dispatch("205291636", new Object[]{this});
            return;
        }
        if (this.K.isEmpty()) {
            return;
        }
        List<e> list = this.A;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        for (e eVarA : list) {
            List<c60.f> listF = eVarA.f();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(listF));
            for (c60.f fVarA : listF) {
                boolean zContains = this.K.contains(fVarA.k());
                if (zContains != fVarA.n() || (zContains && !i.a(this.L, fVarA.f()))) {
                    fVarA = c60.f.a(fVarA, false, false, zContains, zContains ? this.L : null, 29695);
                }
                arrayList2.add(fVarA);
            }
            if (arrayList2 != eVarA.f()) {
                eVarA = e.a(eVarA, arrayList2, 16379);
            }
            arrayList.add(eVarA);
        }
        this.A = arrayList;
    }

    public final List<e> c(List<e> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1342866578")) {
            return (List) iSurgeon.surgeon$dispatch("1342866578", new Object[]{this, list});
        }
        if (!this.S) {
            return list;
        }
        List<e> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
        for (e eVarA : list2) {
            if (i.a(eVarA.j(), "200007763")) {
                eVarA = e.a(eVarA, null, 16351);
            }
            arrayList.add(eVarA);
        }
        return arrayList;
    }

    public final Map<String, String> d(String str, List<e> list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591954118")) {
            return (Map) iSurgeon.surgeon$dispatch("-591954118", new Object[]{this, str, list});
        }
        List listM = w.M(str, new String[]{","}, 0, 6);
        if (listM.size() != list.size()) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                r.l();
                throw null;
            }
            e eVar = (e) obj;
            String str2 = (String) listM.get(i);
            if (!i.a(str2, "null") && str2.length() > 0) {
                List<c60.f> listF = eVar.f();
                if (!(listF instanceof Collection) || !listF.isEmpty()) {
                    Iterator<T> it = listF.iterator();
                    while (it.hasNext()) {
                        if (i.a(((c60.f) it.next()).k(), str2)) {
                            linkedHashMap.put(eVar.j(), str2);
                            break;
                        }
                    }
                }
            }
            i = i2;
        }
        return linkedHashMap;
    }

    public final boolean e() {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "979028820")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("979028820", new Object[]{this, Boolean.FALSE})).booleanValue();
        }
        if (!this.A.isEmpty()) {
            List<e> list = this.A;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    if (!this.B.containsKey(((e) it.next()).j())) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
                break;
            }
            c cVar = (c) this.g.d();
            if (!z || cVar == null) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public final String f(@Nullable JSONArray jSONArray) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-164642427")) {
            return (String) iSurgeon.surgeon$dispatch("-164642427", new Object[]{this, jSONArray});
        }
        List<e> list = this.A;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (i.a(((e) it.next()).j(), "200007763")) {
                    Map<String, String> map = this.P ? this.Q : this.B;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!i.a(entry.getKey(), "200007763")) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        arrayList.add(((String) entry2.getKey()) + ':' + ((String) entry2.getValue()));
                    }
                    Set setM0 = y.m0(arrayList);
                    if (setM0.isEmpty()) {
                        return n();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (jSONArray != null) {
                        for (Object obj : jSONArray) {
                            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                            if (jSONObject != null && (string = jSONObject.getString("path")) != null && y.m0(w.M(string, new String[]{";"}, 0, 6)).containsAll(setM0) && (string2 = jSONObject.getString("skuId")) != null) {
                                String str = string2.length() > 0 ? string2 : null;
                                if (str != null) {
                                    arrayList2.add(str);
                                }
                            }
                        }
                    }
                    return arrayList2.isEmpty() ? n() : y.N(arrayList2, ",", (String) null, (String) null, (l) null, 62);
                }
            }
        }
        return n();
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1878154447")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1878154447", new Object[]{this})).booleanValue();
        }
        boolean z = this.O;
        this.O = false;
        return z;
    }

    public final Map h(List list, Map map) {
        Object next;
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526426489")) {
            return (Map) iSurgeon.surgeon$dispatch("1526426489", new Object[]{this, map, list});
        }
        if (map.isEmpty()) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            String str = (String) map.get(eVar.j());
            if (str != null) {
                if (i.a(eVar.j(), "200007763")) {
                    linkedHashMap.put(eVar.j(), str);
                } else {
                    Iterator<T> it2 = eVar.f().iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!i.a(((c60.f) next).k(), str));
                    c60.f fVar = (c60.f) next;
                    if (fVar != null) {
                        String strG = fVar.g();
                        boolean z = ((strG == null || strG.length() == 0) && fVar.h().isEmpty()) ? false : true;
                        boolean z2 = (!eVar.o() || (strC = fVar.c()) == null || strC.length() == 0) ? false : true;
                        if (z || z2) {
                            linkedHashMap.put(eVar.j(), str);
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public final void i(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2009147746")) {
            iSurgeon.surgeon$dispatch("2009147746", new Object[]{this, str});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        Map<String, String> mapD = d(str, this.A);
        if (mapD.isEmpty()) {
            return;
        }
        H();
        this.B = mapD;
        if (this.P) {
            LinkedHashMap linkedHashMapS = i0.s(this.Q);
            linkedHashMapS.putAll(mapD);
            this.Q = linkedHashMapS;
            c cVarC = this.d.c(this.z, linkedHashMapS);
            this.R = cVarC != null ? cVarC.f() : null;
        }
        M(this, 2);
    }

    @NotNull
    public final e0<List<c60.f>> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-9186210") ? (e0) iSurgeon.surgeon$dispatch("-9186210", new Object[]{this}) : this.n;
    }

    @Nullable
    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313295310")) {
            return (String) iSurgeon.surgeon$dispatch("1313295310", new Object[]{this});
        }
        if (this.A.isEmpty()) {
            return null;
        }
        return y.N(this.A, ",", (String) null, (String) null, new l<e, CharSequence>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.sku.SkuStateManager$getCurSelectedPropValueIds$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @NotNull
            public final CharSequence invoke(@NotNull e eVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-190748425")) {
                    return (CharSequence) iSurgeon2.surgeon$dispatch("-190748425", new Object[]{this, eVar});
                }
                i.f(eVar, "property");
                String str = this.this$0.B.get(eVar.j());
                return str != null ? str : "null";
            }
        }, 30);
    }

    @Nullable
    public final String l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1319912044")) {
            return (String) iSurgeon.surgeon$dispatch("-1319912044", new Object[]{this});
        }
        boolean zE = e();
        e0<c> e0Var = this.g;
        if (zE) {
            c cVar = (c) e0Var.d();
            if (cVar != null) {
                return cVar.f();
            }
            return null;
        }
        if (this.P) {
            return this.R;
        }
        c cVar2 = (c) e0Var.d();
        if (cVar2 != null) {
            return cVar2.f();
        }
        return null;
    }

    @NotNull
    public final e0<Boolean> m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "474534109") ? (e0) iSurgeon.surgeon$dispatch("474534109", new Object[]{this}) : this.l;
    }

    @Nullable
    public final String n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "378314032")) {
            return (String) iSurgeon.surgeon$dispatch("378314032", new Object[]{this});
        }
        if (this.P) {
            return this.R;
        }
        c cVar = (c) this.g.d();
        if (cVar != null) {
            return cVar.f();
        }
        return null;
    }

    @NotNull
    public final e0<Boolean> o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1834826333") ? (e0) iSurgeon.surgeon$dispatch("-1834826333", new Object[]{this}) : this.w;
    }

    @NotNull
    public final e0<String> p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1412674968") ? (e0) iSurgeon.surgeon$dispatch("-1412674968", new Object[]{this}) : this.T;
    }

    @NotNull
    public final e0<Integer> q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-775872270") ? (e0) iSurgeon.surgeon$dispatch("-775872270", new Object[]{this}) : this.k;
    }

    @NotNull
    public final e0<b> r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "466136678") ? (e0) iSurgeon.surgeon$dispatch("466136678", new Object[]{this}) : this.y;
    }

    @NotNull
    public final d0<Integer> s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1786470097") ? (d0) iSurgeon.surgeon$dispatch("-1786470097", new Object[]{this}) : this.u;
    }

    @NotNull
    public final e0<a60.g> t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1547628190") ? (e0) iSurgeon.surgeon$dispatch("1547628190", new Object[]{this}) : this.m;
    }

    @Nullable
    public final c u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1437836478") ? (c) iSurgeon.surgeon$dispatch("1437836478", new Object[]{this}) : (c) this.g.d();
    }

    @NotNull
    public final e0<c> v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "856231733") ? (e0) iSurgeon.surgeon$dispatch("856231733", new Object[]{this}) : this.g;
    }

    @Nullable
    public final JSONObject w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841028714")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1841028714", new Object[]{this});
        }
        String strN = n();
        if (strN == null) {
            return null;
        }
        return this.J.get(strN);
    }

    @NotNull
    public final e0<Map<String, String>> x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-481617004") ? (e0) iSurgeon.surgeon$dispatch("-481617004", new Object[]{this}) : this.h;
    }

    @NotNull
    public final e0<List<String>> y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "24670146") ? (e0) iSurgeon.surgeon$dispatch("24670146", new Object[]{this}) : this.t;
    }

    @NotNull
    public final e0<String> z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-713372651") ? (e0) iSurgeon.surgeon$dispatch("-713372651", new Object[]{this}) : this.o;
    }
}
