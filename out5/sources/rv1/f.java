package rv1;

import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.reflect.jvm.internal.impl.resolve.constants.v;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f a = kotlin.reflect.jvm.internal.impl.name.f.i("message");

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f b = kotlin.reflect.jvm.internal.impl.name.f.i("replaceWith");

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f c = kotlin.reflect.jvm.internal.impl.name.f.i("level");

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f d = kotlin.reflect.jvm.internal.impl.name.f.i("expression");

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.f e = kotlin.reflect.jvm.internal.impl.name.f.i("imports");

    @NotNull
    public static final k a(@NotNull qv1.l lVar, @NotNull String message, @NotNull String replaceWith, @NotNull String str) {
        kotlin.jvm.internal.i.f(lVar, "<this>");
        kotlin.jvm.internal.i.f(message, "message");
        kotlin.jvm.internal.i.f(replaceWith, "replaceWith");
        k kVar = new k(lVar, qv1.n.a.o, i0.i(new Pair(d, new v(replaceWith)), new Pair(e, new kotlin.reflect.jvm.internal.impl.resolve.constants.b(EmptyList.INSTANCE, new e(lVar)))));
        kotlin.reflect.jvm.internal.impl.name.c cVar = qv1.n.a.m;
        Pair pair = new Pair(a, new v(message));
        Pair pair2 = new Pair(b, new kotlin.reflect.jvm.internal.impl.resolve.constants.a(kVar));
        kotlin.reflect.jvm.internal.impl.name.c topLevelFqName = qv1.n.a.n;
        kotlin.jvm.internal.i.f(topLevelFqName, "topLevelFqName");
        return new k(lVar, cVar, i0.i(pair, pair2, new Pair(c, new kotlin.reflect.jvm.internal.impl.resolve.constants.k(new kotlin.reflect.jvm.internal.impl.name.b(topLevelFqName.b(), topLevelFqName.a.f()), kotlin.reflect.jvm.internal.impl.name.f.i(str)))));
    }
}
