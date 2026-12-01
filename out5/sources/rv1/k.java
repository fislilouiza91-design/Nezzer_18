package rv1;

import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class k implements c {

    @NotNull
    public final qv1.l a;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c b;

    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> c;

    @NotNull
    public final Object d;

    public k(@NotNull qv1.l builtIns, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull Map map) {
        kotlin.jvm.internal.i.f(builtIns, "builtIns");
        kotlin.jvm.internal.i.f(fqName, "fqName");
        this.a = builtIns;
        this.b = fqName;
        this.c = map;
        this.d = kotlin.f.a(LazyThreadSafetyMode.PUBLICATION, new j(this));
    }

    @Override // rv1.c
    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a() {
        return this.c;
    }

    @Override // rv1.c
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        return this.b;
    }

    @Override // rv1.c
    @NotNull
    public final u0 f() {
        return u0.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.e] */
    @Override // rv1.c
    @NotNull
    public final e0 getType() {
        Object value = this.d.getValue();
        kotlin.jvm.internal.i.e(value, "getValue(...)");
        return (e0) value;
    }
}
