package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @NotNull
    public final kv1.a<Object> a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1820761129")) {
                return iSurgeon.surgeon$dispatch("1820761129", new Object[]{this});
            }
            try {
                oa.c cVar = oa.c.d;
                return oa.c.class.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    public c(int i) {
        ReflectionShadingReader$1 reflectionShadingReader$1 = new kv1.a<Object>() { // from class: com.aliexpress.android.aesearch.common.searchbar.repo.ReflectionShadingReader$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final Object invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "322258763") ? iSurgeon.surgeon$dispatch("322258763", new Object[]{this}) : c.b.a();
            }
        };
        kotlin.jvm.internal.i.f(reflectionShadingReader$1, "singletonProvider");
        this.a = reflectionShadingReader$1;
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.repo.k
    @Nullable
    public final gy.f a() {
        Object objC;
        Object objE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "308223055")) {
            return (gy.f) iSurgeon.surgeon$dispatch("308223055", new Object[]{this});
        }
        Object objInvoke = this.a.invoke();
        if (objInvoke != null && (objC = c(objInvoke, "getShadingResult")) != null && (objE = e(objC, "shading")) != null) {
            Object objE2 = e(objE, "querys");
            List list = objE2 instanceof List ? (List) objE2 : null;
            if (list != null) {
                ArrayList arrayListE = y.E(list);
                ArrayList arrayList = new ArrayList(s.m(arrayListE));
                Iterator it = arrayListE.iterator();
                while (it.hasNext()) {
                    arrayList.add(d(it.next()));
                }
                if (!arrayList.isEmpty()) {
                    return new gy.f(arrayList);
                }
            }
        }
        return null;
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.repo.k
    @Nullable
    public final gy.l b() {
        Object objC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-196105265")) {
            return (gy.l) iSurgeon.surgeon$dispatch("-196105265", new Object[]{this});
        }
        Object objInvoke = this.a.invoke();
        if (objInvoke == null || (objC = c(objInvoke, "getNewShading")) == null) {
            return null;
        }
        return d(objC);
    }

    public final Object c(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138380903")) {
            return iSurgeon.surgeon$dispatch("-1138380903", new Object[]{this, obj, str});
        }
        try {
            return obj.getClass().getMethod(str, new Class[0]).invoke(obj, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final gy.l d(Object obj) {
        gy.j jVar;
        gy.k kVar;
        Map mapP;
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-306489007")) {
            return (gy.l) iSurgeon.surgeon$dispatch("-306489007", new Object[]{this, obj});
        }
        Object objE = e(obj, "image");
        if (objE != null) {
            Object objE2 = e(objE, DialogData.ActionBtn.ACTION_URL);
            String str = objE2 instanceof String ? (String) objE2 : null;
            Object objE3 = e(objE, "width");
            String str2 = objE3 instanceof String ? (String) objE3 : null;
            Object objE4 = e(objE, "height");
            jVar = new gy.j(str, str2, objE4 instanceof String ? (String) objE4 : null);
        } else {
            jVar = null;
        }
        Object objE5 = e(obj, "traceInfo");
        if (objE5 != null) {
            Map<String, String> mapF = f(e(objE5, "exposure"));
            Map<String, String> mapF2 = f(e(objE5, "click"));
            Object objE6 = e(objE5, "utLogMap");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "56640951")) {
                mapP = (Map) iSurgeon2.surgeon$dispatch("56640951", new Object[]{this, objE6});
            } else {
                Map map = objE6 instanceof Map ? (Map) objE6 : null;
                if (map == null || (setEntrySet = map.entrySet()) == null) {
                    mapP = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : setEntrySet) {
                        Object key = entry.getKey();
                        Pair pair = key instanceof String ? new Pair(key, entry.getValue()) : null;
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    mapP = i0.p(arrayList);
                }
            }
            kVar = new gy.k(mapF, mapF2, mapP);
        } else {
            kVar = null;
        }
        Object objE7 = e(obj, "query");
        String str3 = objE7 instanceof String ? (String) objE7 : null;
        Object objE8 = e(obj, "placeholder");
        String str4 = objE8 instanceof String ? (String) objE8 : null;
        Object objE9 = e(obj, "color");
        String str5 = objE9 instanceof String ? (String) objE9 : null;
        Object objE10 = e(obj, "fromMemoryCache");
        Boolean bool = objE10 instanceof Boolean ? (Boolean) objE10 : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object objE11 = e(obj, "fromCache");
        Boolean bool2 = objE11 instanceof Boolean ? (Boolean) objE11 : null;
        return new gy.l(str3, str4, str5, jVar, kVar, zBooleanValue, bool2 != null ? bool2.booleanValue() : false);
    }

    public final Object e(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-399428304")) {
            return iSurgeon.surgeon$dispatch("-399428304", new Object[]{this, obj, str});
        }
        try {
            try {
                return obj.getClass().getField(str).get(obj);
            } catch (Throwable unused) {
                return null;
            }
        } catch (NoSuchFieldException unused2) {
            StringBuilder sb = new StringBuilder("get");
            if (str.length() > 0) {
                char upperCase = Character.toUpperCase(str.charAt(0));
                String strSubstring = str.substring(1);
                kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                str = upperCase + strSubstring;
            }
            sb.append(str);
            return obj.getClass().getMethod(sb.toString(), new Class[0]).invoke(obj, new Object[0]);
        } catch (Throwable unused3) {
            return null;
        }
    }

    public final Map<String, String> f(Object obj) {
        Set<Map.Entry> setEntrySet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2134784390")) {
            return (Map) iSurgeon.surgeon$dispatch("-2134784390", new Object[]{this, obj});
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null || (setEntrySet = map.entrySet()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Pair pair = ((key instanceof String) && (value instanceof String)) ? new Pair(key, value) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return i0.p(arrayList);
    }
}
