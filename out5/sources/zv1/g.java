package zv1;

import java.util.Iterator;
import kotlin.collections.y;
import kotlin.sequences.s;
import kotlin.sequences.t;
import kotlin.sequences.v;
import kotlin.sequences.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g implements rv1.g {

    @NotNull
    public final k a;

    @NotNull
    public final cw1.d b;
    public final boolean c;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.h<cw1.a, rv1.c> d;

    public g(@NotNull k c, @NotNull cw1.d annotationOwner, boolean z) {
        kotlin.jvm.internal.i.f(c, "c");
        kotlin.jvm.internal.i.f(annotationOwner, "annotationOwner");
        this.a = c;
        this.b = annotationOwner;
        this.c = z;
        this.d = c.a.a.f(new f(this));
    }

    @Override // rv1.g
    public final boolean S(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return rv1.g.b.b(this, cVar);
    }

    @Override // rv1.g
    @Nullable
    public final rv1.c i(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        rv1.c cVarInvoke;
        kotlin.jvm.internal.i.f(fqName, "fqName");
        cw1.d dVar = this.b;
        cw1.a aVarI = dVar.i(fqName);
        if (aVarI != null && (cVarInvoke = this.d.invoke(aVarI)) != null) {
            return cVarInvoke;
        }
        kotlin.reflect.jvm.internal.impl.name.f fVar = yv1.e.a;
        return yv1.e.a(fqName, dVar, this.a);
    }

    @Override // rv1.g
    public final boolean isEmpty() {
        return this.b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<rv1.c> iterator() {
        cw1.d dVar = this.b;
        x xVarJ = v.j(y.y(dVar.getAnnotations()), this.d);
        kotlin.reflect.jvm.internal.impl.name.f fVar = yv1.e.a;
        return new kotlin.sequences.e.a(v.g(s.b(kotlin.collections.o.i(new kotlin.sequences.i[]{xVarJ, kotlin.collections.o.i(new Object[]{yv1.e.a(qv1.n.a.m, dVar, this.a)})})), new t()));
    }
}
