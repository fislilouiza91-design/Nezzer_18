package qw1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.k;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.p0;
import kotlin.reflect.jvm.internal.impl.descriptors.q;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.m0;
import tv1.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements n0 {
    public final /* synthetic */ m0 a;

    public e() {
        i iVar = i.a;
        m0 m0VarE0 = m0.E0(i.c, Modality.OPEN, p.e, true, kotlin.reflect.jvm.internal.impl.name.f.k(ErrorEntity.ERROR_PROPERTY.getDebugText()), CallableMemberDescriptor.Kind.DECLARATION, u0.a);
        g gVar = i.e;
        EmptyList emptyList = EmptyList.INSTANCE;
        m0VarE0.I0(gVar, emptyList, null, null, emptyList);
        this.a = m0VarE0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final q0 G() {
        return this.a.t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g1
    public final boolean I() {
        return this.a.f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final q0 J() {
        return this.a.u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @Nullable
    public final w K() {
        return this.a.z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean R() {
        this.a.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean Y() {
        this.a.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final n0 z0() {
        n0 n0VarZ0 = this.a.z0();
        kotlin.jvm.internal.i.e(n0VarZ0, "getOriginal(...)");
        return n0VarZ0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.w0
    public final n0 b(@NotNull TypeSubstitutor substitutor) {
        kotlin.jvm.internal.i.f(substitutor, "substitutor");
        return this.a.b(substitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean b0() {
        return this.a.p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = this.a.d();
        kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
        return iVarD;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<f1> e() {
        this.a.e();
        List<f1> list = Collections.EMPTY_LIST;
        kotlin.jvm.internal.i.e(list, "getValueParameters(...)");
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.l
    @NotNull
    public final u0 f() {
        u0 u0VarF = this.a.f();
        kotlin.jvm.internal.i.e(u0VarF, "getSource(...)");
        return u0VarF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g1
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> f0() {
        return this.a.f0();
    }

    @Override // rv1.a
    @NotNull
    public final rv1.g getAnnotations() {
        rv1.g annotations = this.a.getAnnotations();
        kotlin.jvm.internal.i.e(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @Nullable
    public final tv1.n0 getGetter() {
        return this.a.w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor.Kind getKind() {
        CallableMemberDescriptor.Kind kind = this.a.getKind();
        kotlin.jvm.internal.i.e(kind, "getKind(...)");
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f getName() {
        kotlin.reflect.jvm.internal.impl.name.f name = this.a.getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final e0 getReturnType() {
        return this.a.getReturnType();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @Nullable
    public final p0 getSetter() {
        return this.a.x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.e1
    @NotNull
    public final e0 getType() {
        e0 type = this.a.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        return type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<z0> getTypeParameters() {
        return this.a.getTypeParameters();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final q getVisibility() {
        q visibility = this.a.getVisibility();
        kotlin.jvm.internal.i.e(visibility, "getVisibility(...)");
        return visibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g1
    public final boolean isConst() {
        return this.a.o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean isExternal() {
        return this.a.isExternal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final Collection<? extends n0> k() {
        Collection<? extends n0> collectionK = this.a.k();
        kotlin.jvm.internal.i.e(collectionK, "getOverriddenDescriptors(...)");
        return collectionK;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    public final CallableMemberDescriptor k0(kotlin.reflect.jvm.internal.impl.descriptors.d dVar, Modality modality, n nVar, CallableMemberDescriptor.Kind kind) {
        return this.a.k0(dVar, modality, nVar, kind);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final <V> V m0(kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<V> interfaceC0093a) {
        this.a.getClass();
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    @NotNull
    public final Modality p() {
        Modality modalityP = this.a.p();
        kotlin.jvm.internal.i.e(modalityP, "getModality(...)");
        return modalityP;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @Nullable
    public final w p0() {
        return this.a.y;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final List<q0> q0() {
        List<q0> listQ0 = this.a.q0();
        kotlin.jvm.internal.i.e(listQ0, "getContextReceiverParameters(...)");
        return listQ0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g1
    public final boolean r0() {
        return this.a.n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    @NotNull
    public final ArrayList s() {
        return this.a.s();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(k<R, D> kVar, D d) {
        m0 m0Var = this.a;
        m0Var.getClass();
        return (R) kVar.i(m0Var, d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    public final void v0(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        this.a.k = collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.n0
    public final boolean x() {
        return this.a.r;
    }
}
