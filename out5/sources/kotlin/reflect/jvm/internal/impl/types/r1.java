package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nTypeWithEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeWithEnhancement.kt\norg/jetbrains/kotlin/types/TypeWithEnhancementKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n1563#2:170\n1634#2,3:171\n1740#2,3:174\n*S KotlinDebug\n*F\n+ 1 TypeWithEnhancement.kt\norg/jetbrains/kotlin/types/TypeWithEnhancementKt\n*L\n97#1:170\n97#1:171,3\n112#1:174,3\n*E\n"})
public final class r1 {
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final e0 a(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        if (e0Var instanceof q1) {
            return ((q1) e0Var).Z();
        }
        return null;
    }

    @NotNull
    public static final s1 b(@NotNull s1 s1Var, @NotNull e0 origin) {
        kotlin.jvm.internal.i.f(s1Var, "<this>");
        kotlin.jvm.internal.i.f(origin, "origin");
        return c(s1Var, a(origin));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final s1 c(@NotNull s1 s1Var, @Nullable e0 e0Var) {
        kotlin.jvm.internal.i.f(s1Var, "<this>");
        if (s1Var instanceof q1) {
            return c(((q1) s1Var).z0(), e0Var);
        }
        if (e0Var == null || e0Var.equals(s1Var)) {
            return s1Var;
        }
        if (s1Var instanceof n0) {
            return new q0((n0) s1Var, e0Var);
        }
        if (s1Var instanceof x) {
            return new z((x) s1Var, e0Var);
        }
        throw new NoWhenBranchMatchedException();
    }
}
