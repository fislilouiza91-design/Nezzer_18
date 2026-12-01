package kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o implements kotlin.reflect.jvm.internal.impl.serialization.deserialization.i {

    @NotNull
    public final vv1.g a;

    @NotNull
    public final n b;

    public o(@NotNull n nVar, @NotNull vv1.g gVar) {
        this.a = gVar;
        this.b = nVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.i
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.h a(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        kotlin.jvm.internal.i.f(classId, "classId");
        n nVar = this.b;
        nVar.c().c.getClass();
        v vVarA = u.a(this.a, classId, gw1.c.g);
        if (vVarA == null) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f.a(((vv1.f) vVarA).a).equals(classId);
        return nVar.f(vVarA);
    }
}
