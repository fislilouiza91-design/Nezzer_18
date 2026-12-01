package az;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.floor.product.d;
import com.aliexpress.android.aesearch.recommend.module.waterfall.parse.WaterfallFloorFactory;
import hz.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.o;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ux.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Set<String> a = o.A(new String[]{"layoutInfo", "mods"});

    public final wx.a a(String str, JSONObject jSONObject, fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026892061")) {
            return (wx.a) iSurgeon.surgeon$dispatch("2026892061", new Object[]{this, str, jSONObject, aVar});
        }
        try {
            wx.a aVarA = WaterfallFloorFactory.a.a(jSONObject, str);
            if (aVarA == null) {
                return null;
            }
            aVarA.F0(aVar);
            aVarA.C(jSONObject);
            return aVarA;
        } catch (Exception unused) {
            return null;
        }
    }

    public final fy.a b(JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516177141")) {
            return (fy.a) iSurgeon.surgeon$dispatch("1516177141", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject3 = new JSONObject();
        for (String str : jSONObject.keySet()) {
            if (!a.contains(str)) {
                jSONObject3.put(str, jSONObject.get(str));
            }
        }
        JSONObject jSONObject4 = jSONObject3.getJSONObject("modsStyle");
        if (jSONObject4 != null) {
            JSONObject jSONObject5 = jSONObject3.getJSONObject("pageInfo");
            if (jSONObject5 == null) {
                jSONObject5 = new JSONObject();
                jSONObject3.put("pageInfo", jSONObject5);
            }
            jSONObject5.put("modsStyle", jSONObject4);
        }
        fy.a aVar = new fy.a(jSONObject3, null, null, 30);
        JSONObject jSONObject6 = jSONObject3.getJSONObject("pageInfo");
        if (jSONObject6 != null && (jSONObject2 = jSONObject6.getJSONObject("antiAddiction")) != null) {
            boolean zA = i.a(jSONObject2.getString("anti_addiction"), "true");
            Integer integer = jSONObject2.getInteger("addiction_start_page");
            b.b(aVar, new ux.a(zA, integer != null ? integer.intValue() : 0));
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    @NotNull
    public final c c(@Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        EmptyList arrayList;
        JSONArray jSONArray;
        wx.a aVarA;
        JSONObject jSONObject3;
        ArrayList<String> arrayList2;
        JSONObject jSONObject4;
        JSONObject jSONObject5 = jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61477507")) {
            return (c) iSurgeon.surgeon$dispatch("61477507", new Object[]{this, jSONObject5});
        }
        if (jSONObject5 == null) {
            EmptyList emptyList = EmptyList.INSTANCE;
            return new c((List) emptyList, (List) emptyList, (fy.a) null, new hz.b(-1, "page is null"), false, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED);
        }
        if (jSONObject5.getJSONObject("categoryNav") == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1836427110")) {
                return (c) iSurgeon2.surgeon$dispatch("-1836427110", new Object[]{this, jSONObject5});
            }
            JSONArray jSONArray2 = jSONObject5.getJSONArray("justForYou");
            if (jSONArray2 == null) {
                jSONObject2 = null;
            } else {
                if (jSONArray2.isEmpty()) {
                    jSONArray2 = null;
                }
                if (jSONArray2 != null) {
                    jSONObject2 = jSONArray2.getJSONObject(0);
                } else {
                    jSONObject2 = null;
                }
            }
            if (jSONObject2 != null) {
                jSONObject5 = jSONObject2;
            }
            JSONObject jSONObject6 = jSONObject5.getJSONObject("mods");
            JSONObject jSONObject7 = jSONObject5.getJSONObject("layoutInfo");
            fy.a aVarB = b(jSONObject5);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1402402363")) {
                arrayList = (List) iSurgeon3.surgeon$dispatch("1402402363", new Object[]{this, jSONObject7, jSONObject6, aVarB});
            } else if (jSONObject7 == null || jSONObject6 == null || (jSONArray = jSONObject7.getJSONArray("listHeader")) == null) {
                arrayList = EmptyList.INSTANCE;
            } else {
                ArrayList<String> arrayList3 = new ArrayList();
                for (Object obj : jSONArray) {
                    String str = obj instanceof String ? (String) obj : null;
                    if (str != null) {
                        arrayList3.add(str);
                    }
                }
                arrayList = new ArrayList();
                for (String str2 : arrayList3) {
                    JSONObject jSONObject8 = jSONObject6.getJSONObject(str2);
                    if (jSONObject8 != null && (aVarA = a(str2, jSONObject8, aVarB)) != null) {
                        arrayList.add(aVarA);
                    }
                }
            }
            EmptyList emptyList2 = arrayList;
            List<wx.a> listD = d(jSONObject6, aVarB);
            return new c((List) listD, (List) emptyList2, aVarB, (listD.isEmpty() && emptyList2.isEmpty()) ? new hz.b(-2, "cells is empty") : null, false, jSONObject6 != null && jSONObject6.containsKey("marketingFloorChoice"), 16);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-15672626")) {
            return (c) iSurgeon4.surgeon$dispatch("-15672626", new Object[]{this, jSONObject5});
        }
        JSONObject jSONObject9 = jSONObject5.getJSONObject("categoryNav");
        JSONArray jSONArray3 = jSONObject5.getJSONArray("justForYou");
        if (jSONArray3 == null) {
            jSONObject3 = null;
        } else {
            if (jSONArray3.isEmpty()) {
                jSONArray3 = null;
            }
            if (jSONArray3 != null) {
                jSONObject3 = jSONArray3.getJSONObject(0);
            } else {
                jSONObject3 = null;
            }
        }
        JSONObject jSONObject10 = jSONObject9 != null ? jSONObject9.getJSONObject("layoutInfo") : null;
        if (jSONObject9 == null || jSONObject9.isEmpty() || jSONObject10 == null || jSONObject10.isEmpty()) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "80470646")) {
                return (c) iSurgeon5.surgeon$dispatch("80470646", new Object[]{this, jSONObject3});
            }
            fy.a aVarB2 = jSONObject3 != null ? b(jSONObject3) : null;
            List<wx.a> listD2 = d(jSONObject3 != null ? jSONObject3.getJSONObject("mods") : null, aVarB2);
            return new c((List) listD2, (List) EmptyList.INSTANCE, aVarB2, listD2.isEmpty() ? new hz.b(-2, "categoryNav fallback: cells is empty") : null, true, false, 16);
        }
        JSONArray jSONArray4 = jSONObject10.getJSONArray("floorList");
        if (jSONArray4 != null) {
            arrayList2 = new ArrayList();
            for (Object obj2 : jSONArray4) {
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                if (str3 != null) {
                    arrayList2.add(str3);
                }
            }
        } else {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            arrayList2 = EmptyList.INSTANCE;
        }
        JSONObject jSONObject11 = jSONObject9.getJSONObject("mods");
        JSONObject jSONObject12 = jSONObject3 != null ? jSONObject3.getJSONObject("mods") : null;
        fy.a aVarB3 = jSONObject3 != null ? b(jSONObject3) : null;
        ArrayList arrayList4 = new ArrayList();
        List<wx.a> list = EmptyList.INSTANCE;
        List<wx.a> listD3 = list;
        for (String str4 : arrayList2) {
            if (i.a(str4, "listItems")) {
                listD3 = d(jSONObject12, aVarB3);
            } else {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "1086136690")) {
                    iSurgeon6.surgeon$dispatch("1086136690", new Object[]{this, str4, jSONObject11, jSONObject12, aVarB3, arrayList4});
                } else {
                    if (jSONObject11 == null || (jSONObject4 = jSONObject11.getJSONObject(str4)) == null) {
                        jSONObject4 = jSONObject12 != null ? jSONObject12.getJSONObject(str4) : null;
                        if (jSONObject4 == null) {
                        }
                    }
                    wx.a aVarA2 = a(str4, jSONObject4, aVarB3);
                    if (aVarA2 != null) {
                        arrayList4.add(aVarA2);
                    }
                }
            }
        }
        return new c((List) listD3, (List) arrayList4, aVarB3, (listD3.isEmpty() && arrayList4.isEmpty()) ? new hz.b(-2, "cells is empty") : null, true, (jSONObject11 != null && jSONObject11.containsKey("marketingFloorChoice")) || (jSONObject12 != null && jSONObject12.containsKey("marketingFloorChoice")), 16);
    }

    public final List<wx.a> d(JSONObject jSONObject, fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-958690802")) {
            return (List) iSurgeon.surgeon$dispatch("-958690802", new Object[]{this, jSONObject, aVar});
        }
        if (jSONObject == null) {
            return EmptyList.INSTANCE;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("listItems");
        if (jSONArray == null) {
            return EmptyList.INSTANCE;
        }
        if (jSONArray.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(jSONArray.size());
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2 != null) {
                    d dVar = new d();
                    dVar.F0(aVar);
                    dVar.C(jSONObject2);
                    if (dVar.getTItemType().length() != 0) {
                        dVar.u1(i);
                        dVar.t1(i);
                        arrayList.add(dVar);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }
}
