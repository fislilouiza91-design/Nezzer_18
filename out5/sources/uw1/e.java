package uw1;

import aa0.z0;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.c1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nAttributeArrayOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttributeArrayOwner.kt\norg/jetbrains/kotlin/util/AttributeArrayOwner\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,103:1\n1573#2:104\n1604#2,3:105\n295#2,2:108\n1607#2:110\n*S KotlinDebug\n*F\n+ 1 AttributeArrayOwner.kt\norg/jetbrains/kotlin/util/AttributeArrayOwner\n*L\n76#1:104\n76#1:105,3\n77#1:108,2\n76#1:110\n*E\n"})
public abstract class e<K, T> extends a<K, T> {

    @NotNull
    public c<T> a;

    public static String c(c cVar, int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Race condition happened, the size of ArrayMap is " + i + " but it isn't an `" + str + '`');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("Type: ");
        sb2.append(cVar.getClass());
        sb.append(sb2.toString());
        sb.append('\n');
        StringBuilder sb3 = new StringBuilder();
        ConcurrentHashMap<String, Integer> concurrentHashMap = c1.b.a;
        sb3.append("[\n");
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(cVar));
        int i2 = 0;
        for (T t : cVar) {
            int i3 = i2 + 1;
            T t2 = null;
            if (i2 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            for (T t3 : concurrentHashMap.entrySet()) {
                if (((Number) ((Map.Entry) t3).getValue()).intValue() == i2) {
                    t2 = t3;
                    break;
                }
            }
            sb3.append("  " + ((Map.Entry) t2) + '[' + i2 + "]: " + t);
            sb3.append('\n');
            arrayList.add(sb3);
            i2 = i3;
        }
        sb.append("Content: " + z0.b(sb3, "]", '\n'));
        sb.append('\n');
        return sb.toString();
    }

    @Override // uw1.a
    @NotNull
    public final c<T> a() {
        return this.a;
    }
}
