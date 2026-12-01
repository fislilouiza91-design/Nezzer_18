package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nmappingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 mappingUtil.kt\norg/jetbrains/kotlin/builtins/jvm/MappingUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1563#2:25\n1634#2,3:26\n1563#2:29\n1634#2,3:30\n*S KotlinDebug\n*F\n+ 1 mappingUtil.kt\norg/jetbrains/kotlin/builtins/jvm/MappingUtilKt\n*L\n20#1:25\n20#1:26,3\n21#1:29\n21#1:30,3\n*E\n"})
public final class u {
    @NotNull
    public static final f1 a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d from, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.d to) {
        kotlin.jvm.internal.i.f(from, "from");
        kotlin.jvm.internal.i.f(to, "to");
        from.o().size();
        to.o().size();
        g1.a aVar = g1.b;
        List<z0> listO = from.o();
        kotlin.jvm.internal.i.e(listO, "getDeclaredTypeParameters(...)");
        List<z0> list = listO;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((z0) it.next()).g());
        }
        List<z0> listO2 = to.o();
        kotlin.jvm.internal.i.e(listO2, "getDeclaredTypeParameters(...)");
        List<z0> list2 = listO2;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list2));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            n0 n0VarN = ((z0) it2.next()).n();
            kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
            arrayList2.add(sw1.c.a(n0VarN));
        }
        return new f1(i0.p(y.o0(arrayList, arrayList2)));
    }
}
