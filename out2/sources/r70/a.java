package r70;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.util.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public final String a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1348607813")) {
            return (String) iSurgeon.surgeon$dispatch("1348607813", new Object[]{this, jSONObject});
        }
        if (jSONObject != null) {
            try {
                JSONObject jSONObject3 = jSONObject.getJSONObject("bottomBarExtraInfo");
                if (jSONObject3 == null || (jSONObject2 = jSONObject3.getJSONObject("cartLayer")) == null) {
                    string = null;
                } else {
                    string = jSONObject2.getString("textContent");
                }
                obj = Result.constructor-impl(string);
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            string = null;
            obj = Result.constructor-impl(string);
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:107:0x01da  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:112:0x0205  */
    /* JADX WARN: Code duplicated, block: B:115:0x0211  */
    /* JADX WARN: Code duplicated, block: B:133:0x0260  */
    /* JADX WARN: Code duplicated, block: B:136:0x026c  */
    /* JADX WARN: Code duplicated, block: B:151:0x029d  */
    /* JADX WARN: Code duplicated, block: B:153:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:157:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:160:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:166:0x02cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:171:0x02e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:172:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:174:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0159  */
    /* JADX WARN: Code duplicated, block: B:74:0x016c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0198  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01af  */
    @NotNull
    public final c b(@Nullable String str, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2, boolean z) {
        String string;
        char c;
        b aVar;
        JSONObject jSONObject3;
        Integer numH;
        ISurgeon iSurgeon;
        JSONArray jSONArray;
        List<String> listC;
        ArrayList arrayList;
        JSONArray array;
        boolean z2;
        JSONObject jSONObject4;
        ISurgeon iSurgeon2;
        ArrayList arrayList2;
        List listI0;
        List listI1;
        List list;
        String strA;
        String string2;
        String string3;
        String string4;
        StringBuilder sb;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        String string5;
        JSONObject jSONObject7;
        String string6;
        boolean zContains;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1908462323")) {
            return (c) iSurgeon3.surgeon$dispatch("-1908462323", new Object[]{this, jSONObject, jSONObject2, str, Boolean.valueOf(z)});
        }
        if (jSONObject == null) {
            return new c.C0191c(a(jSONObject2));
        }
        JSONObject jSONObject8 = jSONObject.getJSONObject("item");
        ISurgeon iSurgeon4 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon4, "-654331252");
        t tVar = t.a;
        c.a aVar2 = null;
        aVar2 = null;
        aVar2 = null;
        if (!zSupport) {
            if (jSONObject8 == null || (string = jSONObject8.getString("skuId")) == null || !string.equals(str)) {
                aVar = b.C0190b.a;
            } else {
                String string7 = jSONObject8.getString("quantity");
                int iIntValue = (string7 == null || (numH = s.h(string7)) == null) ? 0 : numH.intValue();
                JSONObject jSONObject9 = jSONObject8.getJSONObject("cart2PdpParams");
                String string8 = jSONObject9 != null ? jSONObject9.getString("pdpBusinessMode") : null;
                String string9 = jSONObject2 != null ? jSONObject2.getString("currentBusinessMode") : null;
                boolean zEquals = (string9 == null || string9.length() == 0 || string8 == null || string8.length() == 0) ? true : string9.equals(string8);
                Boolean bool = (jSONObject2 == null || (jSONObject3 = jSONObject2.getJSONObject("bottomBarExtraInfo")) == null) ? null : jSONObject3.getBoolean("closeFloatingCartButtonCustomized");
                boolean zBooleanValue = bool == null ? false : bool.booleanValue();
                boolean zK = tVar.k(jSONObject2);
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1686276296")) {
                    c = 2;
                    zEquals = ((Boolean) iSurgeon5.surgeon$dispatch("1686276296", new Object[]{this, Boolean.valueOf(zBooleanValue), Integer.valueOf(iIntValue), Boolean.valueOf(z), Boolean.valueOf(zK), Boolean.valueOf(zEquals)})).booleanValue();
                } else {
                    c = 2;
                    if (zBooleanValue || iIntValue <= 0 || !z || !zK) {
                        zEquals = false;
                    }
                }
                aVar = zEquals ? new b.a(iIntValue) : b.C0190b.a;
            }
            if (!tVar.g(jSONObject2)) {
                return new c.b(aVar);
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1033173659")) {
                Object[] objArr = new Object[4];
                objArr[0] = this;
                objArr[1] = jSONObject;
                objArr[c] = jSONObject2;
                objArr[3] = aVar;
                aVar2 = (c.a) iSurgeon.surgeon$dispatch("-1033173659", objArr);
            } else {
                jSONArray = jSONObject.getJSONArray("choicePdpPromotionViews");
                if (jSONArray != null && !jSONArray.isEmpty()) {
                    listC = tVar.c(jSONObject2);
                    arrayList = new ArrayList();
                    for (Object obj : jSONArray) {
                        if (obj instanceof JSONObject) {
                            jSONObject7 = (JSONObject) obj;
                        } else {
                            jSONObject7 = null;
                        }
                        if (jSONObject7 != null) {
                            string6 = jSONObject7.getString("promotionIdentity");
                            if (string6 == null) {
                                string6 = jSONObject7.getString("promotionId");
                            }
                            if (string6 == null && listC != null) {
                                zContains = listC.contains(string6);
                            } else {
                                zContains = false;
                            }
                        } else {
                            zContains = false;
                        }
                        if (zContains) {
                            arrayList.add(obj);
                        }
                    }
                    array = JSON.parseArray(JSON.toJSONString(arrayList));
                    if (array != null || array.isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        jSONObject4 = array.getJSONObject(0);
                        iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-236193718")) {
                            Object[] objArr2 = new Object[3];
                            objArr2[0] = this;
                            objArr2[1] = array;
                            objArr2[c] = jSONObject2;
                            list = (List) iSurgeon2.surgeon$dispatch("-236193718", objArr2);
                        } else {
                            arrayList2 = new ArrayList();
                            listI0 = y.i0(array);
                            if (listI0 != null) {
                                for (Object obj2 : listI0) {
                                    if (obj2 instanceof JSONObject) {
                                        JSONObject jSONObject10 = (JSONObject) obj2;
                                        string3 = jSONObject10.getString("promotionText");
                                        string4 = jSONObject10.getString("promotionIcon");
                                        sb = new StringBuilder();
                                        if (string4 != null && string4.length() != 0) {
                                            sb.append(string4);
                                        }
                                        if (string3 != null && string3.length() != 0) {
                                            sb.append(string3);
                                        }
                                        if (sb.length() > 0) {
                                            String string10 = sb.toString();
                                            i.e(string10, "builder.toString()");
                                            arrayList2.add(string10);
                                        }
                                    }
                                }
                            }
                            listI1 = y.i0(array);
                            if (listI1 != null) {
                                for (Object obj3 : listI1) {
                                    if (!(obj3 instanceof JSONObject) && (string2 = ((JSONObject) obj3).getString("promotionTip")) != null && string2.length() != 0) {
                                        arrayList2.add(string2);
                                    }
                                }
                            }
                            if (arrayList2.isEmpty() && (strA = a(jSONObject2)) != null) {
                                if (strA.length() <= 0) {
                                    strA = null;
                                }
                                if (strA != null) {
                                    arrayList2.add(strA);
                                }
                            }
                            list = arrayList2;
                        }
                        if (jSONObject4 != null) {
                            jSONObject5 = jSONObject4.getJSONObject("extraProgressAtmos");
                        } else {
                            jSONObject5 = null;
                        }
                        if (jSONObject4 != null) {
                            jSONObject6 = jSONObject4.getJSONObject("secondProgressAtmos");
                        } else {
                            jSONObject6 = null;
                        }
                        aVar2 = new c.a(list, jSONObject4, jSONObject5, jSONObject6, (jSONObject4 != null || (string5 = jSONObject4.getString("promotionIdentity")) == null) ? jSONObject4 != null ? jSONObject4.getString("promotionId") : null : string5, aVar);
                    }
                }
            }
            if (aVar2 != null) {
                return aVar2;
            }
            return new c.b(aVar);
        }
        aVar = (b) iSurgeon4.surgeon$dispatch("-654331252", new Object[]{this, jSONObject8, jSONObject2, str, Boolean.valueOf(z)});
        c = 2;
        if (!tVar.g(jSONObject2)) {
            return new c.b(aVar);
        }
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033173659")) {
            Object[] objArr3 = new Object[4];
            objArr3[0] = this;
            objArr3[1] = jSONObject;
            objArr3[c] = jSONObject2;
            objArr3[3] = aVar;
            aVar2 = (c.a) iSurgeon.surgeon$dispatch("-1033173659", objArr3);
        } else {
            jSONArray = jSONObject.getJSONArray("choicePdpPromotionViews");
            if (jSONArray != null) {
                listC = tVar.c(jSONObject2);
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (obj instanceof JSONObject) {
                        jSONObject7 = (JSONObject) obj;
                    } else {
                        jSONObject7 = null;
                    }
                    if (jSONObject7 != null) {
                        string6 = jSONObject7.getString("promotionIdentity");
                        if (string6 == null) {
                            string6 = jSONObject7.getString("promotionId");
                        }
                        if (string6 == null) {
                            zContains = false;
                        } else {
                            zContains = listC.contains(string6);
                        }
                    } else {
                        zContains = false;
                    }
                    if (zContains) {
                        arrayList.add(obj);
                    }
                }
                array = JSON.parseArray(JSON.toJSONString(arrayList));
                if (array != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    jSONObject4 = array.getJSONObject(0);
                    iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-236193718")) {
                        Object[] objArr4 = new Object[3];
                        objArr4[0] = this;
                        objArr4[1] = array;
                        objArr4[c] = jSONObject2;
                        list = (List) iSurgeon2.surgeon$dispatch("-236193718", objArr4);
                    } else {
                        arrayList2 = new ArrayList();
                        listI0 = y.i0(array);
                        if (listI0 != null) {
                            while (r6.hasNext()) {
                                if (obj2 instanceof JSONObject) {
                                    JSONObject jSONObject11 = (JSONObject) obj2;
                                    string3 = jSONObject11.getString("promotionText");
                                    string4 = jSONObject11.getString("promotionIcon");
                                    sb = new StringBuilder();
                                    if (string4 != null) {
                                        sb.append(string4);
                                    }
                                    if (string3 != null) {
                                        sb.append(string3);
                                    }
                                    if (sb.length() > 0) {
                                        String string11 = sb.toString();
                                        i.e(string11, "builder.toString()");
                                        arrayList2.add(string11);
                                    }
                                }
                            }
                        }
                        listI1 = y.i0(array);
                        if (listI1 != null) {
                            while (r2.hasNext()) {
                                if (!(obj3 instanceof JSONObject)) {
                                }
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            if (strA.length() <= 0) {
                                strA = null;
                            }
                            if (strA != null) {
                                arrayList2.add(strA);
                            }
                        }
                        list = arrayList2;
                    }
                    if (jSONObject4 != null) {
                        jSONObject5 = jSONObject4.getJSONObject("extraProgressAtmos");
                    } else {
                        jSONObject5 = null;
                    }
                    if (jSONObject4 != null) {
                        jSONObject6 = jSONObject4.getJSONObject("secondProgressAtmos");
                    } else {
                        jSONObject6 = null;
                    }
                    if (jSONObject4 != null) {
                    }
                    aVar2 = new c.a(list, jSONObject4, jSONObject5, jSONObject6, (jSONObject4 != null || (string5 = jSONObject4.getString("promotionIdentity")) == null) ? jSONObject4 != null ? jSONObject4.getString("promotionId") : null : string5, aVar);
                }
            }
        }
        if (aVar2 != null) {
            return aVar2;
        }
        return new c.b(aVar);
    }
}
