package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nFakePureImplementationsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FakePureImplementationsProvider.kt\norg/jetbrains/kotlin/load/java/FakePureImplementationsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,38:1\n1299#2,4:39\n11228#3:43\n11563#3,3:44\n126#4:47\n153#4,3:48\n*S KotlinDebug\n*F\n+ 1 FakePureImplementationsProvider.kt\norg/jetbrains/kotlin/load/java/FakePureImplementationsProvider\n*L\n18#1:39,4\n36#1:43\n36#1:44,3\n32#1:47\n32#1:48,3\n*E\n"})
public final class n {

    @NotNull
    public static final LinkedHashMap a;

    @NotNull
    public static final Map<kotlin.reflect.jvm.internal.impl.name.c, kotlin.reflect.jvm.internal.impl.name.c> b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a = linkedHashMap;
        b(kotlin.reflect.jvm.internal.impl.name.i.t, a("java.util.ArrayList", "java.util.LinkedList"));
        b(kotlin.reflect.jvm.internal.impl.name.i.u, a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        b(kotlin.reflect.jvm.internal.impl.name.i.v, a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("java.util.function.Function");
        b(new kotlin.reflect.jvm.internal.impl.name.b(cVar.b(), cVar.a.f()), a("java.util.function.UnaryOperator"));
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c("java.util.function.BiFunction");
        b(new kotlin.reflect.jvm.internal.impl.name.b(cVar2.b(), cVar2.a.f()), a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(new Pair(((kotlin.reflect.jvm.internal.impl.name.b) entry.getKey()).a(), ((kotlin.reflect.jvm.internal.impl.name.b) entry.getValue()).a()));
        }
        b = kotlin.collections.i0.p(arrayList);
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c(str);
            arrayList.add(new kotlin.reflect.jvm.internal.impl.name.b(cVar.b(), cVar.a.f()));
        }
        return arrayList;
    }

    public static void b(kotlin.reflect.jvm.internal.impl.name.b bVar, ArrayList arrayList) {
        for (Object obj : arrayList) {
            a.put(obj, bVar);
        }
    }
}
