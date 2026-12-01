package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends tv1.k implements b {

    @NotNull
    public final ProtoBuf$Constructor F;

    @NotNull
    public final gw1.d G;

    @NotNull
    public final gw1.h H;

    @NotNull
    public final gw1.i I;

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.load.kotlin.q J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d containingDeclaration, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.h hVar, @NotNull rv1.g annotations, boolean z, @NotNull CallableMemberDescriptor.Kind kind, @NotNull ProtoBuf$Constructor proto, @NotNull gw1.d nameResolver, @NotNull gw1.h typeTable, @NotNull gw1.i versionRequirementTable, @Nullable kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar, @Nullable u0 u0Var) {
        super(containingDeclaration, hVar, annotations, z, kind, u0Var == null ? u0.a : u0Var);
        kotlin.jvm.internal.i.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.i.f(annotations, "annotations");
        kotlin.jvm.internal.i.f(kind, "kind");
        kotlin.jvm.internal.i.f(proto, "proto");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(typeTable, "typeTable");
        kotlin.jvm.internal.i.f(versionRequirementTable, "versionRequirementTable");
        this.F = proto;
        this.G = nameResolver;
        this.H = typeTable;
        this.I = versionRequirementTable;
        this.J = qVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    @NotNull
    public final gw1.h A() {
        return this.H;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    @NotNull
    public final gw1.d D() {
        return this.G;
    }

    @Override // tv1.k, tv1.z
    public final /* bridge */ /* synthetic */ tv1.z D0(CallableMemberDescriptor.Kind kind, kotlin.reflect.jvm.internal.impl.descriptors.i iVar, kotlin.reflect.jvm.internal.impl.descriptors.t tVar, u0 u0Var, kotlin.reflect.jvm.internal.impl.name.f fVar, rv1.g gVar) {
        return Q0(iVar, tVar, kind, gVar, u0Var);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    @Nullable
    public final p E() {
        return this.J;
    }

    @Override // tv1.k
    /* JADX INFO: renamed from: M0 */
    public final /* bridge */ /* synthetic */ tv1.k D0(CallableMemberDescriptor.Kind kind, kotlin.reflect.jvm.internal.impl.descriptors.i iVar, kotlin.reflect.jvm.internal.impl.descriptors.t tVar, u0 u0Var, kotlin.reflect.jvm.internal.impl.name.f fVar, rv1.g gVar) {
        return Q0(iVar, tVar, kind, gVar, u0Var);
    }

    @NotNull
    public final c Q0(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i newOwner, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.t tVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull rv1.g annotations, @NotNull u0 u0Var) {
        kotlin.jvm.internal.i.f(newOwner, "newOwner");
        kotlin.jvm.internal.i.f(kind, "kind");
        kotlin.jvm.internal.i.f(annotations, "annotations");
        c cVar = new c((kotlin.reflect.jvm.internal.impl.descriptors.d) newOwner, (kotlin.reflect.jvm.internal.impl.descriptors.h) tVar, annotations, this.E, kind, this.F, this.G, this.H, this.I, this.J, u0Var);
        cVar.w = this.w;
        return cVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    public final kotlin.reflect.jvm.internal.impl.protobuf.m X() {
        return this.F;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean isExternal() {
        return false;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean isInline() {
        return false;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean isSuspend() {
        return false;
    }

    @Override // tv1.z, kotlin.reflect.jvm.internal.impl.descriptors.t
    public final boolean y() {
        return false;
    }
}
