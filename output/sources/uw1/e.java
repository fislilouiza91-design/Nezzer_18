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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public c<T> f71068a;

    public static String c(c cVar, int i12, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Race condition happened, the size of ArrayMap is " + i12 + " but it isn't an `" + str + '`');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder("Type: ");
        sb3.append(cVar.getClass());
        sb2.append(sb3.toString());
        sb2.append('\n');
        StringBuilder sb4 = new StringBuilder();
        ConcurrentHashMap<String, Integer> concurrentHashMap = c1.f59463b.f71057a;
        sb4.append("[\n");
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(cVar));
        int i13 = 0;
        for (T t7 : cVar) {
            int i14 = i13 + 1;
            T t12 = null;
            if (i13 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            for (T t13 : concurrentHashMap.entrySet()) {
                if (((Number) ((Map.Entry) t13).getValue()).intValue() == i13) {
                    t12 = t13;
                    break;
                }
            }
            sb4.append("  " + ((Map.Entry) t12) + '[' + i13 + "]: " + t7);
            sb4.append('\n');
            arrayList.add(sb4);
            i13 = i14;
        }
        sb2.append("Content: " + z0.b(sb4, "]", '\n'));
        sb2.append('\n');
        return sb2.toString();
    }

    @Override // uw1.a
    @NotNull
    public final c<T> a() {
        return this.f71068a;
    }
}
