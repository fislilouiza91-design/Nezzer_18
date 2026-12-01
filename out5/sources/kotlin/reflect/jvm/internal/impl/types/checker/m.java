package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements l {

    @NotNull
    public final f.a c;

    @NotNull
    public final e d;

    @NotNull
    public final OverridingUtil e;

    public m(f.a kotlinTypeRefiner) {
        e.a kotlinTypePreparator = e.a.a;
        kotlin.jvm.internal.i.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.i.f(kotlinTypePreparator, "kotlinTypePreparator");
        this.c = kotlinTypeRefiner;
        this.d = kotlinTypePreparator;
        this.e = new OverridingUtil(OverridingUtil.f, kotlinTypeRefiner, kotlinTypePreparator);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.l
    @NotNull
    public final OverridingUtil a() {
        return this.e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.l
    @NotNull
    public final f b() {
        return this.c;
    }

    public final boolean c(@NotNull e0 a, @NotNull e0 b) {
        kotlin.jvm.internal.i.f(a, "a");
        kotlin.jvm.internal.i.f(b, "b");
        return kotlin.reflect.jvm.internal.impl.types.f.e(a.a(false, null, this.d, this.c, 6), a.I0(), b.I0());
    }

    public final boolean d(@NotNull e0 subtype, @NotNull e0 supertype) {
        kotlin.jvm.internal.i.f(subtype, "subtype");
        kotlin.jvm.internal.i.f(supertype, "supertype");
        return kotlin.reflect.jvm.internal.impl.types.f.i(kotlin.reflect.jvm.internal.impl.types.f.a, a.a(true, null, this.d, this.c, 6), subtype.I0(), supertype.I0());
    }
}
