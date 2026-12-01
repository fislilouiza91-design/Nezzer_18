package kotlin.reflect.jvm.internal.impl.name;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nStandardClassIds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIdsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,300:1\n1193#2,2:301\n1267#2,4:303\n*S KotlinDebug\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIdsKt\n*L\n299#1:301,2\n299#1:303,4\n*E\n"})
public final class j {
    public static final b a(String str) {
        c cVar = i.a;
        return new b(i.a, f.i(str));
    }

    public static final b b(String str) {
        c cVar = i.a;
        return new b(i.c, f.i(str));
    }

    public static final LinkedHashMap c(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iA = h0.a(s.m(setEntrySet));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            Pair pair = new Pair(entry.getValue(), entry.getKey());
            linkedHashMap2.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap2;
    }

    public static final b d(f fVar) {
        c cVar = i.a;
        b bVar = i.k;
        return new b(bVar.a, f.i(fVar.d().concat(bVar.f().d())));
    }

    public static final b e(String str) {
        c cVar = i.a;
        return new b(i.b, f.i(str));
    }

    public static final b f(b bVar) {
        c cVar = i.a;
        return new b(i.a, f.i("U".concat(bVar.f().d())));
    }
}
