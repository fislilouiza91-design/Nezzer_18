package o00;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$openWebView$1;
import com.aliexpress.android.aesearch.srp.module.buildin.repo.BuildInFilterRepo;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import e00.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.o;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z10.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final Set<String> c = o.A(new String[]{"isCloseWindow", "enableFilterOnlyRefine", "isSelected", "attr", "postCatIds", "vehicle", "prt", "selectedSwitches", "searchUrlParams", "moduleType", "termId"});

    @NotNull
    public final BuildInFilterRepo a;

    @NotNull
    public final c b;

    /* JADX INFO: renamed from: o00.a$a, reason: collision with other inner class name */
    public static final class C0172a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, String> a;

        @NotNull
        public final i b;
        public final boolean c;

        public C0172a(@NotNull Map<String, String> map, @NotNull i iVar, boolean z) {
            this.a = map;
            this.b = iVar;
            this.c = z;
        }

        @NotNull
        public final i a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-623038875") ? (i) iSurgeon.surgeon$dispatch("-623038875", new Object[]{this}) : this.b;
        }

        @NotNull
        public final Map<String, String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1843419681") ? (Map) iSurgeon.surgeon$dispatch("1843419681", new Object[]{this}) : this.a;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "885465515") ? ((Boolean) iSurgeon.surgeon$dispatch("885465515", new Object[]{this})).booleanValue() : this.c;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1017148375")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1017148375", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0172a)) {
                return false;
            }
            C0172a c0172a = (C0172a) obj;
            return kotlin.jvm.internal.i.a(this.a, c0172a.a) && kotlin.jvm.internal.i.a(this.b, c0172a.b) && this.c == c0172a.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0 */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r2v5, types: [int] */
        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1297812082")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1297812082", new Object[]{this})).intValue();
            }
            int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
            boolean z = this.c;
            return iHashCode + (z ? 1 : z);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1716462538")) {
                return (String) iSurgeon.surgeon$dispatch("-1716462538", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SearchBuildResult(mergedParams=");
            sb.append(this.a);
            sb.append(", dynamicParams=");
            sb.append(this.b);
            sb.append(", shouldClose=");
            return androidx.recyclerview.widget.c.c(sb, this.c, ')');
        }
    }

    public a(BuildInFilterRepo buildInFilterRepo) {
        c cVar = new c(new oz.a(0));
        kotlin.jvm.internal.i.f(buildInFilterRepo, "repo");
        this.a = buildInFilterRepo;
        this.b = cVar;
    }

    public final void a(JSONObject jSONObject, Map<String, String> map) {
        char c2;
        Map<String, String> map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484402502")) {
            iSurgeon.surgeon$dispatch("1484402502", new Object[]{this, jSONObject, map});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-765654996") ? ((Boolean) iSurgeon2.surgeon$dispatch("-765654996", new Object[]{this, jSONObject})).booleanValue() : jSONObject != null && (jSONObject.containsKey("searchUrlParams") || jSONObject.containsKey("moduleType"))) {
            kotlin.jvm.internal.i.c(jSONObject);
            String string = jSONObject.getString("isSelected");
            boolean zEquals = string != null ? string.equals("true") : true;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1370935328")) {
                map2 = (Map) iSurgeon3.surgeon$dispatch("1370935328", new Object[]{this, jSONObject});
                c2 = 3;
            } else {
                JSONObject jSONObject2 = jSONObject.getJSONObject("searchUrlParams");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (jSONObject2 != null) {
                    for (Map.Entry entry : jSONObject2.entrySet()) {
                        String str = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            kotlin.jvm.internal.i.e(str, "key");
                            linkedHashMap.put(str, value.toString());
                        }
                    }
                }
                c2 = 3;
                map2 = linkedHashMap;
            }
            String string2 = jSONObject.getString("moduleType");
            String string3 = jSONObject.getString("termId");
            Map<String, String> map3 = map2.isEmpty() ? null : map2;
            c.a aVar = c.b;
            e00.a aVarA = this.b.a(string2, string3, "attr", null, map3, !zEquals, false);
            if (aVarA.a().isEmpty() && aVarA.b().isEmpty()) {
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "2042349682")) {
                Boolean boolValueOf = Boolean.valueOf(zEquals);
                Object[] objArr = new Object[5];
                objArr[0] = this;
                objArr[1] = map;
                objArr[2] = map2;
                objArr[c2] = aVarA;
                objArr[4] = boolValueOf;
                iSurgeon4.surgeon$dispatch("2042349682", objArr);
                return;
            }
            Iterator<T> it = c.b.a().iterator();
            while (it.hasNext()) {
                map2.remove((String) it.next());
            }
            map.putAll(map2);
            map.remove("searchUrlParams");
            map.put("isSelected", zEquals ? "true" : "false");
            map.putAll(aVarA.a());
            Iterator<T> it2 = aVarA.b().iterator();
            while (it2.hasNext()) {
                map.remove((String) it2.next());
            }
        }
    }

    @Nullable
    public final C0172a b(@Nullable JSONObject jSONObject, boolean z, @NotNull Map map) {
        boolean booleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1378098094")) {
            return (C0172a) iSurgeon.surgeon$dispatch("1378098094", new Object[]{this, map, jSONObject, Boolean.valueOf(z)});
        }
        kotlin.jvm.internal.i.f(map, "localFilterParams");
        if (jSONObject != null) {
            try {
                booleanValue = jSONObject.getBooleanValue("isCloseWindow");
            } catch (Exception unused) {
                return null;
            }
        } else {
            booleanValue = false;
        }
        if ((jSONObject != null ? jSONObject.getBooleanValue("enableFilterOnlyRefine") : false) && !z) {
            return null;
        }
        Map<String, String> mapD = d(jSONObject, map);
        a(jSONObject, mapD);
        Set<Map.Entry<String, String>> setEntrySet = mapD.entrySet();
        ArrayList arrayList = new ArrayList(s.m(setEntrySet));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        i iVar = new i((Pair<String, String>[]) Arrays.copyOf(pairArr, pairArr.length));
        iVar.d("pinPids");
        return new C0172a(mapD, iVar, booleanValue);
    }

    public final void c(@NotNull Map map, @NotNull BuildInFilterModule$openWebView$1 buildInFilterModule$openWebView$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1374652046")) {
            iSurgeon.surgeon$dispatch("-1374652046", new Object[]{this, map, buildInFilterModule$openWebView$1});
        } else {
            kotlin.jvm.internal.i.f(map, "searchParams");
            this.a.h(map, buildInFilterModule$openWebView$1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:87:0x0203 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0205  */
    /* JADX WARN: Code duplicated, block: B:93:0x0218  */
    public final Map<String, String> d(JSONObject jSONObject, Map<String, String> map) {
        char c2;
        Map map2;
        String string;
        String string2;
        String string3;
        String string4;
        ISurgeon iSurgeon;
        String str;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-63372807")) {
            return (Map) iSurgeon2.surgeon$dispatch("-63372807", new Object[]{this, jSONObject, map});
        }
        LinkedHashMap linkedHashMapS = i0.s(map);
        if (jSONObject != null) {
            boolean booleanValue = jSONObject.containsKey("isSelected") ? jSONObject.getBooleanValue("isSelected") : true;
            String string5 = jSONObject.getString("attr");
            ISurgeon iSurgeon3 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon3, "1862965754");
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (zSupport) {
                iSurgeon3.surgeon$dispatch("1862965754", new Object[]{this, string5, Boolean.valueOf(booleanValue), linkedHashMapS});
            } else {
                if (string5 != null) {
                    if (string5.length() == 0) {
                        linkedHashMapS.put("attr", InitSecurityBridge.BLANK_STRING);
                    } else {
                        String str3 = (String) linkedHashMapS.get("attr");
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1246898513")) {
                            map2 = (Map) iSurgeon4.surgeon$dispatch("-1246898513", new Object[]{this, str3});
                            c2 = 4;
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (str3 != null) {
                                List listM = w.M(str3, new String[]{","}, 0, 6);
                                ArrayList<String> arrayList = new ArrayList();
                                for (Object obj : listM) {
                                    if (!w.E((String) obj)) {
                                        arrayList.add(obj);
                                    }
                                }
                                for (String str4 : arrayList) {
                                    List listM2 = w.M(str4, new String[]{"-"}, 0, 6);
                                    if (listM2.size() == 2) {
                                        linkedHashMap.put(listM2.get(0), str4);
                                    }
                                }
                            }
                            c2 = 4;
                            map2 = linkedHashMap;
                        }
                        List listM3 = w.M(string5, new String[]{","}, 0, 6);
                        ArrayList arrayList2 = new ArrayList(s.m(listM3));
                        Iterator it = listM3.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(w.X((String) it.next()).toString());
                        }
                        ArrayList<String> arrayList3 = new ArrayList();
                        for (Object obj2 : arrayList2) {
                            if (((String) obj2).length() > 0) {
                                arrayList3.add(obj2);
                            }
                        }
                        for (String str5 : arrayList3) {
                            List listM4 = w.M(str5, new String[]{"-"}, 0, 6);
                            if (listM4.size() == 2) {
                                String str6 = (String) listM4.get(0);
                                if (booleanValue) {
                                    map2.put(str6, str5);
                                } else {
                                    map2.remove(str6);
                                }
                            }
                        }
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "-453455138")) {
                            iSurgeon5.surgeon$dispatch("-453455138", new Object[]{this, map2, linkedHashMapS});
                        } else {
                            linkedHashMapS.put("attr", map2.isEmpty() ? InitSecurityBridge.BLANK_STRING : y.N(map2.values(), ",", (String) null, (String) null, (l) null, 62));
                        }
                    }
                }
                string = jSONObject.getString("postCatIds");
                string2 = jSONObject.getString("vehicle");
                string3 = jSONObject.getString("prt");
                string4 = jSONObject.getString("selectedSwitches");
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1678773612")) {
                    Boolean boolValueOf = Boolean.valueOf(booleanValue);
                    Object[] objArr = new Object[7];
                    objArr[0] = this;
                    objArr[1] = boolValueOf;
                    objArr[2] = string;
                    objArr[3] = string2;
                    objArr[c2] = string3;
                    objArr[5] = string4;
                    objArr[6] = linkedHashMapS;
                    iSurgeon.surgeon$dispatch("1678773612", objArr);
                } else {
                    if (string != null) {
                        if (!booleanValue) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        linkedHashMapS.put("postCatIds", string);
                    }
                    if (string2 != null) {
                        if (!booleanValue) {
                            string2 = InitSecurityBridge.BLANK_STRING;
                        }
                        linkedHashMapS.put("vehicle", string2);
                    }
                    if (string3 != null) {
                        if (!booleanValue) {
                            string3 = InitSecurityBridge.BLANK_STRING;
                        }
                        linkedHashMapS.put("prt", string3);
                    }
                    if (string4 != null) {
                        if (booleanValue) {
                            str2 = string4;
                        }
                        linkedHashMapS.put("selectedSwitches", str2);
                    }
                }
                for (Map.Entry entry : jSONObject.entrySet()) {
                    str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (c.contains(str) && value != null) {
                        kotlin.jvm.internal.i.e(str, "k");
                        linkedHashMapS.put(str, value.toString());
                    }
                }
            }
            c2 = 4;
            string = jSONObject.getString("postCatIds");
            string2 = jSONObject.getString("vehicle");
            string3 = jSONObject.getString("prt");
            string4 = jSONObject.getString("selectedSwitches");
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1678773612")) {
                Boolean boolValueOf2 = Boolean.valueOf(booleanValue);
                Object[] objArr2 = new Object[7];
                objArr2[0] = this;
                objArr2[1] = boolValueOf2;
                objArr2[2] = string;
                objArr2[3] = string2;
                objArr2[c2] = string3;
                objArr2[5] = string4;
                objArr2[6] = linkedHashMapS;
                iSurgeon.surgeon$dispatch("1678773612", objArr2);
            } else {
                if (string != null) {
                    if (!booleanValue) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMapS.put("postCatIds", string);
                }
                if (string2 != null) {
                    if (!booleanValue) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMapS.put("vehicle", string2);
                }
                if (string3 != null) {
                    if (!booleanValue) {
                        string3 = InitSecurityBridge.BLANK_STRING;
                    }
                    linkedHashMapS.put("prt", string3);
                }
                if (string4 != null) {
                    if (booleanValue) {
                        str2 = string4;
                    }
                    linkedHashMapS.put("selectedSwitches", str2);
                }
            }
            while (r0.hasNext()) {
                str = (String) entry.getKey();
                Object value2 = entry.getValue();
                if (c.contains(str)) {
                }
            }
        }
        return linkedHashMapS;
    }
}
