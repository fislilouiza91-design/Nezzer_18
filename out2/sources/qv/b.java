package qv;

import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.photopicker.m;
import d61.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Object a;

        @NotNull
        public final EmptyList b;

        public a(@NotNull Map map, @NotNull EmptyList emptyList) {
            i.f(emptyList, "forceTemplateList");
            this.a = map;
            this.b = emptyList;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, com.ahe.android.hybridengine.template.download.AHETemplateItem>] */
        @NotNull
        public final Map<String, AHETemplateItem> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1902868929") ? (Map) iSurgeon.surgeon$dispatch("1902868929", new Object[]{this}) : this.a;
        }

        @NotNull
        public final List<AHETemplateItem> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "441430928") ? (List) iSurgeon.surgeon$dispatch("441430928", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-847230523")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-847230523", new Object[]{this, obj})).booleanValue();
            }
            if (this != obj) {
                if (obj instanceof a) {
                    a aVar = (a) obj;
                    if (this.a.equals(aVar.a) && i.a(this.b, aVar.b)) {
                    }
                }
                return false;
            }
            return true;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-728078468") ? ((Integer) iSurgeon.surgeon$dispatch("-728078468", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "617333768")) {
                return (String) iSurgeon.surgeon$dispatch("617333768", new Object[]{this});
            }
            return "FilterResult(aheTemplateMap=" + this.a + ", forceTemplateList=" + this.b + ')';
        }
    }

    public static l a(Map map, x0 x0Var, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-381617180")) {
            return (l) iSurgeon.surgeon$dispatch("-381617180", new Object[]{map, x0Var, eVar});
        }
        i.f(map, "$templateMap");
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                AHETemplateItem aHETemplateItem = (AHETemplateItem) ((Map.Entry) it.next()).getValue();
                AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItem);
                if (aHETemplateItemF == null || aHETemplateItemF.version != aHETemplateItem.version) {
                    arrayList.add(aHETemplateItem);
                }
            }
            if (arrayList.isEmpty()) {
                e eVar2 = e.a;
                if (eVar2.f()) {
                    String str = "[AHETpl] updateFlow all " + map.size() + " templates already cached, skip download";
                    StringBuilder sb = new StringBuilder();
                    sb.append("HomeFlowLog_New");
                    sb.append(": ");
                    sb.append("[AHETpl] updateFlow all " + map.size() + " templates already cached, skip download");
                    System.out.println((Object) sb.toString());
                    if (eVar2.g()) {
                        eVar2.a().add(str);
                    }
                }
                return l.a;
            }
            e eVar3 = e.a;
            if (eVar3.f()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[AHETpl] updateFlow async download ");
                sb2.append(arrayList.size());
                sb2.append('/');
                sb2.append(map.size());
                sb2.append(" template(s): ");
                List<AHETemplateItem> listF0 = y.f0(arrayList, 5);
                ArrayList arrayList2 = new ArrayList(s.m(listF0));
                for (AHETemplateItem aHETemplateItem2 : listF0) {
                    arrayList2.add(aHETemplateItem2.name + '@' + aHETemplateItem2.version);
                }
                sb2.append(arrayList2);
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("HomeFlowLog_New");
                sb3.append(": ");
                StringBuilder sb4 = new StringBuilder();
                sb4.append("[AHETpl] updateFlow async download ");
                sb4.append(arrayList.size());
                sb4.append('/');
                sb4.append(map.size());
                sb4.append(" template(s): ");
                List<AHETemplateItem> listF1 = y.f0(arrayList, 5);
                ArrayList arrayList3 = new ArrayList(s.m(listF1));
                for (AHETemplateItem aHETemplateItem3 : listF1) {
                    arrayList3.add(aHETemplateItem3.name + '@' + aHETemplateItem3.version);
                }
                sb4.append(arrayList3);
                sb3.append(sb4.toString());
                System.out.println((Object) sb3.toString());
                if (eVar3.g()) {
                    eVar3.a().add(string);
                }
            }
            AHEngine aHEngineH = x0Var.h();
            if (aHEngineH == null) {
                return null;
            }
            aHEngineH.k(arrayList);
            return l.a;
        } catch (Exception e) {
            if (e.a.f()) {
                System.out.println((Object) m.a(e, new StringBuilder("[AHETpl] download failed: "), new StringBuilder("HomeFlowLog_New: ")));
            }
            return l.a;
        }
    }

    public final void b(@Nullable final x0 x0Var, @NotNull final Map<String, ? extends AHETemplateItem> map, @NotNull List<? extends AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074530008")) {
            iSurgeon.surgeon$dispatch("-2074530008", new Object[]{this, x0Var, map, list});
            return;
        }
        i.f(map, "templateMap");
        i.f(list, "forceTemplateList");
        if (!map.isEmpty()) {
            if (x0Var != null) {
                d61.e.b().b(new f.a() { // from class: qv.a
                    public final Object run(f.b bVar) {
                        return b.a(map, x0Var, (f.e) bVar);
                    }
                });
                return;
            } else {
                if (e.a.f()) {
                    System.out.println((Object) "HomeFlowLog_New: [AHETpl] updateFlow downloadAheTemplate skip: AHEngineRouter null");
                    return;
                }
                return;
            }
        }
        e eVar = e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [AHETpl] updateFlow downloadAheTemplate skip: templateMap empty");
            if (eVar.g()) {
                eVar.a().add("[AHETpl] updateFlow downloadAheTemplate skip: templateMap empty");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.util.HashMap] */
    @NotNull
    public final a c(@Nullable List list, @Nullable List list2, @Nullable d dVar) {
        ?? E;
        AHETemplateItem aHETemplateItem;
        Object next;
        Object next2;
        String floorName;
        String floorVersion;
        String floorVersion2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582765407")) {
            return (a) iSurgeon.surgeon$dispatch("1582765407", new Object[]{this, list, list2, dVar});
        }
        List list3 = list;
        if (list3 == null || list3.isEmpty()) {
            return new a(i0.e(), EmptyList.INSTANCE);
        }
        if (list2 != null) {
            E = new HashMap();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                lt.d dVar2 = (lt.d) it.next();
                if (dVar2 != null && (floorName = dVar2.getFloorName()) != null && (floorVersion = dVar2.getFloorVersion()) != null && !w.E(floorVersion) && (floorVersion2 = dVar2.getFloorVersion()) != null) {
                    E.put(floorName, Long.valueOf(Long.parseLong(floorVersion2)));
                }
            }
        } else {
            E = i0.e();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AHETemplateItem aHETemplateItem2 = (AHETemplateItem) it2.next();
            String str = aHETemplateItem2.name;
            if (str != null) {
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(aHETemplateItem2);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            List list4 = (List) entry.getValue();
            Long l = (Long) E.get(str2);
            if (l != null) {
                List list5 = list4;
                Iterator it3 = list5.iterator();
                do {
                    next = null;
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (((AHETemplateItem) next2).version != l.longValue());
                aHETemplateItem = (AHETemplateItem) next2;
                if (aHETemplateItem == null) {
                    Iterator it4 = list5.iterator();
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (it4.hasNext()) {
                            long j = ((AHETemplateItem) next).version;
                            do {
                                Object next3 = it4.next();
                                long j2 = ((AHETemplateItem) next3).version;
                                if (j < j2) {
                                    next = next3;
                                    j = j2;
                                }
                            } while (it4.hasNext());
                        }
                    }
                    aHETemplateItem = (AHETemplateItem) next;
                    if (aHETemplateItem == null) {
                        aHETemplateItem = (AHETemplateItem) y.G(list4);
                    }
                }
            } else {
                aHETemplateItem = (AHETemplateItem) y.G(list4);
            }
            if (l != null && aHETemplateItem.version != l.longValue() && e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb2 = new StringBuilder("[AHETpl] filter mismatch name=");
                sb2.append(str2);
                sb2.append(" expectedV=");
                sb2.append(l);
                sb2.append(" pickedV=");
                sb2.append(aHETemplateItem.version);
                sb2.append(" candidates=");
                List list6 = list4;
                ArrayList arrayList2 = new ArrayList(s.m(list6));
                Iterator it5 = list6.iterator();
                while (it5.hasNext()) {
                    arrayList2.add(Long.valueOf(((AHETemplateItem) it5.next()).version));
                }
                sb2.append(arrayList2);
                sb.append(sb2.toString());
                System.out.println((Object) sb.toString());
            }
            linkedHashMap2.put(str2, aHETemplateItem);
        }
        return new a(linkedHashMap2, EmptyList.INSTANCE);
    }
}
