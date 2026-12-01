package jw1;

import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qv1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements b {

    @NotNull
    public final i1 a;

    @Nullable
    public k b;

    public c(@NotNull i1 projection) {
        i.f(projection, "projection");
        this.a = projection;
        projection.b();
        Variance variance = Variance.INVARIANT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.descriptors.f b() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    public final boolean c() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @NotNull
    public final List<z0> getParameters() {
        return EmptyList.INSTANCE;
    }

    @Override // jw1.b
    @NotNull
    public final i1 getProjection() {
        return this.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @NotNull
    public final Collection<e0> getSupertypes() {
        i1 i1Var = this.a;
        e0 type = i1Var.b() == Variance.OUT_VARIANCE ? i1Var.getType() : j().o();
        i.c(type);
        return q.b(type);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.e1
    @NotNull
    public final l j() {
        l lVarJ = this.a.getType().F0().j();
        i.e(lVarJ, "getBuiltIns(...)");
        return lVarJ;
    }

    @NotNull
    public final String toString() {
        return "CapturedTypeConstructor(" + this.a + ')';
    }
}
