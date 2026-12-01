package tv1;

import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nTypeAliasConstructorDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,238:1\n1#2:239\n1563#3:240\n1634#3,3:241\n*S KotlinDebug\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl\n*L\n87#1:240\n87#1:241,3\n*E\n"})
public final class u0 extends z implements s0 {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.n E;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.y0 F;

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.storage.j G;

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.c H;
    public static final /* synthetic */ kotlin.reflect.l<Object>[] J = {kotlin.jvm.internal.l.a.property1(new PropertyReference1Impl(u0.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0))};

    @NotNull
    public static final a I = new a();

    @SourceDebugExtension({"SMAP\nTypeAliasConstructorDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,238:1\n1573#2:239\n1604#2,4:240\n*S KotlinDebug\n*F\n+ 1 TypeAliasConstructorDescriptor.kt\norg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptorImpl$Companion\n*L\n209#1:239\n209#1:240,4\n*E\n"})
    public static final class a {
    }

    public u0(kotlin.reflect.jvm.internal.impl.storage.n nVar, kotlin.reflect.jvm.internal.impl.descriptors.y0 y0Var, kotlin.reflect.jvm.internal.impl.descriptors.c cVar, s0 s0Var, rv1.g gVar, CallableMemberDescriptor.Kind kind, kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var) {
        super(kind, y0Var, s0Var, u0Var, kotlin.reflect.jvm.internal.impl.name.h.e, gVar);
        this.E = nVar;
        this.F = y0Var;
        this.s = y0Var.R();
        this.G = nVar.c(new t0(this, cVar));
        this.H = cVar;
    }

    @Override // tv1.z
    public final z D0(CallableMemberDescriptor.Kind kind, kotlin.reflect.jvm.internal.impl.descriptors.i newOwner, kotlin.reflect.jvm.internal.impl.descriptors.t tVar, kotlin.reflect.jvm.internal.impl.descriptors.u0 u0Var, kotlin.reflect.jvm.internal.impl.name.f fVar, rv1.g annotations) {
        kotlin.jvm.internal.i.f(newOwner, "newOwner");
        kotlin.jvm.internal.i.f(kind, "kind");
        kotlin.jvm.internal.i.f(annotations, "annotations");
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind != kind2) {
            CallableMemberDescriptor.Kind kind3 = CallableMemberDescriptor.Kind.SYNTHESIZED;
        }
        return new u0(this.E, this.F, this.H, this, annotations, kind2, u0Var);
    }

    @Override // tv1.s0
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.c M() {
        return this.H;
    }

    @Override // tv1.z
    @NotNull
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public final s0 k0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d newOwner, @NotNull Modality modality, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.n visibility, @NotNull CallableMemberDescriptor.Kind kind) {
        kotlin.jvm.internal.i.f(newOwner, "newOwner");
        kotlin.jvm.internal.i.f(visibility, "visibility");
        kotlin.jvm.internal.i.f(kind, "kind");
        z.a aVarH0 = H0(TypeSubstitutor.b);
        aVarH0.b = newOwner;
        aVarH0.c = modality;
        aVarH0.d = visibility;
        aVarH0.f = kind;
        aVarH0.m = false;
        kotlin.reflect.jvm.internal.impl.descriptors.m mVarE0 = aVarH0.x.E0(aVarH0);
        kotlin.jvm.internal.i.d(mVarE0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (s0) mVarE0;
    }

    @Override // tv1.z, tv1.p
    @NotNull
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public final s0 z0() {
        kotlin.reflect.jvm.internal.impl.descriptors.t tVarZ0 = super.z0();
        kotlin.jvm.internal.i.d(tVarZ0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (s0) tVarZ0;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t, kotlin.reflect.jvm.internal.impl.descriptors.w0
    @Nullable
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public final u0 b(@NotNull TypeSubstitutor substitutor) {
        kotlin.jvm.internal.i.f(substitutor, "substitutor");
        kotlin.reflect.jvm.internal.impl.descriptors.t tVarB = super.b(substitutor);
        kotlin.jvm.internal.i.d(tVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        u0 u0Var = (u0) tVarB;
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var = u0Var.g;
        kotlin.jvm.internal.i.c(e0Var);
        kotlin.reflect.jvm.internal.impl.descriptors.c cVarB = this.H.z0().b(TypeSubstitutor.d(e0Var));
        if (cVarB == null) {
            return null;
        }
        u0Var.H = cVarB;
        return u0Var;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.h
    public final boolean U() {
        return this.H.U();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.h
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d V() {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarV = this.H.V();
        kotlin.jvm.internal.i.e(dVarV, "getConstructedClass(...)");
        return dVarV;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t, kotlin.reflect.jvm.internal.impl.descriptors.w0
    public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.descriptors.h b(TypeSubstitutor typeSubstitutor) {
        throw null;
    }

    @Override // tv1.p, kotlin.reflect.jvm.internal.impl.descriptors.i
    public final kotlin.reflect.jvm.internal.impl.descriptors.g d() {
        return this.F;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.a
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.e0 getReturnType() {
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var = this.g;
        kotlin.jvm.internal.i.c(e0Var);
        return e0Var;
    }

    @Override // tv1.p, kotlin.reflect.jvm.internal.impl.descriptors.i
    public final kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        return this.F;
    }
}
