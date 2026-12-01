package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c a;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c b;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c c;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c d;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c e;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c f;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c g;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c h;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c i;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.c> j;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.c> k;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.c> l;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.c> m;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.c> n;

    @NotNull
    public static final Set<kotlin.reflect.jvm.internal.impl.name.c> o;

    @NotNull
    public static final Object p;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c q;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.nullness.Nullable");
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.nullness.NullMarked");
        a = cVar2;
        kotlin.reflect.jvm.internal.impl.name.c cVar3 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.nullness.NullnessUnspecified");
        kotlin.reflect.jvm.internal.impl.name.c cVar4 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.annotations.NonNull");
        kotlin.reflect.jvm.internal.impl.name.c cVar5 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.annotations.Nullable");
        kotlin.reflect.jvm.internal.impl.name.c cVar6 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.annotations.NullMarked");
        b = cVar6;
        kotlin.reflect.jvm.internal.impl.name.c cVar7 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.annotations.NullnessUnspecified");
        kotlin.reflect.jvm.internal.impl.name.c cVar8 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.annotations.NullUnmarked");
        c = cVar8;
        d = new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation.meta.TypeQualifier");
        e = new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation.meta.TypeQualifierNickname");
        f = new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation.meta.TypeQualifierDefault");
        kotlin.reflect.jvm.internal.impl.name.c cVar9 = new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation.Nonnull");
        g = cVar9;
        kotlin.reflect.jvm.internal.impl.name.c cVar10 = new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation.Nullable");
        kotlin.reflect.jvm.internal.impl.name.c cVar11 = new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation.CheckForNull");
        h = new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation.ParametersAreNonnullByDefault");
        i = new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation.ParametersAreNullableByDefault");
        j = kotlin.collections.o.A(new kotlin.reflect.jvm.internal.impl.name.c[]{cVar9, cVar11});
        Set<kotlin.reflect.jvm.internal.impl.name.c> setA = kotlin.collections.o.A(new kotlin.reflect.jvm.internal.impl.name.c[]{a0.h, cVar4, new kotlin.reflect.jvm.internal.impl.name.c("android.annotation.NonNull"), new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.NonNull"), new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.RecentlyNonNull"), new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.NonNull"), new kotlin.reflect.jvm.internal.impl.name.c("com.android.annotations.NonNull"), new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.qual.NonNull"), new kotlin.reflect.jvm.internal.impl.name.c("edu.umd.cs.findbugs.annotations.NonNull"), new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.annotations.NonNull"), new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.rxjava3.annotations.NonNull"), new kotlin.reflect.jvm.internal.impl.name.c("org.eclipse.jdt.annotation.NonNull"), new kotlin.reflect.jvm.internal.impl.name.c("lombok.NonNull")});
        k = setA;
        Set<kotlin.reflect.jvm.internal.impl.name.c> setA2 = kotlin.collections.o.A(new kotlin.reflect.jvm.internal.impl.name.c[]{a0.i, cVar, cVar5, cVar10, cVar11, new kotlin.reflect.jvm.internal.impl.name.c("android.annotation.Nullable"), new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.Nullable"), new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.RecentlyNullable"), new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.Nullable"), new kotlin.reflect.jvm.internal.impl.name.c("com.android.annotations.Nullable"), new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.qual.Nullable"), new kotlin.reflect.jvm.internal.impl.name.c("edu.umd.cs.findbugs.annotations.Nullable"), new kotlin.reflect.jvm.internal.impl.name.c("edu.umd.cs.findbugs.annotations.PossiblyNull"), new kotlin.reflect.jvm.internal.impl.name.c("edu.umd.cs.findbugs.annotations.CheckForNull"), new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.annotations.Nullable"), new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.rxjava3.annotations.Nullable"), new kotlin.reflect.jvm.internal.impl.name.c("org.eclipse.jdt.annotation.Nullable")});
        l = setA2;
        m = kotlin.collections.o.A(new kotlin.reflect.jvm.internal.impl.name.c[]{cVar3, cVar7});
        o0.d(o0.d(o0.d(o0.d(o0.c(o0.c(new LinkedHashSet(), setA), setA2), cVar9), cVar2), cVar6), cVar8);
        n = kotlin.collections.o.A(new kotlin.reflect.jvm.internal.impl.name.c[]{a0.k, a0.l});
        o = kotlin.collections.o.A(new kotlin.reflect.jvm.internal.impl.name.c[]{a0.j, a0.m});
        p = kotlin.collections.i0.i(new Pair(a0.c, qv1.n.a.t), new Pair(a0.d, qv1.n.a.w), new Pair(a0.e, qv1.n.a.m), new Pair(a0.f, qv1.n.a.x));
        q = new kotlin.reflect.jvm.internal.impl.name.c("kotlin.annotations.jvm.UnderMigration");
    }
}
