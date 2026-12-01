package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b implements z0 {

    @NotNull
    public final z0 a;

    @NotNull
    public final g b;
    public final int c;

    public b(@NotNull z0 z0Var, @NotNull g declarationDescriptor, int i) {
        kotlin.jvm.internal.i.f(declarationDescriptor, "declarationDescriptor");
        this.a = z0Var;
        this.b = declarationDescriptor;
        this.c = i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.n H() {
        kotlin.reflect.jvm.internal.impl.storage.n nVarH = this.a.H();
        kotlin.jvm.internal.i.e(nVarH, "getStorageManager(...)");
        return nVarH;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public final boolean L() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f, kotlin.reflect.jvm.internal.impl.descriptors.i
    /* JADX INFO: renamed from: a */
    public final f z0() {
        return this.a.z0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final i d() {
        return this.b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.l
    @NotNull
    public final u0 f() {
        u0 u0VarF = this.a.f();
        kotlin.jvm.internal.i.e(u0VarF, "getSource(...)");
        return u0VarF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0, kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.e1 g() {
        kotlin.reflect.jvm.internal.impl.types.e1 e1VarG = this.a.g();
        kotlin.jvm.internal.i.e(e1VarG, "getTypeConstructor(...)");
        return e1VarG;
    }

    @Override // rv1.a
    @NotNull
    public final rv1.g getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public final int getIndex() {
        return this.a.getIndex() + this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f getName() {
        kotlin.reflect.jvm.internal.impl.name.f name = this.a.getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.types.e0> getUpperBounds() {
        List<kotlin.reflect.jvm.internal.impl.types.e0> upperBounds = this.a.getUpperBounds();
        kotlin.jvm.internal.i.e(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    @NotNull
    public final Variance i() {
        Variance varianceI = this.a.i();
        kotlin.jvm.internal.i.e(varianceI, "getVariance(...)");
        return varianceI;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 n() {
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarN = this.a.n();
        kotlin.jvm.internal.i.e(n0VarN, "getDefaultType(...)");
        return n0VarN;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0
    public final boolean t() {
        return this.a.t();
    }

    @NotNull
    public final String toString() {
        return this.a + "[inner-copy]";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(k<R, D> kVar, D d) {
        return (R) this.a.v(kVar, d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    /* JADX INFO: renamed from: a */
    public final i z0() {
        return this.a.z0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.z0, kotlin.reflect.jvm.internal.impl.descriptors.f, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final z0 z0() {
        return this.a.z0();
    }
}
