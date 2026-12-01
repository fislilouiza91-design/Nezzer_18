package jw1;

import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import org.jetbrains.annotations.NotNull;
import rv1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends l1 {

    @NotNull
    public final l1 b;

    public e(@NotNull l1 l1Var) {
        this.b = l1Var;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean a() {
        return this.b.a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean b() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    @NotNull
    public final g c(@NotNull g annotations) {
        i.f(annotations, "annotations");
        return this.b.c(annotations);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final i1 d(e0 e0Var) {
        i1 i1VarD = this.b.d(e0Var);
        if (i1VarD == null) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        return f.a(i1VarD, fVarB instanceof z0 ? (z0) fVarB : null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    public final boolean e() {
        return this.b.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.l1
    @NotNull
    public final e0 f(@NotNull e0 topLevelType, @NotNull Variance position) {
        i.f(topLevelType, "topLevelType");
        i.f(position, "position");
        return this.b.f(topLevelType, position);
    }
}
