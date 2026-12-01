package com.aliexpress.android.aesearch.srp.page;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.y;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:101:0x022f  */
    /* JADX WARN: Code duplicated, block: B:107:0x023b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0255  */
    /* JADX WARN: Code duplicated, block: B:122:0x025a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0260 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0262  */
    /* JADX WARN: Code duplicated, block: B:141:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:154:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:158:0x0306 A[Catch: Exception -> 0x0312, TryCatch #2 {Exception -> 0x0312, blocks: (B:156:0x0300, B:158:0x0306, B:160:0x030c), top: B:206:0x0300 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x030c A[Catch: Exception -> 0x0312, TRY_LEAVE, TryCatch #2 {Exception -> 0x0312, blocks: (B:156:0x0300, B:158:0x0306, B:160:0x030c), top: B:206:0x0300 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x033c  */
    /* JADX WARN: Code duplicated, block: B:173:0x033f  */
    /* JADX WARN: Code duplicated, block: B:212:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x010a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0119  */
    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    /* JADX WARN: Code duplicated, block: B:55:0x0135  */
    /* JADX WARN: Code duplicated, block: B:57:0x013a  */
    /* JADX WARN: Code duplicated, block: B:58:0x013f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0156  */
    /* JADX WARN: Code duplicated, block: B:67:0x017d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0211  */
    /* JADX WARN: Code duplicated, block: B:96:0x0224  */
    @NotNull
    public final Map a(@NotNull SearchResultFragment searchResultFragment, @Nullable fy.a aVar, @NotNull LinkedHashMap linkedHashMap, @NotNull Map map, int i, boolean z, boolean z2) {
        char c;
        char c2;
        char c3;
        Map map2;
        ISurgeon iSurgeon;
        JSONObject jSONObject;
        String string;
        ISurgeon iSurgeon2;
        String string2;
        ISurgeon iSurgeon3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        ISurgeon iSurgeon4;
        boolean z3;
        boolean z4;
        String str8;
        String str9;
        ISurgeon iSurgeon5;
        String str10;
        String strValueOf;
        String str11;
        String str12;
        String strA;
        String str13;
        String appCurrencyCode;
        String str14;
        String str15;
        JSONObject jSONObjectE;
        JSONObject jSONObjectE2;
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1088061227")) {
            return (Map) iSurgeon6.surgeon$dispatch("-1088061227", new Object[]{this, searchResultFragment, aVar, linkedHashMap, map, Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        kotlin.jvm.internal.i.f(map, "pageArgs");
        JSONObject jSONObject2 = (aVar == null || (jSONObjectE2 = aVar.e()) == null) ? null : jSONObjectE2.getJSONObject("trace");
        String string3 = (aVar == null || (jSONObjectE = aVar.e()) == null) ? null : jSONObjectE.getString("totalNum");
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon7, "-245334418")) {
            c = '\b';
            JSONObject jSONObject3 = jSONObject2 != null ? jSONObject2.getJSONObject("page") : null;
            if (jSONObject3 == null) {
                map2 = new HashMap();
            } else {
                HashMap map3 = new HashMap();
                for (String str16 : jSONObject3.keySet()) {
                    kotlin.jvm.internal.i.e(str16, "key");
                    String string4 = jSONObject3.getString(str16);
                    map3.put(str16, string4 == null ? InitSecurityBridge.BLANK_STRING : string4);
                }
                c2 = 4;
                c3 = 1;
                map2 = map3;
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-385975822")) {
                Object[] objArr = new Object[3];
                objArr[0] = this;
                objArr[c3] = jSONObject2;
                objArr[2] = map2;
                iSurgeon.surgeon$dispatch("-385975822", objArr);
            } else {
                if (jSONObject2 != null) {
                    jSONObject = jSONObject2.getJSONObject("customPage");
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    for (String str17 : jSONObject.keySet()) {
                        kotlin.jvm.internal.i.e(str17, "key");
                        string = jSONObject.getString(str17);
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        map2.put(str17, string);
                    }
                }
            }
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "809092914")) {
                Object[] objArr2 = new Object[3];
                objArr2[0] = this;
                objArr2[c3] = jSONObject2;
                objArr2[2] = map2;
                iSurgeon2.surgeon$dispatch("809092914", objArr2);
            } else {
                if (jSONObject2 != null) {
                    string2 = jSONObject2.getString("utLogMap");
                } else {
                    string2 = null;
                }
                if (string2 != null && !w.E(string2)) {
                    map2.put("utLogMap", string2);
                }
            }
            iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1199653979")) {
                Integer numValueOf = Integer.valueOf(i);
                Boolean boolValueOf = Boolean.valueOf(z);
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                Object[] objArr3 = new Object[9];
                objArr3[0] = this;
                objArr3[c3] = map2;
                objArr3[2] = searchResultFragment;
                objArr3[3] = linkedHashMap;
                objArr3[c2] = map;
                objArr3[5] = numValueOf;
                objArr3[6] = boolValueOf;
                objArr3[7] = string3;
                objArr3[c] = boolValueOf2;
                iSurgeon3.surgeon$dispatch("-1199653979", objArr3);
            } else {
                str = (String) map.get("CAT_VISIT_FROM");
                if (str != null && !w.E(str)) {
                    map2.put("visit_from", str);
                }
                if (!kotlin.jvm.internal.i.a(searchResultFragment.getPage(), "StoreProductList") && (str15 = (String) linkedHashMap.get("cid")) != null && !w.E(str15)) {
                    map2.put("categoryId", str15);
                }
                str2 = (String) map.get("CAT_TAG_ID");
                if (str2 != null && !w.E(str2)) {
                    map2.put("datagid", str2);
                }
                str3 = (String) map.get("CAT_TAG_REQ_ID");
                if (str3 != null && !w.E(str3)) {
                    map2.put("darid", str3);
                }
                str4 = (String) linkedHashMap.get("cid");
                str5 = (String) linkedHashMap.get("q");
                str6 = (String) linkedHashMap.get("attr");
                str7 = (String) map.get("CAT_BRAND_ID");
                iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1963237854")) {
                    Object[] objArr4 = new Object[5];
                    objArr4[0] = this;
                    objArr4[c3] = str4;
                    objArr4[2] = str5;
                    objArr4[3] = str6;
                    objArr4[c2] = str7;
                    str8 = (String) iSurgeon4.surgeon$dispatch("-1963237854", objArr4);
                } else {
                    if (str4 != null || w.E(str4)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (str5 != null || w.E(str5)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z5 = (str6 == null && !w.E(str6)) || !(str7 == null || w.E(str7));
                    if (z4) {
                        if (z3) {
                            str8 = "ProductList";
                        } else {
                            str8 = "Category";
                        }
                    } else if (z3 || z5) {
                        str8 = "Product&Category_List";
                    } else {
                        str8 = "ProductList";
                    }
                }
                map2.put("pageType", str8);
                if (z2 && (str14 = (String) map.get("KEYWORD_SHADING")) != null && !w.E(str14)) {
                    map2.put("shading", t.p(str14, ",", "|-f-|"));
                }
                if (str5 != null && !w.E(str5)) {
                    map2.put("keyWord", t.p(str5, ",", "|-f-|"));
                }
                str9 = (String) linkedHashMap.get("S1");
                if (str9 == null) {
                    str9 = InitSecurityBridge.BLANK_STRING;
                }
                map2.put("sort_by", str9);
                if (str7 != null && !w.E(str7)) {
                    map2.put("brandId", str7);
                    map2.put("isBrandWall", "y");
                }
                iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "948258000")) {
                    Object[] objArr5 = new Object[2];
                    objArr5[0] = this;
                    objArr5[c3] = linkedHashMap;
                    str10 = (String) iSurgeon5.surgeon$dispatch("948258000", objArr5);
                } else if (kotlin.jvm.internal.i.a((String) linkedHashMap.get("style"), PhotoPickerActivity.PHOTO_PICKER_LIST)) {
                    str10 = "small";
                } else {
                    str10 = "medium";
                }
                map2.put("view", str10);
                try {
                    bb0.b bVarJ = bb0.b.j();
                    appCurrencyCode = bVarJ != null ? bVarJ.getAppCurrencyCode() : null;
                    if (appCurrencyCode != null) {
                        map2.put("currency", appCurrencyCode);
                    }
                } catch (Exception unused) {
                }
                try {
                    strA = sc.c.a();
                    if (strA != null && (str13 = (String) y.I(w.M(strA, new String[]{"_"}, 0, 6))) != null && !w.E(str13)) {
                        map2.put("site", str13);
                    }
                } catch (Exception unused2) {
                }
                if (i == 0) {
                    strValueOf = "1";
                } else {
                    strValueOf = String.valueOf(i);
                }
                map2.put("pageIndex", strValueOf);
                str11 = (String) map.get("focusType");
                if (str11 != null && !w.E(str11)) {
                    map2.put("focusType", str11);
                }
                if (string3 != null && !w.E(string3)) {
                    map2.put("count", string3);
                }
                try {
                    map2.putAll(linkedHashMap);
                } catch (Exception unused3) {
                }
                str12 = (String) linkedHashMap.get("selectedSwitches");
                if (str12 != null && !w.E(str12)) {
                    map2.put("id", str12);
                }
                if (!z && !map2.containsKey("spm-cnt")) {
                    try {
                        String strC = searchResultFragment.getSpmTracker().c();
                        kotlin.jvm.internal.i.e(strC, "pageTrack.spmTracker.spmCnt");
                        map2.put("spm-cnt", strC);
                        map2.put("spm-url", strC);
                    } catch (Exception unused4) {
                    }
                }
            }
            map2.put("harnessSearch", "true");
            return map2;
        }
        c = '\b';
        map2 = (Map) iSurgeon7.surgeon$dispatch("-245334418", new Object[]{this, jSONObject2});
        c2 = 4;
        c3 = 1;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-385975822")) {
            Object[] objArr6 = new Object[3];
            objArr6[0] = this;
            objArr6[c3] = jSONObject2;
            objArr6[2] = map2;
            iSurgeon.surgeon$dispatch("-385975822", objArr6);
        } else {
            if (jSONObject2 != null) {
                jSONObject = jSONObject2.getJSONObject("customPage");
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                while (r9.hasNext()) {
                    kotlin.jvm.internal.i.e(str17, "key");
                    string = jSONObject.getString(str17);
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    map2.put(str17, string);
                }
            }
        }
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "809092914")) {
            Object[] objArr7 = new Object[3];
            objArr7[0] = this;
            objArr7[c3] = jSONObject2;
            objArr7[2] = map2;
            iSurgeon2.surgeon$dispatch("809092914", objArr7);
        } else {
            if (jSONObject2 != null) {
                string2 = jSONObject2.getString("utLogMap");
            } else {
                string2 = null;
            }
            if (string2 != null) {
                map2.put("utLogMap", string2);
            }
        }
        iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1199653979")) {
            Integer numValueOf2 = Integer.valueOf(i);
            Boolean boolValueOf3 = Boolean.valueOf(z);
            Boolean boolValueOf4 = Boolean.valueOf(z2);
            Object[] objArr8 = new Object[9];
            objArr8[0] = this;
            objArr8[c3] = map2;
            objArr8[2] = searchResultFragment;
            objArr8[3] = linkedHashMap;
            objArr8[c2] = map;
            objArr8[5] = numValueOf2;
            objArr8[6] = boolValueOf3;
            objArr8[7] = string3;
            objArr8[c] = boolValueOf4;
            iSurgeon3.surgeon$dispatch("-1199653979", objArr8);
        } else {
            str = (String) map.get("CAT_VISIT_FROM");
            if (str != null) {
                map2.put("visit_from", str);
            }
            if (!kotlin.jvm.internal.i.a(searchResultFragment.getPage(), "StoreProductList")) {
                map2.put("categoryId", str15);
            }
            str2 = (String) map.get("CAT_TAG_ID");
            if (str2 != null) {
                map2.put("datagid", str2);
            }
            str3 = (String) map.get("CAT_TAG_REQ_ID");
            if (str3 != null) {
                map2.put("darid", str3);
            }
            str4 = (String) linkedHashMap.get("cid");
            str5 = (String) linkedHashMap.get("q");
            str6 = (String) linkedHashMap.get("attr");
            str7 = (String) map.get("CAT_BRAND_ID");
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1963237854")) {
                Object[] objArr9 = new Object[5];
                objArr9[0] = this;
                objArr9[c3] = str4;
                objArr9[2] = str5;
                objArr9[3] = str6;
                objArr9[c2] = str7;
                str8 = (String) iSurgeon4.surgeon$dispatch("-1963237854", objArr9);
            } else {
                if (str4 != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (str5 != null) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (str6 == null) {
                }
                if (z4) {
                    if (z3) {
                    }
                    str8 = "Product&Category_List";
                } else if (z3) {
                    str8 = "Category";
                } else {
                    str8 = "ProductList";
                }
            }
            map2.put("pageType", str8);
            if (z2) {
                map2.put("shading", t.p(str14, ",", "|-f-|"));
            }
            if (str5 != null) {
                map2.put("keyWord", t.p(str5, ",", "|-f-|"));
            }
            str9 = (String) linkedHashMap.get("S1");
            if (str9 == null) {
                str9 = InitSecurityBridge.BLANK_STRING;
            }
            map2.put("sort_by", str9);
            if (str7 != null) {
                map2.put("brandId", str7);
                map2.put("isBrandWall", "y");
            }
            iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "948258000")) {
                Object[] objArr10 = new Object[2];
                objArr10[0] = this;
                objArr10[c3] = linkedHashMap;
                str10 = (String) iSurgeon5.surgeon$dispatch("948258000", objArr10);
            } else if (kotlin.jvm.internal.i.a((String) linkedHashMap.get("style"), PhotoPickerActivity.PHOTO_PICKER_LIST)) {
                str10 = "small";
            } else {
                str10 = "medium";
            }
            map2.put("view", str10);
            bb0.b bVarJ2 = bb0.b.j();
            if (bVarJ2 != null) {
            }
            if (appCurrencyCode != null) {
                map2.put("currency", appCurrencyCode);
            }
            strA = sc.c.a();
            if (strA != null) {
                map2.put("site", str13);
            }
            if (i == 0) {
                strValueOf = "1";
            } else {
                strValueOf = String.valueOf(i);
            }
            map2.put("pageIndex", strValueOf);
            str11 = (String) map.get("focusType");
            if (str11 != null) {
                map2.put("focusType", str11);
            }
            if (string3 != null) {
                map2.put("count", string3);
            }
            map2.putAll(linkedHashMap);
            str12 = (String) linkedHashMap.get("selectedSwitches");
            if (str12 != null) {
                map2.put("id", str12);
            }
            if (!z) {
                String strC2 = searchResultFragment.getSpmTracker().c();
                kotlin.jvm.internal.i.e(strC2, "pageTrack.spmTracker.spmCnt");
                map2.put("spm-cnt", strC2);
                map2.put("spm-url", strC2);
            }
        }
        map2.put("harnessSearch", "true");
        return map2;
    }
}
