package com.aliexpress.module.home.homev3.dx;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import kotlin.text.w;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g extends wp0.a implements j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31349a;

    @Override // wp0.a
    public final void N0(boolean z12) {
        throw null;
    }

    public final void O0(@Nullable g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344428708")) {
            iSurgeon.surgeon$dispatch("344428708", new Object[]{this, gVar});
            return;
        }
        if (gVar == null) {
            return;
        }
        JSONObject fields = getData().getFields();
        if (fields != null) {
            JSONObject fields2 = gVar.getData().getFields();
            fields.put("coinsText", fields2 == null ? null : fields2.get("coinsText"));
        }
        JSONObject fields3 = gVar.getData().getFields();
        Object obj = fields3 == null ? null : fields3.get("coinCount");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        this.f31349a = num != null ? num.intValue() : 0;
        JSONObject fields4 = getData().getFields();
        if (fields4 != null) {
            JSONObject fields5 = gVar.getData().getFields();
            fields4.put("coinsNum", fields5 == null ? null : fields5.get("coinsNum"));
        }
        JSONObject fields6 = gVar.getData().getFields();
        boolean z12 = (fields6 == null ? null : fields6.get("coinCount")) instanceof Integer;
        JSONObject fields7 = getData().getFields();
        if (fields7 != null) {
            JSONObject fields8 = gVar.getData().getFields();
            fields7.put("coinsTitle", fields8 == null ? null : fields8.get("coinsTitle"));
        }
        JSONObject fields9 = gVar.getData().getFields();
        boolean z13 = (fields9 == null ? null : fields9.get("coinsTitle")) instanceof String;
        JSONObject fields10 = getData().getFields();
        if (fields10 != null) {
            JSONObject fields11 = gVar.getData().getFields();
            fields10.put("coinsSubtitle", fields11 == null ? null : fields11.get("coinsSubtitle"));
        }
        JSONObject fields12 = gVar.getData().getFields();
        boolean z14 = (fields12 == null ? null : fields12.get("coinsSubtitle")) instanceof String;
        JSONObject fields13 = getData().getFields();
        if (fields13 != null) {
            JSONObject fields14 = gVar.getData().getFields();
            fields13.put("continuousSignDays", fields14 == null ? null : fields14.get("continuousSignDays"));
        }
        JSONObject fields15 = gVar.getData().getFields();
        boolean z15 = (fields15 == null ? null : fields15.get("continuousSignDays")) instanceof Integer;
        JSONObject fields16 = getData().getFields();
        if (fields16 != null) {
            JSONObject fields17 = gVar.getData().getFields();
            fields16.put("signStatus", fields17 == null ? null : fields17.get("signStatus"));
        }
        JSONObject fields18 = gVar.getData().getFields();
        boolean z16 = (fields18 == null ? null : fields18.get("signStatus")) instanceof Boolean;
        JSONObject fields19 = getData().getFields();
        if (fields19 != null) {
            JSONObject fields20 = gVar.getData().getFields();
            fields19.put("coinNewUser", fields20 == null ? null : fields20.get("coinNewUser"));
        }
        JSONObject fields21 = gVar.getData().getFields();
        boolean z17 = (fields21 != null ? fields21.get("coinNewUser") : null) instanceof Boolean;
    }

    public final int P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1219347226") ? ((Integer) iSurgeon.surgeon$dispatch("-1219347226", new Object[]{this})).intValue() : this.f31349a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x0100  */
    /* JADX WARN: Code duplicated, block: B:76:0x0108  */
    /* JADX WARN: Code duplicated, block: B:77:0x010b  */
    /* JADX WARN: Code duplicated, block: B:79:0x010e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0110  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[LOOP:2: B:72:0x00fa->B:99:?, LOOP_END, SYNTHETIC] */
    public final boolean S0() {
        JSONObject fields;
        Object obj;
        JSONArray jSONArray;
        boolean zBooleanValue;
        Iterator<Object> it;
        Object next;
        JSONObject jSONObject;
        Object obj2;
        JSONObject jSONObject2;
        Object obj3;
        JSONArray jSONArray2;
        Iterator<Object> it2;
        Object next2;
        JSONObject jSONObject3;
        Object obj4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1563333006")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1563333006", new Object[]{this})).booleanValue();
        }
        JSONObject fields2 = getData().getFields();
        if (fields2 == null ? false : kotlin.jvm.internal.i.a(fields2.get("isShowCoins"), Boolean.TRUE)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "983963623")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("983963623", new Object[]{this})).booleanValue();
            } else {
                JSONObject fields3 = getData().getFields();
                Object obj5 = fields3 == null ? null : fields3.get(FirebaseAnalytics.Param.ITEMS);
                JSONArray jSONArray3 = obj5 instanceof JSONArray ? (JSONArray) obj5 : null;
                if (jSONArray3 == null) {
                    fields = getData().getFields();
                    if (fields == null) {
                        obj = null;
                    } else {
                        obj = fields.get("data");
                    }
                    if (obj instanceof JSONArray) {
                        jSONArray = (JSONArray) obj;
                    } else {
                        jSONArray = null;
                    }
                    if (jSONArray != null) {
                        it = jSONArray.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof JSONObject) {
                                    jSONObject = (JSONObject) next;
                                } else {
                                    jSONObject = null;
                                }
                                if (jSONObject == null) {
                                    obj2 = null;
                                } else {
                                    obj2 = jSONObject.get("fields");
                                }
                                if (obj2 instanceof JSONObject) {
                                    jSONObject2 = (JSONObject) obj2;
                                } else {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 == null) {
                                    obj3 = null;
                                } else {
                                    obj3 = jSONObject2.get(FirebaseAnalytics.Param.ITEMS);
                                }
                                if (obj3 instanceof JSONArray) {
                                    jSONArray2 = (JSONArray) obj3;
                                } else {
                                    jSONArray2 = null;
                                }
                                if (jSONArray2 == null) {
                                    it2 = jSONArray2.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next2 = it2.next();
                                            if (next2 instanceof JSONObject) {
                                                jSONObject3 = (JSONObject) next2;
                                            } else {
                                                jSONObject3 = null;
                                            }
                                            if (jSONObject3 == null) {
                                                obj4 = null;
                                            } else {
                                                obj4 = jSONObject3.get("bizCode");
                                            }
                                            if (kotlin.jvm.internal.i.a(obj4, "Coins")) {
                                                zBooleanValue = true;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    zBooleanValue = false;
                } else {
                    Iterator<Object> it3 = jSONArray3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next3 = it3.next();
                            JSONObject jSONObject4 = next3 instanceof JSONObject ? (JSONObject) next3 : null;
                            if (kotlin.jvm.internal.i.a(jSONObject4 == null ? null : jSONObject4.get("bizCode"), "Coins")) {
                            }
                        } else {
                            fields = getData().getFields();
                            if (fields == null) {
                                obj = null;
                            } else {
                                obj = fields.get("data");
                            }
                            if (obj instanceof JSONArray) {
                                jSONArray = (JSONArray) obj;
                            } else {
                                jSONArray = null;
                            }
                            if (jSONArray != null) {
                                it = jSONArray.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (next instanceof JSONObject) {
                                            jSONObject = (JSONObject) next;
                                        } else {
                                            jSONObject = null;
                                        }
                                        if (jSONObject == null) {
                                            obj2 = null;
                                        } else {
                                            obj2 = jSONObject.get("fields");
                                        }
                                        if (obj2 instanceof JSONObject) {
                                            jSONObject2 = (JSONObject) obj2;
                                        } else {
                                            jSONObject2 = null;
                                        }
                                        if (jSONObject2 == null) {
                                            obj3 = null;
                                        } else {
                                            obj3 = jSONObject2.get(FirebaseAnalytics.Param.ITEMS);
                                        }
                                        if (obj3 instanceof JSONArray) {
                                            jSONArray2 = (JSONArray) obj3;
                                        } else {
                                            jSONArray2 = null;
                                        }
                                        if (jSONArray2 == null) {
                                            it2 = jSONArray2.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    next2 = it2.next();
                                                    if (next2 instanceof JSONObject) {
                                                        jSONObject3 = (JSONObject) next2;
                                                    } else {
                                                        jSONObject3 = null;
                                                    }
                                                    if (jSONObject3 == null) {
                                                        obj4 = null;
                                                    } else {
                                                        obj4 = jSONObject3.get("bizCode");
                                                    }
                                                    if (kotlin.jvm.internal.i.a(obj4, "Coins")) {
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            zBooleanValue = false;
                        }
                        zBooleanValue = true;
                    }
                }
            }
            if (zBooleanValue && x40.d.f72757a.o()) {
                return true;
            }
        }
        return false;
    }

    public final void T0(@Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable String str2, @Nullable Integer num3, @Nullable Boolean bool, @Nullable Boolean bool2) {
        JSONObject fields;
        JSONObject fields2;
        JSONObject fields3;
        JSONObject fields4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2104531845")) {
            iSurgeon.surgeon$dispatch("-2104531845", new Object[]{this, num, num2, str, str2, num3, bool, bool2});
            return;
        }
        if (num.intValue() >= 0) {
            JSONObject fields5 = getData().getFields();
            if (fields5 != null) {
                fields5.put("coinsText", (Object) num.toString());
            }
            this.f31349a = num.intValue();
        }
        if (num2.intValue() >= 0 && (fields4 = getData().getFields()) != null) {
            fields4.put("coinsNum", (Object) num2.toString());
        }
        if (!w.E(str) && (fields3 = getData().getFields()) != null) {
            fields3.put("coinsTitle", (Object) str);
        }
        if (!w.E(str2) && (fields2 = getData().getFields()) != null) {
            fields2.put("coinsSubtitle", (Object) str2);
        }
        if (num3.intValue() >= 0 && (fields = getData().getFields()) != null) {
            fields.put("continuousSignDays", (Object) num3.toString());
        }
        JSONObject fields6 = getData().getFields();
        if (fields6 != null) {
            fields6.put("signStatus", (Object) bool.toString());
        }
        JSONObject fields7 = getData().getFields();
        if (fields7 == null) {
            return;
        }
        fields7.put("coinNewUser", (Object) bool2.toString());
    }
}
