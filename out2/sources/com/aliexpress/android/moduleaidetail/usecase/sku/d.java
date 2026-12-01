package com.aliexpress.android.moduleaidetail.usecase.sku;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.d0;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.ranges.h;
import kotlin.text.s;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:109:0x0245  */
    /* JADX WARN: Code duplicated, block: B:110:0x0259 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x025b  */
    /* JADX WARN: Code duplicated, block: B:112:0x025e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0288  */
    /* JADX WARN: Code duplicated, block: B:116:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x029e  */
    /* JADX WARN: Code duplicated, block: B:118:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:120:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:123:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:132:0x0310  */
    /* JADX WARN: Code duplicated, block: B:140:0x032a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x030a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0213  */
    @NotNull
    public final List<c60.c> a(@Nullable JSONArray jSONArray, @NotNull Map<String, c60.d> map, @NotNull List<c60.e> list, @Nullable JSONObject jSONObject) {
        String string;
        String strA;
        char c;
        int iIntValue;
        Integer numH;
        EmptyList emptyList;
        EmptyList emptyList2;
        Object next;
        c60.f fVar;
        List<c60.f> listF;
        Object next2;
        String strB;
        String strB2;
        String str;
        boolean zB;
        ISurgeon iSurgeon;
        JSONObject jSONObject2;
        String string2;
        Integer numH2;
        int iIntValue2;
        int i;
        JSONObject jSONObject3;
        ISurgeon iSurgeon2;
        c60.c.a aVar;
        JSONObject jSONObject4;
        ISurgeon iSurgeon3;
        String string3;
        int iIntValue3;
        c60.c.b bVar;
        Integer numH3;
        ISurgeon iSurgeon4;
        Iterator it;
        Object next3;
        c60.f fVar2;
        String strG;
        JSONArray jSONArray2 = jSONArray;
        Map<String, c60.d> map2 = map;
        list = list;
        int i2 = 3;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-691952001")) {
            return (List) iSurgeon5.surgeon$dispatch("-691952001", new Object[]{this, jSONArray2, map2, list, jSONObject});
        }
        i.f(map2, "paths");
        i.f(list, "properties");
        if (jSONArray2 == null || jSONArray2.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        int size = jSONArray2.size();
        int i3 = 0;
        while (i3 < size) {
            JSONObject jSONObject5 = jSONArray2.getJSONObject(i3);
            if (jSONObject5 != null && (string = jSONObject5.getString("skuId")) != null) {
                c60.d dVar = map2.get(string);
                if (dVar == null || (strA = dVar.a()) == null) {
                    strA = InitSecurityBridge.BLANK_STRING;
                }
                String str2 = strA;
                if (dVar != null) {
                    iIntValue = dVar.c();
                    c = 2;
                } else {
                    c = 2;
                    String string4 = jSONObject5.getString("skuStock");
                    iIntValue = (string4 == null || (numH = s.h(string4)) == null) ? 0 : numH.intValue();
                }
                ISurgeon iSurgeon6 = $surgeonFlag;
                String strG2 = null;
                if (InstrumentAPI.support(iSurgeon6, "972099977")) {
                    Object[] objArr = new Object[i2];
                    objArr[0] = this;
                    objArr[1] = str2;
                    objArr[c] = list;
                    emptyList = (List) iSurgeon6.surgeon$dispatch("972099977", objArr);
                } else {
                    if (str2.length() == 0 || list.isEmpty()) {
                        emptyList = EmptyList.INSTANCE;
                    } else {
                        int i4 = 0;
                        List listM = w.M(str2, new String[]{","}, 0, 6);
                        EmptyList arrayList2 = new ArrayList();
                        Iterator it2 = listM.iterator();
                        while (it2.hasNext()) {
                            it2 = it2;
                            List listM2 = w.M((String) it2.next(), new String[]{":"}, i4, 6);
                            if (listM2.size() >= 2) {
                                String str3 = (String) listM2.get(i4);
                                String str4 = (String) listM2.get(1);
                                Iterator<T> it3 = list.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it3.next();
                                } while (!i.a(((c60.e) next).j(), str3));
                                c60.e eVar = (c60.e) next;
                                if (eVar == null || (listF = eVar.f()) == null) {
                                    fVar = null;
                                } else {
                                    Iterator<T> it4 = listF.iterator();
                                    do {
                                        if (!it4.hasNext()) {
                                            next2 = null;
                                            break;
                                        }
                                        next2 = it4.next();
                                    } while (!i.a(((c60.f) next2).k(), str4));
                                    fVar = (c60.f) next2;
                                }
                                if (fVar != null) {
                                    arrayList2.add(fVar);
                                } else {
                                    arrayList2.add(new c60.f(str4, str3, InitSecurityBridge.BLANK_STRING, null, null, null, false, null, null, null, null, 32760));
                                }
                                i4 = 0;
                            }
                        }
                        emptyList2 = arrayList2;
                    }
                    strB = b(jSONObject5.getJSONObject("actPrice"));
                    strB2 = b(jSONObject5.getJSONObject("skuAmount"));
                    if (strB == null) {
                        str = strB2;
                    } else {
                        str = strB;
                    }
                    if (dVar != null) {
                        zB = dVar.b();
                    } else {
                        String string5 = jSONObject5.getString("salable");
                        zB = string5 != null ? iIntValue > 0 : !(!string5.equals("true") || iIntValue <= 0);
                    }
                    iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1436289800")) {
                        iIntValue2 = ((Integer) iSurgeon.surgeon$dispatch("-1436289800", new Object[]{this, jSONObject, string})).intValue();
                    } else {
                        if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject(string)) == null || (string2 = jSONObject2.getString("maxBuyCount")) == null || (numH2 = s.h(string2)) == null) {
                            i = 0;
                        } else {
                            iIntValue2 = numH2.intValue();
                        }
                        jSONObject3 = jSONObject5.getJSONObject("limitBuyInfo");
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1504635619")) {
                            aVar = (c60.c.a) iSurgeon2.surgeon$dispatch("-1504635619", new Object[]{this, jSONObject3});
                        } else if (jSONObject3 == null) {
                            aVar = null;
                        } else {
                            aVar = new c60.c.a(jSONObject3.getInteger("limitBuyCount"), jSONObject3.getString("limitBuyTips"), jSONObject3.getString("skuId"));
                        }
                        jSONObject4 = jSONObject5.getJSONObject("skuDailyAmount");
                        iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1952796185")) {
                            bVar = (c60.c.b) iSurgeon3.surgeon$dispatch("-1952796185", new Object[]{this, jSONObject4});
                        } else if (jSONObject4 == null) {
                            bVar = null;
                        } else {
                            String string6 = jSONObject4.getString("currency");
                            String string7 = jSONObject4.getString("formatedAmount");
                            string3 = jSONObject4.getString("value");
                            if (string3 != null || (numH3 = s.h(string3)) == null) {
                                iIntValue3 = 0;
                            } else {
                                iIntValue3 = numH3.intValue();
                            }
                            bVar = new c60.c.b(string6, string7, iIntValue3);
                        }
                        String string8 = jSONObject5.getString("skuAttr");
                        String strB3 = b(jSONObject5.getJSONObject("skuBulkAmount"));
                        iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1709136133")) {
                            strG2 = (String) iSurgeon4.surgeon$dispatch("1709136133", new Object[]{this, emptyList2});
                        } else {
                            it = ((Iterable) emptyList2).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it.next();
                                strG = ((c60.f) next3).g();
                                if (strG == null && strG.length() != 0) {
                                    break;
                                }
                            }
                            fVar2 = (c60.f) next3;
                            if (fVar2 != null) {
                                strG2 = fVar2.g();
                            }
                        }
                        arrayList.add(new c60.c(string, str2, string8, str, strB2, strB, strB3, iIntValue, strG2, emptyList2, zB, jSONObject5.getString("freightCommitDay"), i, aVar, jSONObject5.getString("skuExtraTips"), jSONObject5.getString("freightExt"), jSONObject5.getString("stockExtraInfo"), bVar));
                    }
                    i = iIntValue2;
                    jSONObject3 = jSONObject5.getJSONObject("limitBuyInfo");
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1504635619")) {
                        aVar = (c60.c.a) iSurgeon2.surgeon$dispatch("-1504635619", new Object[]{this, jSONObject3});
                    } else if (jSONObject3 == null) {
                        aVar = null;
                    } else {
                        aVar = new c60.c.a(jSONObject3.getInteger("limitBuyCount"), jSONObject3.getString("limitBuyTips"), jSONObject3.getString("skuId"));
                    }
                    jSONObject4 = jSONObject5.getJSONObject("skuDailyAmount");
                    iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1952796185")) {
                        bVar = (c60.c.b) iSurgeon3.surgeon$dispatch("-1952796185", new Object[]{this, jSONObject4});
                    } else if (jSONObject4 == null) {
                        bVar = null;
                    } else {
                        String string9 = jSONObject4.getString("currency");
                        String string10 = jSONObject4.getString("formatedAmount");
                        string3 = jSONObject4.getString("value");
                        if (string3 != null) {
                            iIntValue3 = 0;
                        } else {
                            iIntValue3 = 0;
                        }
                        bVar = new c60.c.b(string9, string10, iIntValue3);
                    }
                    String string11 = jSONObject5.getString("skuAttr");
                    String strB4 = b(jSONObject5.getJSONObject("skuBulkAmount"));
                    iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1709136133")) {
                        strG2 = (String) iSurgeon4.surgeon$dispatch("1709136133", new Object[]{this, emptyList2});
                    } else {
                        it = ((Iterable) emptyList2).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it.next();
                            strG = ((c60.f) next3).g();
                            if (strG == null) {
                            }
                        }
                        fVar2 = (c60.f) next3;
                        if (fVar2 != null) {
                            strG2 = fVar2.g();
                        }
                    }
                    arrayList.add(new c60.c(string, str2, string11, str, strB2, strB, strB4, iIntValue, strG2, emptyList2, zB, jSONObject5.getString("freightCommitDay"), i, aVar, jSONObject5.getString("skuExtraTips"), jSONObject5.getString("freightExt"), jSONObject5.getString("stockExtraInfo"), bVar));
                }
                emptyList2 = emptyList;
                strB = b(jSONObject5.getJSONObject("actPrice"));
                strB2 = b(jSONObject5.getJSONObject("skuAmount"));
                if (strB == null) {
                    str = strB2;
                } else {
                    str = strB;
                }
                if (dVar != null) {
                    zB = dVar.b();
                } else {
                    String string12 = jSONObject5.getString("salable");
                    if (string12 != null) {
                    }
                }
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1436289800")) {
                    iIntValue2 = ((Integer) iSurgeon.surgeon$dispatch("-1436289800", new Object[]{this, jSONObject, string})).intValue();
                } else {
                    if (jSONObject == null) {
                        iIntValue2 = numH2.intValue();
                    }
                    i = 0;
                    jSONObject3 = jSONObject5.getJSONObject("limitBuyInfo");
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1504635619")) {
                        aVar = (c60.c.a) iSurgeon2.surgeon$dispatch("-1504635619", new Object[]{this, jSONObject3});
                    } else if (jSONObject3 == null) {
                        aVar = null;
                    } else {
                        aVar = new c60.c.a(jSONObject3.getInteger("limitBuyCount"), jSONObject3.getString("limitBuyTips"), jSONObject3.getString("skuId"));
                    }
                    jSONObject4 = jSONObject5.getJSONObject("skuDailyAmount");
                    iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1952796185")) {
                        bVar = (c60.c.b) iSurgeon3.surgeon$dispatch("-1952796185", new Object[]{this, jSONObject4});
                    } else if (jSONObject4 == null) {
                        bVar = null;
                    } else {
                        String string13 = jSONObject4.getString("currency");
                        String string14 = jSONObject4.getString("formatedAmount");
                        string3 = jSONObject4.getString("value");
                        if (string3 != null) {
                            iIntValue3 = 0;
                        } else {
                            iIntValue3 = 0;
                        }
                        bVar = new c60.c.b(string13, string14, iIntValue3);
                    }
                    String string15 = jSONObject5.getString("skuAttr");
                    String strB5 = b(jSONObject5.getJSONObject("skuBulkAmount"));
                    iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1709136133")) {
                        strG2 = (String) iSurgeon4.surgeon$dispatch("1709136133", new Object[]{this, emptyList2});
                    } else {
                        it = ((Iterable) emptyList2).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it.next();
                            strG = ((c60.f) next3).g();
                            if (strG == null) {
                            }
                        }
                        fVar2 = (c60.f) next3;
                        if (fVar2 != null) {
                            strG2 = fVar2.g();
                        }
                    }
                    arrayList.add(new c60.c(string, str2, string15, str, strB2, strB, strB5, iIntValue, strG2, emptyList2, zB, jSONObject5.getString("freightCommitDay"), i, aVar, jSONObject5.getString("skuExtraTips"), jSONObject5.getString("freightExt"), jSONObject5.getString("stockExtraInfo"), bVar));
                }
                i = iIntValue2;
                jSONObject3 = jSONObject5.getJSONObject("limitBuyInfo");
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1504635619")) {
                    aVar = (c60.c.a) iSurgeon2.surgeon$dispatch("-1504635619", new Object[]{this, jSONObject3});
                } else if (jSONObject3 == null) {
                    aVar = null;
                } else {
                    aVar = new c60.c.a(jSONObject3.getInteger("limitBuyCount"), jSONObject3.getString("limitBuyTips"), jSONObject3.getString("skuId"));
                }
                jSONObject4 = jSONObject5.getJSONObject("skuDailyAmount");
                iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1952796185")) {
                    bVar = (c60.c.b) iSurgeon3.surgeon$dispatch("-1952796185", new Object[]{this, jSONObject4});
                } else if (jSONObject4 == null) {
                    bVar = null;
                } else {
                    String string16 = jSONObject4.getString("currency");
                    String string17 = jSONObject4.getString("formatedAmount");
                    string3 = jSONObject4.getString("value");
                    if (string3 != null) {
                        iIntValue3 = 0;
                    } else {
                        iIntValue3 = 0;
                    }
                    bVar = new c60.c.b(string16, string17, iIntValue3);
                }
                String string18 = jSONObject5.getString("skuAttr");
                String strB6 = b(jSONObject5.getJSONObject("skuBulkAmount"));
                iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1709136133")) {
                    strG2 = (String) iSurgeon4.surgeon$dispatch("1709136133", new Object[]{this, emptyList2});
                } else {
                    it = ((Iterable) emptyList2).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it.next();
                        strG = ((c60.f) next3).g();
                        if (strG == null) {
                        }
                    }
                    fVar2 = (c60.f) next3;
                    if (fVar2 != null) {
                        strG2 = fVar2.g();
                    }
                }
                arrayList.add(new c60.c(string, str2, string18, str, strB2, strB, strB6, iIntValue, strG2, emptyList2, zB, jSONObject5.getString("freightCommitDay"), i, aVar, jSONObject5.getString("skuExtraTips"), jSONObject5.getString("freightExt"), jSONObject5.getString("stockExtraInfo"), bVar));
            }
            i3++;
            jSONArray2 = jSONArray;
            map2 = map;
            list = list;
            i2 = 3;
        }
        return arrayList;
    }

    public final String b(JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524817833")) {
            return (String) iSurgeon.surgeon$dispatch("1524817833", new Object[]{this, jSONObject});
        }
        if (jSONObject != null && (string = jSONObject.getString("displayAmount")) != null) {
            return string;
        }
        if (jSONObject != null) {
            return jSONObject.getString("value");
        }
        return null;
    }

    @Nullable
    public final JSONArray c(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "421392443")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("421392443", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            return jSONObject.getJSONArray("priceList");
        }
        return null;
    }

    @NotNull
    public final Map<String, JSONObject> d(@Nullable JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950479548")) {
            return (Map) iSurgeon.surgeon$dispatch("1950479548", new Object[]{this, jSONObject});
        }
        JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("priceList") : null;
        if (jSONArray == null) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (jSONObject2 != null && (string = jSONObject2.getString("skuId")) != null) {
                linkedHashMap.put(string, jSONObject2);
            }
        }
        return linkedHashMap;
    }

    public final List<c60.e.a> e(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "669281396")) {
            return (List) iSurgeon.surgeon$dispatch("669281396", new Object[]{this, jSONArray});
        }
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject != null) {
                arrayList.add(new c60.e.a(jSONObject.getString("name"), jSONObject.getString("value")));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @NotNull
    public final Set<String> f(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087292007")) {
            return (Set) iSurgeon.surgeon$dispatch("1087292007", new Object[]{this, jSONObject});
        }
        JSONArray jSONArray = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("skuHotInfo")) == null) ? null : jSONObject2.getJSONArray("showHotPropertyValueIds");
        if (jSONArray == null) {
            return EmptySet.INSTANCE;
        }
        IntRange intRangeE = h.e(0, jSONArray.size());
        ArrayList arrayList = new ArrayList();
        d0 it = intRangeE.iterator();
        while (it.hasNext()) {
            Object obj = jSONArray.get(it.c());
            String string = obj != null ? obj.toString() : null;
            if (string != null) {
                arrayList.add(string);
            }
        }
        return y.m0(arrayList);
    }

    @NotNull
    public final Map<String, c60.d> g(@Nullable JSONObject jSONObject) {
        String string;
        Integer numH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065830592")) {
            return (Map) iSurgeon.surgeon$dispatch("1065830592", new Object[]{this, jSONObject});
        }
        JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("skuPathList") : null;
        if (jSONArray == null) {
            return i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (jSONObject2 != null && (string = jSONObject2.getString("skuId")) != null) {
                String string2 = jSONObject2.getString("path");
                if (string2 == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
                String strP = t.p(string2, ";", ",");
                boolean zA = i.a(jSONObject2.getString("salable"), "true");
                String string3 = jSONObject2.getString("skuStock");
                linkedHashMap.put(string, new c60.d(string, (string3 == null || (numH = s.h(string3)) == null) ? 0 : numH.intValue(), strP, zA));
            }
        }
        return linkedHashMap;
    }

    @Nullable
    public final JSONObject h(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1453652492")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1453652492", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            return jSONObject.getJSONObject("skuPriceMap");
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    @NotNull
    public final List i(@Nullable String str, @NotNull Set set, @Nullable JSONArray jSONArray) {
        String string;
        char c;
        EmptyList emptyList;
        String string2;
        String str2;
        Object obj;
        List list;
        ArrayList arrayList;
        JSONArray array;
        c60.e.b bVar;
        Set set2 = set;
        JSONArray jSONArray2 = jSONArray;
        char c2 = 2;
        char c3 = 0;
        char c4 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289693270")) {
            return (List) iSurgeon.surgeon$dispatch("-1289693270", new Object[]{this, jSONArray2, set2, str});
        }
        i.f(set2, "hotValueIds");
        if (jSONArray2 == null || jSONArray2.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = jSONArray2.size();
        int i = 0;
        while (i < size) {
            JSONObject jSONObject = jSONArray2.getJSONObject(i);
            if (jSONObject != null && (string = jSONObject.getString("skuPropertyId")) != null) {
                JSONArray jSONArray3 = jSONObject.getJSONArray("skuPropertyValues");
                ISurgeon iSurgeon2 = $surgeonFlag;
                c60.e.b bVar2 = null;
                if (InstrumentAPI.support(iSurgeon2, "-1370718847")) {
                    Object[] objArr = new Object[5];
                    objArr[c3] = this;
                    objArr[c4] = jSONArray3;
                    objArr[c2] = string;
                    objArr[3] = set2;
                    objArr[4] = str;
                    emptyList = (List) iSurgeon2.surgeon$dispatch("-1370718847", objArr);
                    c = 1;
                } else if (jSONArray3 == null || jSONArray3.isEmpty()) {
                    c = 1;
                    emptyList = EmptyList.INSTANCE;
                } else {
                    EmptyList arrayList3 = new ArrayList();
                    int size2 = jSONArray3.size();
                    int i2 = 0;
                    c = 1;
                    while (i2 < size2) {
                        JSONObject jSONObject2 = jSONArray3.getJSONObject(i2);
                        if (jSONObject2 != null && (string2 = jSONObject2.getString("propertyValueId")) != null) {
                            boolean z = set2.contains(string2) || i.a(jSONObject2.getString("showHot"), "true");
                            String string3 = jSONObject2.getString("definitionName");
                            if (string3 == null) {
                                string3 = jSONObject2.getString("name");
                                if (string3 == null && (string3 = jSONObject2.getString("propertyValueDisplayName")) == null) {
                                    string3 = jSONObject2.getString("propertyValueName");
                                }
                            } else {
                                if (w.E(string3)) {
                                    string3 = null;
                                }
                                if (string3 == null) {
                                    string3 = jSONObject2.getString("name");
                                    if (string3 == null) {
                                        string3 = jSONObject2.getString("propertyValueName");
                                    }
                                }
                            }
                            if (string3 == null) {
                                string3 = InitSecurityBridge.BLANK_STRING;
                            }
                            String str3 = string3;
                            String string4 = jSONObject2.getString("imagePath");
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1809925733")) {
                                str2 = string2;
                                list = (List) iSurgeon3.surgeon$dispatch("1809925733", new Object[]{this, jSONObject2});
                            } else {
                                str2 = string2;
                                try {
                                    Object obj2 = jSONObject2.get("images");
                                    if (obj2 == null) {
                                        list = EmptyList.INSTANCE;
                                    } else {
                                        if (obj2 instanceof JSONArray) {
                                            IntRange intRangeE = h.e(0, ((JSONArray) obj2).size());
                                            arrayList = new ArrayList();
                                            Iterator it = intRangeE.iterator();
                                            while (it.hasNext()) {
                                                Iterator it2 = it;
                                                String string5 = ((JSONArray) obj2).getString(((d0) it).c());
                                                if (string5 != null) {
                                                    arrayList.add(string5);
                                                }
                                                it = it2;
                                            }
                                        } else if (!(obj2 instanceof String) || (array = JSON.parseArray((String) obj2)) == null) {
                                            arrayList = EmptyList.INSTANCE;
                                        } else {
                                            IntRange intRangeE2 = h.e(0, array.size());
                                            arrayList = new ArrayList();
                                            d0 it3 = intRangeE2.iterator();
                                            while (it3.hasNext()) {
                                                String string6 = array.getString(it3.c());
                                                if (string6 != null) {
                                                    arrayList.add(string6);
                                                }
                                            }
                                        }
                                        obj = Result.constructor-impl(arrayList);
                                        EmptyList emptyList2 = EmptyList.INSTANCE;
                                        if (Result.isFailure-impl(obj)) {
                                            obj = emptyList2;
                                        }
                                        list = (List) obj;
                                    }
                                } catch (Throwable th) {
                                    obj = Result.constructor-impl(kotlin.g.a(th));
                                }
                            }
                            String str4 = string;
                            string = str4;
                            arrayList3.add(new c60.f(str2, str4, str3, string4, list, jSONObject2.getString("skuColor"), z, z ? str : null, e(jSONObject2.getJSONArray("propertySizeChartInfo")), null, null, 24768));
                        }
                        i2++;
                        jSONArray3 = jSONArray3;
                        size2 = size2;
                        set2 = set;
                    }
                    emptyList = arrayList3;
                }
                String string7 = jSONObject.getString("skuPropertyName");
                boolean zA = i.a(jSONObject.getString("showTypeColor"), "true");
                boolean zA2 = i.a(jSONObject.getString("hasSkuImage"), "true");
                String string8 = jSONObject.getString("sizeChartUrl");
                JSONObject jSONObject3 = jSONObject.getJSONObject("sizeInfo");
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1340912152")) {
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = this;
                    objArr2[c] = jSONObject3;
                    bVar2 = (c60.e.b) iSurgeon4.surgeon$dispatch("1340912152", objArr2);
                } else {
                    if (jSONObject3 != null) {
                        bVar = new c60.e.b(jSONObject3.getString("title"), jSONObject3.getString(DialogData.ActionBtn.ACTION_URL), jSONObject3.getString(AEDetailRichTextBannerItem.TYPE_ICON), jSONObject3.getBooleanValue("hasSizeInfo"));
                    }
                    arrayList2.add(new c60.e(string, string7, emptyList, zA, zA2, true, string8, bVar, jSONObject.getJSONArray("countryList"), jSONObject.getString("defaultCountry"), jSONObject.getString("skuSizePanelTitle"), jSONObject.getString("skuSizePanelButtonText"), jSONObject.getString("propertySizeChartInfoTitle"), e(jSONObject.getJSONArray("propertySizeChartInfoForWigs"))));
                }
                bVar = bVar2;
                arrayList2.add(new c60.e(string, string7, emptyList, zA, zA2, true, string8, bVar, jSONObject.getJSONArray("countryList"), jSONObject.getString("defaultCountry"), jSONObject.getString("skuSizePanelTitle"), jSONObject.getString("skuSizePanelButtonText"), jSONObject.getString("propertySizeChartInfoTitle"), e(jSONObject.getJSONArray("propertySizeChartInfoForWigs"))));
            }
            i++;
            set2 = set;
            jSONArray2 = jSONArray;
            c2 = 2;
            c3 = 0;
            c4 = 1;
        }
        return arrayList2;
    }

    @Nullable
    public final JSONObject j(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105520590")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2105520590", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            return jSONObject.getJSONObject("skuQuantityMap");
        }
        return null;
    }
}
