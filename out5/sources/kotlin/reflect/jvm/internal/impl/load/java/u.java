package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nJavaNullabilityAnnotationSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaNullabilityAnnotationSettings.kt\norg/jetbrains/kotlin/load/java/JavaNullabilityAnnotationSettingsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
public final class u {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c a;

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c[] b;

    @NotNull
    public static final d0 c;

    @NotNull
    public static final v d;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.nullness");
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.annotations");
        a = cVar2;
        kotlin.reflect.jvm.internal.impl.name.c cVar3 = new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.rxjava3.annotations");
        kotlin.reflect.jvm.internal.impl.name.c cVar4 = new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.compatqual");
        String str = cVar3.a.a;
        b = new kotlin.reflect.jvm.internal.impl.name.c[]{new kotlin.reflect.jvm.internal.impl.name.c(android.taobao.windvane.jsbridge.api.d.b(str, ".Nullable")), new kotlin.reflect.jvm.internal.impl.name.c(android.taobao.windvane.jsbridge.api.d.b(str, ".NonNull"))};
        kotlin.reflect.jvm.internal.impl.name.c cVar5 = new kotlin.reflect.jvm.internal.impl.name.c("org.jetbrains.annotations");
        v vVar = v.d;
        Pair pair = new Pair(cVar5, vVar);
        Pair pair2 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation"), vVar);
        Pair pair3 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("android.support.annotation"), vVar);
        Pair pair4 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("android.annotation"), vVar);
        Pair pair5 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("com.android.annotations"), vVar);
        Pair pair6 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("org.eclipse.jdt.annotation"), vVar);
        Pair pair7 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.qual"), vVar);
        Pair pair8 = new Pair(cVar4, vVar);
        Pair pair9 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation"), vVar);
        Pair pair10 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("edu.umd.cs.findbugs.annotations"), vVar);
        Pair pair11 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.annotations"), vVar);
        kotlin.reflect.jvm.internal.impl.name.c cVar6 = new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        Pair pair12 = new Pair(cVar6, new v(reportLevel, 4));
        Pair pair13 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.RecentlyNonNull"), new v(reportLevel, 4));
        Pair pair14 = new Pair(new kotlin.reflect.jvm.internal.impl.name.c("lombok"), vVar);
        kotlin.d dVar = new kotlin.d(2, 1, 0);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        c = new d0(kotlin.collections.i0.i(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, new Pair(cVar, new v(reportLevel, dVar, reportLevel2)), new Pair(cVar2, new v(reportLevel, new kotlin.d(2, 1, 0), reportLevel2)), new Pair(cVar3, new v(reportLevel, new kotlin.d(1, 8, 0), reportLevel2))));
        d = new v(reportLevel, 4);
    }
}
