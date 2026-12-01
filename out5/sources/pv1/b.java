package pv1;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.load.java.a0;
import kotlin.reflect.jvm.internal.impl.name.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSpecialJvmAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialJvmAnnotations.kt\norg/jetbrains/kotlin/SpecialJvmAnnotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1634#2,3:43\n*S KotlinDebug\n*F\n+ 1 SpecialJvmAnnotations.kt\norg/jetbrains/kotlin/SpecialJvmAnnotations\n*L\n22#1:43,3\n*E\n"})
public final class b {

    @NotNull
    public static final LinkedHashSet a;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b b;

    static {
        List<c> listG = r.g(a0.a, a0.h, a0.i, a0.c, a0.d, a0.f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (c topLevelFqName : listG) {
            i.f(topLevelFqName, "topLevelFqName");
            linkedHashSet.add(new kotlin.reflect.jvm.internal.impl.name.b(topLevelFqName.b(), topLevelFqName.a.f()));
        }
        a = linkedHashSet;
        c REPEATABLE_ANNOTATION = a0.g;
        i.e(REPEATABLE_ANNOTATION, "REPEATABLE_ANNOTATION");
        b = new kotlin.reflect.jvm.internal.impl.name.b(REPEATABLE_ANNOTATION.b(), REPEATABLE_ANNOTATION.a.f());
    }
}
