package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nflexibleTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 flexibleTypes.kt\norg/jetbrains/kotlin/types/FlexibleTypesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n295#2:175\n1740#2,3:176\n296#2:179\n1563#2:180\n1634#2,3:181\n1563#2:184\n1634#2,3:185\n*S KotlinDebug\n*F\n+ 1 flexibleTypes.kt\norg/jetbrains/kotlin/types/FlexibleTypesKt\n*L\n50#1:175\n51#1:176,3\n50#1:179\n62#1:180\n62#1:181,3\n65#1:184\n65#1:185,3\n*E\n"})
public final class a0 {
    public static final boolean a(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        return e0Var.I0() instanceof x;
    }

    @NotNull
    public static final n0 b(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        s1 s1VarI0 = e0Var.I0();
        if (s1VarI0 instanceof x) {
            return ((x) s1VarI0).b;
        }
        if (s1VarI0 instanceof n0) {
            return (n0) s1VarI0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final n0 c(@NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(e0Var, "<this>");
        s1 s1VarI0 = e0Var.I0();
        if (s1VarI0 instanceof x) {
            return ((x) s1VarI0).c;
        }
        if (s1VarI0 instanceof n0) {
            return (n0) s1VarI0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
