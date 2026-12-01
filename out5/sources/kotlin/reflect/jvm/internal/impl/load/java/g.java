package kotlin.reflect.jvm.internal.impl.load.java;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nBuiltinSpecialProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/BuiltinSpecialProperties\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,50:1\n1563#2:51\n1634#2,3:52\n1504#2:55\n1534#2,3:56\n1537#2,3:66\n1252#2,4:71\n1563#2:78\n1634#2,3:79\n384#3,7:59\n465#3:69\n415#3:70\n153#4,3:75\n*S KotlinDebug\n*F\n+ 1 BuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/BuiltinSpecialProperties\n*L\n31#1:51\n31#1:52,3\n32#1:55\n32#1:56,3\n32#1:66,3\n33#1:71,4\n42#1:78\n42#1:79,3\n32#1:59,7\n33#1:69\n33#1:70\n37#1:75,3\n*E\n"})
public final class g {

    @NotNull
    public static final Object a;

    @NotNull
    public static final LinkedHashMap b;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.c> c;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.f> d;

    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Object, java.util.Map] */
    static {
        kotlin.reflect.jvm.internal.impl.name.d dVar = qv1.n.a.j;
        Pair pair = new Pair(dVar.a(kotlin.reflect.jvm.internal.impl.name.f.i(OfficialTabModelKey.NAME)).g(), qv1.n.d);
        Pair pair2 = new Pair(dVar.a(kotlin.reflect.jvm.internal.impl.name.f.i("ordinal")).g(), kotlin.reflect.jvm.internal.impl.name.f.i("ordinal"));
        Pair pair3 = new Pair(com.google.android.gms.common.internal.w.a("size", qv1.n.a.C), kotlin.reflect.jvm.internal.impl.name.f.i("size"));
        kotlin.reflect.jvm.internal.impl.name.c cVar = qv1.n.a.G;
        Map mapI = kotlin.collections.i0.i(pair, pair2, pair3, new Pair(com.google.android.gms.common.internal.w.a("size", cVar), kotlin.reflect.jvm.internal.impl.name.f.i("size")), new Pair(qv1.n.a.e.a(kotlin.reflect.jvm.internal.impl.name.f.i("length")).g(), kotlin.reflect.jvm.internal.impl.name.f.i("length")), new Pair(com.google.android.gms.common.internal.w.a("keys", cVar), kotlin.reflect.jvm.internal.impl.name.f.i("keySet")), new Pair(com.google.android.gms.common.internal.w.a("values", cVar), kotlin.reflect.jvm.internal.impl.name.f.i("values")), new Pair(com.google.android.gms.common.internal.w.a("entries", cVar), kotlin.reflect.jvm.internal.impl.name.f.i("entrySet")), new Pair(com.google.android.gms.common.internal.w.a("size", qv1.n.a.a0), kotlin.reflect.jvm.internal.impl.name.f.i("length")), new Pair(com.google.android.gms.common.internal.w.a("size", qv1.n.a.b0), kotlin.reflect.jvm.internal.impl.name.f.i("length")), new Pair(com.google.android.gms.common.internal.w.a("size", qv1.n.a.c0), kotlin.reflect.jvm.internal.impl.name.f.i("length")));
        a = mapI;
        Set<Map.Entry> setEntrySet = mapI.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(kotlin.collections.s.m(setEntrySet));
        for (Map.Entry entry : setEntrySet) {
            arrayList.add(new Pair(((kotlin.reflect.jvm.internal.impl.name.c) entry.getKey()).a.f(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair4 : arrayList) {
            kotlin.reflect.jvm.internal.impl.name.f fVar = (kotlin.reflect.jvm.internal.impl.name.f) pair4.getSecond();
            Object arrayList2 = linkedHashMap.get(fVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(fVar, arrayList2);
            }
            ((List) arrayList2).add((kotlin.reflect.jvm.internal.impl.name.f) pair4.getFirst());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kotlin.collections.h0.a(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), kotlin.collections.y.B((Iterable) entry2.getValue()));
        }
        b = linkedHashMap2;
        ?? r0 = a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : r0.entrySet()) {
            String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
            kotlin.reflect.jvm.internal.impl.name.b bVarF = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f(((kotlin.reflect.jvm.internal.impl.name.c) entry3.getKey()).b().a);
            kotlin.jvm.internal.i.c(bVarF);
            linkedHashSet.add(bVarF.a().a((kotlin.reflect.jvm.internal.impl.name.f) entry3.getValue()));
        }
        Set<kotlin.reflect.jvm.internal.impl.name.c> setKeySet = a.keySet();
        c = setKeySet;
        ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(setKeySet));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList3.add(((kotlin.reflect.jvm.internal.impl.name.c) it.next()).a.f());
        }
        d = kotlin.collections.y.m0(arrayList3);
    }
}
