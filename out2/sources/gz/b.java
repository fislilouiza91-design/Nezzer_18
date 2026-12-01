package gz;

import android.taobao.windvane.extra.uc.u;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.d;
import com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.DaiCacheDataSource;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import fz.e;
import fz.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.a a;

    @NotNull
    public final DaiCacheDataSource b;

    public b(@NotNull com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.a aVar, @NotNull DaiCacheDataSource daiCacheDataSource) {
        this.a = aVar;
        this.b = daiCacheDataSource;
    }

    @Nullable
    public final List<d> a(@NotNull f fVar, @NotNull List<d> list, @NotNull List<fz.b> list2, boolean z) {
        JSONArray jSONArrayA;
        Map linkedHashMap;
        DaiCacheDataSource daiCacheDataSource;
        String string;
        d dVar;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927781707")) {
            return (List) iSurgeon.surgeon$dispatch("1927781707", new Object[]{this, fVar, list, list2, Boolean.valueOf(z)});
        }
        i.f(list, "unexposedFloors");
        i.f(list2, "cacheItems");
        if (!fVar.d() || !fVar.c() || (jSONArrayA = fVar.a()) == null || jSONArrayA.isEmpty()) {
            return null;
        }
        List<d> list3 = list;
        ArrayList arrayList = new ArrayList(s.m(list3));
        for (d dVar2 : list3) {
            arrayList.add(new fz.a(dVar2.f1(), dVar2.f1()));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2147185195")) {
            linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-2147185195", new Object[]{this, list, list2});
        } else {
            linkedHashMap = new LinkedHashMap();
            for (d dVar3 : list) {
                String string2 = dVar3.m1().getString("uniqueId");
                if (string2 != null) {
                    linkedHashMap.put(string2, dVar3);
                }
            }
            for (fz.b bVar : list2) {
                if (bVar.e().length() != 0) {
                    d dVar4 = new d();
                    dVar4.v1(bVar.c());
                    dVar4.t1(bVar.b());
                    dVar4.C(bVar.d());
                    dVar4.m1().put("uniqueId", bVar.e());
                    linkedHashMap.put(bVar.e(), dVar4);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = jSONArrayA.size();
        while (true) {
            daiCacheDataSource = this.b;
            if (i >= size || arrayList2.size() >= list.size() || i >= arrayList.size()) {
                break;
            }
            fz.a aVar = (fz.a) arrayList.get(i);
            JSONObject jSONObject = jSONArrayA.getJSONObject(i);
            if (jSONObject != null && (string = jSONObject.getString("uniqueId")) != null && (dVar = (d) linkedHashMap.get(string)) != null) {
                dVar.t1(aVar.a());
                arrayList2.add(dVar);
                if (z) {
                    daiCacheDataSource.e(dVar.h1());
                }
            }
            i++;
        }
        if (z) {
            ArrayList arrayList3 = new ArrayList(s.m(arrayList2));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((d) it.next()).h1());
            }
            Set setM0 = y.m0(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : list2) {
                if (!setM0.contains(((fz.b) obj).c())) {
                    arrayList4.add(obj);
                }
            }
            daiCacheDataSource.d(arrayList4);
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    @NotNull
    public final e b(@NotNull JSONObject jSONObject, @NotNull JSONArray jSONArray, @NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull String str4, @Nullable String str5) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1598736742")) {
            return (e) iSurgeon.surgeon$dispatch("-1598736742", new Object[]{this, jSONObject, jSONArray, str, str2, str3, str4, str5});
        }
        i.f(jSONObject, "jarvisContext");
        i.f(jSONArray, "cells");
        i.f(str4, "appVersion");
        com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.repo.a aVar = this.a;
        return new e(jSONObject, jSONArray, str, str2, str3, aVar.c(), str4, aVar.d(), str5);
    }

    public final void c(@NotNull e eVar, @NotNull l<? super f, kotlin.l> lVar, @NotNull l<? super String, kotlin.l> lVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "827138495")) {
            iSurgeon.surgeon$dispatch("827138495", new Object[]{this, eVar, lVar, lVar2});
        } else {
            i.f(eVar, "input");
            this.a.b(eVar, lVar, lVar2);
        }
    }

    @NotNull
    public final JSONArray d(@NotNull List<d> list, @NotNull List<fz.b> list2) {
        String str;
        String str2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "369977958")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("369977958", new Object[]{this, list, list2});
        }
        i.f(list2, "cacheItems");
        JSONArray jSONArray = new JSONArray();
        String strValueOf = String.valueOf(System.currentTimeMillis());
        Iterator<d> it = list.iterator();
        int i = 0;
        while (true) {
            str = "utLogMap";
            str2 = "trace";
            if (!it.hasNext()) {
                break;
            }
            d next = it.next();
            Iterator<d> it2 = it;
            String str3 = strValueOf + i;
            int i2 = i;
            next.m1().put("uniqueId", str3);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1765851743")) {
                jSONObject2 = (JSONObject) iSurgeon2.surgeon$dispatch("1765851743", new Object[]{this, next, str3});
            } else {
                JSONObject jSONObjectY0 = next.y0();
                if (jSONObjectY0 == null) {
                    jSONObjectY0 = new JSONObject();
                }
                String strH1 = next.h1();
                JSONObject jSONObject3 = jSONObjectY0.getJSONObject("jarvisMap");
                JSONObject jSONObject4 = jSONObjectY0.getJSONObject("trace");
                JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("utLogMap") : null;
                String string = jSONObject5 != null ? jSONObject5.getString("x_object_type") : null;
                String str4 = string == null ? InitSecurityBridge.BLANK_STRING : string;
                String string2 = jSONObjectY0.getString("albumId");
                if (string2 == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
                JSONObject jSONObjectA = u.a("x_object_id", strH1, "albumId", string2);
                jSONObjectA.put("uniqueId", str3);
                if (jSONObject5 == null) {
                    jSONObject5 = new JSONObject();
                }
                jSONObjectA.put("utlogMap", jSONObject5);
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                jSONObjectA.put("jarvisMap", jSONObject3);
                jSONObjectA.put("x_object_type", str4);
                jSONObjectA.put("fixed", "0");
                jSONObject2 = jSONObjectA;
            }
            jSONArray.add(jSONObject2);
            i = i2 + 1;
            it = it2;
        }
        Iterator<fz.b> it3 = list2.iterator();
        while (it3.hasNext()) {
            fz.b next2 = it3.next();
            String str5 = strValueOf + i;
            next2.f(str5);
            String str6 = strValueOf;
            ISurgeon iSurgeon3 = $surgeonFlag;
            Iterator<fz.b> it4 = it3;
            if (InstrumentAPI.support(iSurgeon3, "746232961")) {
                jSONObject = (JSONObject) iSurgeon3.surgeon$dispatch("746232961", new Object[]{this, next2, str5});
            } else {
                JSONObject jSONObject6 = next2.d().getJSONObject("jarvisMap");
                JSONObject jSONObject7 = next2.d().getJSONObject(str2);
                JSONObject jSONObject8 = jSONObject7 != null ? jSONObject7.getJSONObject(str) : null;
                String string3 = jSONObject8 != null ? jSONObject8.getString("x_object_type") : null;
                if (string3 == null) {
                    string3 = InitSecurityBridge.BLANK_STRING;
                }
                String string4 = next2.d().getString("albumId");
                if (string4 == null) {
                    string4 = InitSecurityBridge.BLANK_STRING;
                }
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("x_object_id", next2.c());
                jSONObject9.put("albumId", string4);
                jSONObject9.put("uniqueId", str5);
                if (jSONObject8 == null) {
                    jSONObject8 = new JSONObject();
                }
                jSONObject9.put("utlogMap", jSONObject8);
                if (jSONObject6 == null) {
                    jSONObject6 = new JSONObject();
                }
                jSONObject9.put("jarvisMap", jSONObject6);
                jSONObject9.put("x_object_type", string3);
                jSONObject9.put("fixed", "0");
                jSONObject = jSONObject9;
            }
            jSONArray.add(jSONObject);
            i++;
            it3 = it4;
            strValueOf = str6;
            str = str;
            str2 = str2;
        }
        return jSONArray;
    }

    @NotNull
    public final List e(int i, @NotNull List list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1821768291")) {
            return (List) iSurgeon.surgeon$dispatch("1821768291", new Object[]{this, list, Integer.valueOf(i), Boolean.valueOf(z)});
        }
        i.f(list, "floors");
        if (list.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof d) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        if (z && i >= 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "997343283")) {
                return (List) iSurgeon2.surgeon$dispatch("997343283", new Object[]{this, list, Integer.valueOf(i)});
            }
            ArrayList arrayList2 = new ArrayList();
            int i2 = i + 1;
            if (i2 < list.size()) {
                int size = list.size();
                while (i2 < size) {
                    wx.a aVar = (wx.a) list.get(i2);
                    if (!(aVar instanceof d)) {
                        break;
                    }
                    arrayList2.add(aVar);
                    i2++;
                }
            }
            return arrayList2;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "688416657")) {
            return (List) iSurgeon3.surgeon$dispatch("688416657", new Object[]{this, arrayList});
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i3 = size2 - 1;
                d dVar = (d) arrayList.get(size2);
                if (dVar.i1()) {
                    break;
                }
                arrayList3.add(0, dVar);
                if (i3 < 0) {
                    break;
                }
                size2 = i3;
            }
        }
        return arrayList3;
    }

    @NotNull
    public final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "453666182") ? (String) iSurgeon.surgeon$dispatch("453666182", new Object[]{this}) : this.a.c();
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "77896367") ? ((Boolean) iSurgeon.surgeon$dispatch("77896367", new Object[]{this})).booleanValue() : this.a.e();
    }

    @NotNull
    public final fz.d h(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187004797")) {
            return (fz.d) iSurgeon.surgeon$dispatch("1187004797", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return new fz.d(false, false, false);
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("edgeConfig");
        if (jSONObject2 == null) {
            return new fz.d(false, false, false);
        }
        Boolean bool = jSONObject2.getBoolean("enable");
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        Boolean bool2 = jSONObject2.getBoolean("needTriggerRank");
        boolean zBooleanValue2 = bool2 == null ? false : bool2.booleanValue();
        Boolean bool3 = jSONObject2.getBoolean("enable_real_exposure");
        return new fz.d(zBooleanValue, zBooleanValue2, bool3 != null ? bool3.booleanValue() : false);
    }
}
