package m5;

import android.text.TextUtils;
import android.util.LruCache;
import aq0.a0;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.j;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, JSONObject> f14676a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap<String, x0> f14677b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f14678c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AHELongSparseArray<a> f14679d = new AHELongSparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f14680e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LruCache<String, Integer> f14681f = new LruCache<>(100);

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap f14682a;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f14683a = new g();
    }

    public static g h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533497831") ? (g) iSurgeon.surgeon$dispatch("-533497831", new Object[0]) : b.f14683a;
    }

    public final void a(String str, String[] strArr, j4.a aVar) {
        Map<String, LinkedList<AHETemplateItem>> mapF;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324267721")) {
            iSurgeon.surgeon$dispatch("324267721", new Object[]{this, str, strArr, aVar});
            return;
        }
        try {
            synchronized (this.f14678c) {
                try {
                    Map<String, LinkedList<AHETemplateItem>> mapF2 = (Map) this.f14678c.get(str);
                    if (mapF2 == null || mapF2.isEmpty()) {
                        mapF2 = d.b().f(str, strArr);
                    } else {
                        LinkedList linkedList = new LinkedList();
                        for (String str2 : strArr) {
                            if (!mapF2.containsKey(str2)) {
                                linkedList.add(str2);
                            }
                        }
                        if (!linkedList.isEmpty() && (mapF = d.b().f(str, (String[]) linkedList.toArray(new String[0]))) != null) {
                            mapF2.putAll(mapF);
                        }
                    }
                    if (mapF2 == null) {
                        mapF2 = new HashMap<>();
                    }
                    JSONObject jSONObjectC = this.f14676a.get(str);
                    if ((jSONObjectC == null || jSONObjectC.isEmpty()) && (jSONObjectC = o5.e.c(str)) != null) {
                        this.f14676a.put(str, jSONObjectC);
                    }
                    if (jSONObjectC != null) {
                        int length = strArr.length;
                        while (i10 < length) {
                            String str3 = strArr[i10];
                            AHETemplateItem aHETemplateItemF = f(jSONObjectC, str, str3);
                            if (aHETemplateItemF != null) {
                                LinkedList<AHETemplateItem> linkedList2 = mapF2.get(str3);
                                if (linkedList2 == null) {
                                    linkedList2 = new LinkedList<>();
                                    mapF2.put(str3, linkedList2);
                                }
                                l(linkedList2, aHETemplateItemF);
                            }
                            i10++;
                        }
                    } else {
                        int length2 = strArr.length;
                        while (i10 < length2) {
                            String str4 = strArr[i10];
                            AHETemplateItem aHETemplateItemE = e(str, str4);
                            if (aHETemplateItemE != null) {
                                LinkedList<AHETemplateItem> linkedList3 = mapF2.get(str4);
                                if (linkedList3 == null) {
                                    linkedList3 = new LinkedList<>();
                                    mapF2.put(str4, linkedList3);
                                }
                                l(linkedList3, aHETemplateItemE);
                            }
                            i10++;
                        }
                    }
                    LinkedList linkedList4 = new LinkedList();
                    Iterator<Map.Entry<String, LinkedList<AHETemplateItem>>> it = mapF2.entrySet().iterator();
                    while (it.hasNext()) {
                        LinkedList<AHETemplateItem> value = it.next().getValue();
                        if (value != null && !value.isEmpty()) {
                            AHETemplateItem last = value.getLast();
                            linkedList4.add(last);
                            last.setBatchHotLoad(true);
                        }
                    }
                    if (!linkedList4.isEmpty()) {
                        b(linkedList4, str, aVar);
                    }
                    this.f14678c.put(str, mapF2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    public final void b(LinkedList linkedList, String str, j4.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1283576789")) {
            iSurgeon.surgeon$dispatch("1283576789", new Object[]{this, linkedList, str, aVar});
            return;
        }
        x0 x0VarB = j.i().b(str);
        if (x0VarB == null || x0VarB.h() == null) {
            return;
        }
        if (!m4.a.p()) {
            x0VarB.h().g(AHEngine.p(), linkedList, aVar);
        } else {
            this.f14677b.put(str, x0VarB);
            x0VarB.h().g(AHEngine.p(), linkedList, new f(this, aVar, str));
        }
    }

    public final synchronized int c(String str, long j10, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1118374583")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1118374583", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem})).intValue();
        }
        if (m(str, j10, aHETemplateItem)) {
            s(str, j10, aHETemplateItem);
            LinkedList linkedList = (LinkedList) this.f14679d.get(j10).f14682a.get(aHETemplateItem.name);
            int size = linkedList.size();
            Iterator itDescendingIterator = linkedList.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                AHETemplateItem aHETemplateItem2 = (AHETemplateItem) itDescendingIterator.next();
                if (aHETemplateItem.version == aHETemplateItem2.version) {
                    if (aHETemplateItem2.isPreset) {
                        if (AHEngine.y()) {
                            b5.a.i("AHETemplateInfoManager", str + '|' + aHETemplateItem.name + "内置被降级，无法再降级");
                        }
                        itDescendingIterator.remove();
                        return 2;
                    }
                    if (size == 1 && AHEngine.y()) {
                        b5.a.i("AHETemplateInfoManager", str + '|' + aHETemplateItem.name + "无内置情况，无法再降级");
                    }
                    itDescendingIterator.remove();
                    return 1;
                }
            }
        }
        return 0;
    }

    public final AHETemplateItem d(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888706849")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("888706849", new Object[]{this, str, aHETemplateItem});
        }
        JSONObject jSONObject = this.f14676a.get(str);
        if (jSONObject == null || jSONObject.isEmpty()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "160294585")) {
                return (AHETemplateItem) iSurgeon2.surgeon$dispatch("160294585", new Object[]{this, str, aHETemplateItem});
            }
            StringBuilder sb2 = new StringBuilder(p5.b.d().b());
            sb2.append(str);
            sb2.append('/');
            sb2.append(aHETemplateItem.name);
            long jA = r5.b.a(o5.e.a(sb2.toString()));
            if (jA >= 0) {
                AHETemplateItem aHETemplateItem2 = new AHETemplateItem();
                aHETemplateItem2.name = aHETemplateItem.name;
                aHETemplateItem2.version = jA;
                sb2.append('/');
                sb2.append(jA);
                String string = sb2.toString();
                String[] strArrA = o5.e.a(string);
                if (strArrA != null) {
                    HashMap map = new HashMap();
                    for (String str2 : strArrA) {
                        map.put(str2, string + '/' + str2);
                    }
                    String str3 = (String) map.get("main.ahe");
                    if (!TextUtils.isEmpty(str3)) {
                        map.remove("main.ahe");
                        aHETemplateItem2.isPreset = true;
                        o5.h hVar = new o5.h();
                        aHETemplateItem2.packageInfo = hVar;
                        hVar.f15034b = map.isEmpty() ? null : map;
                        aHETemplateItem2.packageInfo.f15033a = str3;
                    }
                }
                return aHETemplateItem2;
            }
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1343783926")) {
                return (AHETemplateItem) iSurgeon3.surgeon$dispatch("-1343783926", new Object[]{this, str, aHETemplateItem, jSONObject});
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(aHETemplateItem.name);
            if (jSONObject2 != null && !jSONObject2.isEmpty()) {
                long longValue = jSONObject2.getLongValue("version");
                if (longValue > 0) {
                    String string2 = jSONObject2.getString("main.ahe");
                    if (!TextUtils.isEmpty(string2)) {
                        AHETemplateItem aHETemplateItem3 = new AHETemplateItem();
                        aHETemplateItem3.name = aHETemplateItem.name;
                        aHETemplateItem3.version = longValue;
                        aHETemplateItem3.isPreset = true;
                        o5.h hVar2 = new o5.h();
                        aHETemplateItem3.packageInfo = hVar2;
                        hVar2.f15033a = string2;
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("other");
                        if (jSONObject3 != null && !jSONObject3.isEmpty()) {
                            aHETemplateItem3.packageInfo.f15034b = new HashMap();
                            for (String str4 : jSONObject3.keySet()) {
                                aHETemplateItem3.packageInfo.f15034b.put(str4, jSONObject3.getString(str4));
                            }
                        }
                        return aHETemplateItem3;
                    }
                    if (AHEngine.y()) {
                        StringBuilder sb3 = new StringBuilder(str);
                        sb3.append('|');
                        b5.a.r("AHETemplateInfoManager", a0.b(sb3, aHETemplateItem.name, "内置索引文件缺少主模板路径"));
                        return null;
                    }
                } else if (AHEngine.y()) {
                    StringBuilder sb4 = new StringBuilder(str);
                    sb4.append('|');
                    b5.a.r("AHETemplateInfoManager", a0.b(sb4, aHETemplateItem.name, "内置索引文件版本号非数字或版本号小于1"));
                    return null;
                }
            } else if (AHEngine.y()) {
                StringBuilder sb5 = new StringBuilder(str);
                sb5.append('|');
                b5.a.i("AHETemplateInfoManager", a0.b(sb5, aHETemplateItem.name, "无内置"));
                return null;
            }
        }
        return null;
    }

    public final AHETemplateItem e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1502171288")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-1502171288", new Object[]{this, str, str2});
        }
        StringBuilder sb2 = new StringBuilder(p5.b.d().b());
        sb2.append(str);
        sb2.append('/');
        sb2.append(str2);
        long jA = r5.b.a(o5.e.a(sb2.toString()));
        if (jA >= 0) {
            AHETemplateItem aHETemplateItem = new AHETemplateItem();
            aHETemplateItem.name = str2;
            aHETemplateItem.version = jA;
            sb2.append('/');
            sb2.append(jA);
            String string = sb2.toString();
            String[] strArrA = o5.e.a(string);
            if (strArrA != null) {
                HashMap map = new HashMap();
                for (String str3 : strArrA) {
                    map.put(str3, string + '/' + str3);
                }
                String str4 = (String) map.get("main.ahe");
                if (!TextUtils.isEmpty(str4)) {
                    map.remove("main.ahe");
                    aHETemplateItem.isPreset = true;
                    o5.h hVar = new o5.h();
                    aHETemplateItem.packageInfo = hVar;
                    hVar.f15034b = map.isEmpty() ? null : map;
                    aHETemplateItem.packageInfo.f15033a = str4;
                }
            }
            return aHETemplateItem;
        }
        return null;
    }

    public final AHETemplateItem f(JSONObject jSONObject, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95855967")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-95855967", new Object[]{this, str, str2, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
        if (jSONObject2 != null && !jSONObject2.isEmpty()) {
            long longValue = jSONObject2.getLongValue("version");
            if (longValue > 0) {
                String string = jSONObject2.getString("main.ahe");
                if (!TextUtils.isEmpty(string)) {
                    AHETemplateItem aHETemplateItem = new AHETemplateItem();
                    aHETemplateItem.name = str2;
                    aHETemplateItem.version = longValue;
                    aHETemplateItem.isPreset = true;
                    o5.h hVar = new o5.h();
                    aHETemplateItem.packageInfo = hVar;
                    hVar.f15033a = string;
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("other");
                    if (jSONObject3 != null && !jSONObject3.isEmpty()) {
                        aHETemplateItem.packageInfo.f15034b = new HashMap();
                        for (String str3 : jSONObject3.keySet()) {
                            aHETemplateItem.packageInfo.f15034b.put(str3, jSONObject3.getString(str3));
                        }
                    }
                    return aHETemplateItem;
                }
                if (AHEngine.y()) {
                    b5.a.r("AHETemplateInfoManager", str + '|' + str2 + "内置索引文件缺少主模板路径");
                    return null;
                }
            } else if (AHEngine.y()) {
                b5.a.r("AHETemplateInfoManager", str + '|' + str2 + "内置索引文件版本号非数字或版本号小于1");
                return null;
            }
        } else if (AHEngine.y()) {
            b5.a.i("AHETemplateInfoManager", str + '|' + str2 + "无内置");
        }
        return null;
    }

    public final AHETemplateItem g(String str, long j10, AHETemplateItem aHETemplateItem) {
        Collection<String> collection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-554973972")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-554973972", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem});
        }
        if (!m(str, j10, aHETemplateItem)) {
            return null;
        }
        s(str, j10, aHETemplateItem);
        synchronized (this.f14679d) {
            try {
                LinkedList linkedList = (LinkedList) this.f14679d.get(j10).f14682a.get(aHETemplateItem.name);
                if (linkedList != null) {
                    if (linkedList.size() == 0) {
                        return null;
                    }
                    Iterator itDescendingIterator = linkedList.descendingIterator();
                    long j11 = -1;
                    while (itDescendingIterator.hasNext()) {
                        AHETemplateItem aHETemplateItem2 = (AHETemplateItem) itDescendingIterator.next();
                        long j12 = aHETemplateItem2.version;
                        long j13 = aHETemplateItem.version;
                        if (j12 != j13) {
                            if (aHETemplateItem2.isPreset) {
                                j11 = j12;
                            }
                            if (j12 >= j13) {
                                aHETemplateItem2 = null;
                            } else if (j12 < j11) {
                                return null;
                            }
                        }
                        if (aHETemplateItem2 != null && ((collection = aHETemplateItem.skipVersions) == null || !collection.contains(String.valueOf(aHETemplateItem2.version)))) {
                            return aHETemplateItem2;
                        }
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final o5.h i(AHETemplateItem aHETemplateItem, String str) {
        LinkedList linkedList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913808674")) {
            return (o5.h) iSurgeon.surgeon$dispatch("913808674", new Object[]{this, str, aHETemplateItem});
        }
        if (!r5.b.c(aHETemplateItem, str)) {
            return null;
        }
        synchronized (this.f14678c) {
            try {
                Map map = (Map) this.f14678c.get(str);
                if (map == null || map.get(aHETemplateItem.name) == null) {
                    r(aHETemplateItem, str);
                }
                Map map2 = (Map) this.f14678c.get(str);
                if (map2 != null && (linkedList = (LinkedList) map2.get(aHETemplateItem.name)) != null) {
                    if (linkedList.size() == 0) {
                        return null;
                    }
                    Iterator itDescendingIterator = linkedList.descendingIterator();
                    while (itDescendingIterator.hasNext()) {
                        AHETemplateItem aHETemplateItem2 = (AHETemplateItem) itDescendingIterator.next();
                        if (aHETemplateItem2.version == aHETemplateItem.version) {
                            return aHETemplateItem2.packageInfo;
                        }
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final AHETemplateItem j(String str, long j10, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079431142")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-1079431142", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem});
        }
        if (!m(str, j10, aHETemplateItem)) {
            return null;
        }
        s(str, j10, aHETemplateItem);
        synchronized (this.f14679d) {
            try {
                Iterator itDescendingIterator = ((LinkedList) this.f14679d.get(j10).f14682a.get(aHETemplateItem.name)).descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    AHETemplateItem aHETemplateItem2 = (AHETemplateItem) itDescendingIterator.next();
                    if (aHETemplateItem2.isPreset && aHETemplateItem2.version <= aHETemplateItem.version) {
                        return aHETemplateItem2;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final AHETemplateItem k(String str, long j10, AHETemplateItem aHETemplateItem) {
        Collection<String> collection;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-356551221")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-356551221", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem});
        }
        if (!m(str, j10, aHETemplateItem)) {
            return null;
        }
        s(str, j10, aHETemplateItem);
        synchronized (this.f14679d) {
            try {
                Iterator itDescendingIterator = ((LinkedList) this.f14679d.get(j10).f14682a.get(aHETemplateItem.name)).descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    AHETemplateItem aHETemplateItem2 = (AHETemplateItem) itDescendingIterator.next();
                    long j11 = aHETemplateItem2.version;
                    long j12 = aHETemplateItem.version;
                    if (j11 != j12 && (!aHETemplateItem2.isPreset || j11 >= j12)) {
                        aHETemplateItem2 = null;
                    }
                    if (aHETemplateItem2 != null && ((collection = aHETemplateItem.skipVersions) == null || !collection.contains(String.valueOf(aHETemplateItem2.version)))) {
                        return aHETemplateItem2;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean l(LinkedList<AHETemplateItem> linkedList, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1838985874")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1838985874", new Object[]{this, linkedList, aHETemplateItem})).booleanValue();
        }
        if (linkedList == null || aHETemplateItem == null) {
            return false;
        }
        long j10 = aHETemplateItem.version;
        int size = linkedList.size();
        if (size == 0) {
            linkedList.add(aHETemplateItem);
            return true;
        }
        if (j10 > linkedList.getLast().version) {
            linkedList.add(aHETemplateItem);
            return true;
        }
        Iterator<AHETemplateItem> itDescendingIterator = linkedList.descendingIterator();
        itDescendingIterator.next();
        int i10 = size - 2;
        while (itDescendingIterator.hasNext()) {
            if (itDescendingIterator.next().version < j10) {
                linkedList.add(i10 + 1, aHETemplateItem);
                return true;
            }
            i10--;
        }
        linkedList.addFirst(aHETemplateItem);
        return true;
    }

    public final boolean m(String str, long j10, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960640389")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("960640389", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem})).booleanValue();
        }
        return j10 != 0 && r5.b.c(aHETemplateItem, str);
    }

    public final boolean n(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087587504")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1087587504", new Object[]{this, str, aHETemplateItem})).booleanValue();
        }
        if (!r5.b.c(aHETemplateItem, str)) {
            return false;
        }
        StringBuilder sbA = m0.b.a(str);
        sbA.append(aHETemplateItem.getIdentifier());
        String string = sbA.toString();
        synchronized (this.f14681f) {
            try {
                Integer num = this.f14681f.get(string);
                ISurgeon iSurgeon2 = $surgeonFlag;
                int iIntValue = InstrumentAPI.support(iSurgeon2, "1194543345") ? ((Integer) iSurgeon2.surgeon$dispatch("1194543345", new Object[]{this, num})).intValue() : num == null ? 0 : num.intValue();
                if (iIntValue == -1) {
                    return false;
                }
                if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        aHETemplateItem.isPreset = false;
                        return true;
                    }
                    if (iIntValue != 2) {
                        return false;
                    }
                    aHETemplateItem.isPreset = true;
                    return true;
                }
                Map map = (Map) this.f14678c.get(str);
                if (map == null || map.get(aHETemplateItem.name) == null) {
                    r(aHETemplateItem, str);
                }
                Map map2 = (Map) this.f14678c.get(str);
                if (map2 == null) {
                    this.f14681f.put(string, -1);
                    return false;
                }
                LinkedList<AHETemplateItem> linkedList = (LinkedList) map2.get(aHETemplateItem.name);
                if (linkedList != null && !linkedList.isEmpty()) {
                    for (AHETemplateItem aHETemplateItem2 : linkedList) {
                        if (aHETemplateItem2.version == aHETemplateItem.version) {
                            if (aHETemplateItem2.isPreset) {
                                aHETemplateItem.isPreset = true;
                                this.f14681f.put(string, 2);
                            } else {
                                aHETemplateItem.isPreset = false;
                                this.f14681f.put(string, 1);
                            }
                            return true;
                        }
                    }
                    this.f14681f.put(string, -1);
                    return false;
                }
                this.f14681f.put(string, -1);
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "108070152")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("108070152", new Object[]{this, str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && this.f14676a.get(str) == null;
    }

    public final void p(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991412177")) {
            iSurgeon.surgeon$dispatch("-1991412177", new Object[]{this, str, jSONObject});
        } else {
            if (TextUtils.isEmpty(str) || jSONObject == null) {
                return;
            }
            this.f14676a.put(str, jSONObject);
        }
    }

    public final void q(AHETemplateItem aHETemplateItem, String str) {
        HashSet hashSet;
        LinkedList linkedList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773023473")) {
            iSurgeon.surgeon$dispatch("773023473", new Object[]{this, str, aHETemplateItem});
            return;
        }
        if (r5.b.c(aHETemplateItem, str)) {
            synchronized (this.f14678c) {
                try {
                    Map map = (Map) this.f14678c.get(str);
                    if (map == null || map.get(aHETemplateItem.name) == null) {
                        r(aHETemplateItem, str);
                    }
                    Map map2 = (Map) this.f14678c.get(str);
                    if (map2 != null) {
                        LinkedList linkedList2 = (LinkedList) map2.get(aHETemplateItem.name);
                        if (linkedList2 == null) {
                            map2.put(aHETemplateItem.name, new LinkedList());
                        } else {
                            linkedList2.remove(aHETemplateItem);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            synchronized (this.f14681f) {
                this.f14681f.put(str + aHETemplateItem.getIdentifier(), -1);
            }
            synchronized (this.f14680e) {
                try {
                    Set set = (Set) this.f14680e.get(str + aHETemplateItem.name);
                    hashSet = (set == null || set.isEmpty()) ? null : new HashSet(set);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (hashSet != null && !hashSet.isEmpty()) {
                synchronized (this.f14679d) {
                    try {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            a aVar = this.f14679d.get(((Long) it.next()).longValue());
                            if (aVar != null && (linkedList = (LinkedList) aVar.f14682a.get(aHETemplateItem.name)) != null) {
                                linkedList.remove(aHETemplateItem);
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
            d.b().a(aHETemplateItem, str);
        }
    }

    public final void r(AHETemplateItem aHETemplateItem, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958439931")) {
            iSurgeon.surgeon$dispatch("-1958439931", new Object[]{this, str, aHETemplateItem});
            return;
        }
        synchronized (this.f14678c) {
            try {
                Map map = (Map) this.f14678c.get(str);
                if (map == null) {
                    map = new HashMap();
                    this.f14678c.put(str, map);
                }
                if (((LinkedList) map.get(aHETemplateItem.name)) == null) {
                    LinkedList linkedListE = d.b().e(aHETemplateItem, str);
                    AHETemplateItem aHETemplateItemD = d(aHETemplateItem, str);
                    if (aHETemplateItemD != null) {
                        l(linkedListE, aHETemplateItemD);
                    }
                    map.put(aHETemplateItem.name, linkedListE);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void s(String str, long j10, AHETemplateItem aHETemplateItem) {
        LinkedList linkedList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833455016")) {
            iSurgeon.surgeon$dispatch("1833455016", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem});
            return;
        }
        synchronized (this.f14679d) {
            try {
                a aVar = this.f14679d.get(j10);
                if (aVar == null) {
                    aVar = new a();
                    aVar.f14682a = new HashMap();
                    this.f14679d.put(j10, aVar);
                }
                linkedList = (LinkedList) aVar.f14682a.get(aHETemplateItem.name);
                if (linkedList == null) {
                    Map map = (Map) this.f14678c.get(str);
                    if (map == null || map.get(aHETemplateItem.name) == null) {
                        r(aHETemplateItem, str);
                    }
                    Map map2 = (Map) this.f14678c.get(str);
                    if (map2 != null) {
                        LinkedList linkedList2 = (LinkedList) map2.get(aHETemplateItem.name);
                        if (linkedList2 == null) {
                            aVar.f14682a.put(aHETemplateItem.name, new LinkedList());
                        } else {
                            aVar.f14682a.put(aHETemplateItem.name, new LinkedList(linkedList2));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (linkedList == null) {
            synchronized (this.f14680e) {
                try {
                    String str2 = str + aHETemplateItem.name;
                    Set set = (Set) this.f14680e.get(str2);
                    if (set == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j10));
                        this.f14680e.put(str2, hashSet);
                    } else {
                        set.add(Long.valueOf(j10));
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public final void t(String str, long j10, AHETemplateItem aHETemplateItem) {
        HashSet hashSet;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813696568")) {
            iSurgeon.surgeon$dispatch("-813696568", new Object[]{this, str, Long.valueOf(j10), aHETemplateItem});
            return;
        }
        if (m(str, j10, aHETemplateItem)) {
            synchronized (this.f14678c) {
                try {
                    Map map = (Map) this.f14678c.get(str);
                    if (map == null || map.get(aHETemplateItem.name) == null) {
                        r(aHETemplateItem, str);
                    }
                    Map map2 = (Map) this.f14678c.get(str);
                    if (map2 != null) {
                        LinkedList<AHETemplateItem> linkedList = (LinkedList) map2.get(aHETemplateItem.name);
                        if (linkedList == null) {
                            linkedList = new LinkedList<>();
                            map2.put(aHETemplateItem.name, linkedList);
                        }
                        if (!l(linkedList, aHETemplateItem)) {
                            return;
                        }
                    }
                    synchronized (this.f14681f) {
                        this.f14681f.put(str + aHETemplateItem.getIdentifier(), 1);
                    }
                    synchronized (this.f14680e) {
                        try {
                            Set set = (Set) this.f14680e.get(str + aHETemplateItem.name);
                            hashSet = (set == null || set.isEmpty()) ? null : new HashSet(set);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (hashSet == null || hashSet.isEmpty()) {
                        return;
                    }
                    synchronized (this.f14679d) {
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                a aVar = this.f14679d.get(((Long) it.next()).longValue());
                                if (aVar != null) {
                                    l((LinkedList) aVar.f14682a.get(aHETemplateItem.name), aHETemplateItem);
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }
}
