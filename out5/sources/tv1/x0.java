package tv1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nValueParameterDescriptorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueParameterDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ValueParameterDescriptorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1563#2:135\n1634#2,3:136\n*S KotlinDebug\n*F\n+ 1 ValueParameterDescriptorImpl.kt\norg/jetbrains/kotlin/descriptors/impl/ValueParameterDescriptorImpl\n*L\n129#1:135\n129#1:136,3\n*E\n"})
public class x0 extends y0 implements f1 {
    public final int f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.types.e0 j;

    @NotNull
    public final f1 k;

    public static final class a extends x0 {

        @NotNull
        public final kotlin.e l;

        public a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.t tVar, @Nullable f1 f1Var, int i, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var, boolean z, boolean z2, boolean z3, @Nullable kotlin.reflect.jvm.internal.impl.types.e0 e0Var2, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var, @NotNull kv1.a aVar) {
            super(tVar, f1Var, i, gVar, fVar, e0Var, z, z2, z3, e0Var2, u0Var);
            this.l = kotlin.f.b(aVar);
        }

        @Override // tv1.x0, kotlin.reflect.jvm.internal.impl.descriptors.f1
        @NotNull
        public final f1 B(@NotNull kotlin.reflect.jvm.internal.impl.builtins.functions.d dVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, int i) {
            rv1.g annotations = getAnnotations();
            kotlin.jvm.internal.i.e(annotations, "<get-annotations>(...)");
            kotlin.reflect.jvm.internal.impl.types.e0 type = getType();
            kotlin.jvm.internal.i.e(type, "getType(...)");
            boolean zT0 = t0();
            kotlin.reflect.jvm.internal.impl.descriptors.u0.a aVar = kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
            w0 w0Var = new w0(this);
            return new a(dVar, null, i, annotations, fVar, type, zT0, this.h, this.i, this.j, aVar, w0Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a containingDeclaration, @Nullable f1 f1Var, int i, @NotNull rv1.g annotations, @NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull kotlin.reflect.jvm.internal.impl.types.e0 outType, boolean z, boolean z2, boolean z3, @Nullable kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.u0 source) {
        super(containingDeclaration, annotations, name, outType, source);
        kotlin.jvm.internal.i.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.i.f(annotations, "annotations");
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(outType, "outType");
        kotlin.jvm.internal.i.f(source, "source");
        this.f = i;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = e0Var;
        this.k = f1Var == null ? this : f1Var;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f1
    @NotNull
    public f1 B(@NotNull kotlin.reflect.jvm.internal.impl.builtins.functions.d dVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, int i) {
        rv1.g annotations = getAnnotations();
        kotlin.jvm.internal.i.e(annotations, "<get-annotations>(...)");
        kotlin.reflect.jvm.internal.impl.types.e0 type = getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        boolean zT0 = t0();
        kotlin.reflect.jvm.internal.impl.descriptors.u0.a aVar = kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
        return new x0(dVar, null, i, annotations, fVar, type, zT0, this.h, this.i, this.j, aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g1
    public final boolean I() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.w0
    public final kotlin.reflect.jvm.internal.impl.descriptors.j b(TypeSubstitutor substitutor) {
        kotlin.jvm.internal.i.f(substitutor, "substitutor");
        if (substitutor.a.e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g1
    public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.resolve.constants.g f0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f1
    public final boolean g0() {
        return this.i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f1
    public final int getIndex() {
        return this.f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q getVisibility() {
        kotlin.reflect.jvm.internal.impl.descriptors.p.i LOCAL = kotlin.reflect.jvm.internal.impl.descriptors.p.f;
        kotlin.jvm.internal.i.e(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f1
    public final boolean i0() {
        return this.h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final Collection<f1> k() {
        Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.a> collectionK = d().k();
        kotlin.jvm.internal.i.e(collectionK, "getOverriddenDescriptors(...)");
        Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.a> collection = collectionK;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(collection));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((kotlin.reflect.jvm.internal.impl.descriptors.a) it.next()).e().get(this.f));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f1
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.types.e0 n0() {
        return this.j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f1
    public final boolean t0() {
        return this.g && ((CallableMemberDescriptor) d()).getKind().isReal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.e(this, d);
    }

    @Override // tv1.p, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.a d() {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = super.d();
        kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (kotlin.reflect.jvm.internal.impl.descriptors.a) iVarD;
    }

    @Override // tv1.p
    @NotNull
    /* JADX INFO: renamed from: a */
    public final f1 z0() {
        f1 f1Var = this.k;
        return f1Var == this ? this : f1Var.z0();
    }
}
