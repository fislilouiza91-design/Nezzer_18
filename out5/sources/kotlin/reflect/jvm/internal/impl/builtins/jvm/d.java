package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJavaToKotlinClassMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaToKotlinClassMapper.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMapper\n*L\n1#1,80:1\n75#1,3:81\n75#1,3:84\n*S KotlinDebug\n*F\n+ 1 JavaToKotlinClassMapper.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMapper\n*L\n59#1:81,3\n65#1:84,3\n*E\n"})
public final class d {
    @NotNull
    public static kotlin.reflect.jvm.internal.impl.descriptors.d a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar) {
        kotlin.reflect.jvm.internal.impl.name.d dVarG = iw1.h.g(dVar);
        String str = c.a;
        kotlin.reflect.jvm.internal.impl.name.c cVar = c.k.get(dVarG);
        if (cVar != null) {
            return DescriptorUtilsKt.e(dVar).j(cVar);
        }
        throw new IllegalArgumentException("Given class " + dVar + " is not a read-only collection");
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.d b(kotlin.reflect.jvm.internal.impl.name.c cVar, qv1.l builtIns) {
        kotlin.jvm.internal.i.f(builtIns, "builtIns");
        String str = c.a;
        kotlin.reflect.jvm.internal.impl.name.b bVar = c.h.get(cVar.a);
        if (bVar != null) {
            return builtIns.j(bVar.a());
        }
        return null;
    }
}
