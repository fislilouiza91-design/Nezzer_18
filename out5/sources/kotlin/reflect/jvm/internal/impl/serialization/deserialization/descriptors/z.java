package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.q0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z extends q0 implements b {

    @NotNull
    public final ProtoBuf$Function E;

    @NotNull
    public final gw1.d F;

    @NotNull
    public final gw1.h G;

    @NotNull
    public final gw1.i H;

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.load.kotlin.q I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i containingDeclaration, @Nullable t0 t0Var, @NotNull rv1.g annotations, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull ProtoBuf$Function proto, @NotNull gw1.d nameResolver, @NotNull gw1.h typeTable, @NotNull gw1.i versionRequirementTable, @Nullable kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar, @Nullable u0 u0Var) {
        super(containingDeclaration, t0Var, annotations, fVar, kind, u0Var == null ? u0.a : u0Var);
        kotlin.jvm.internal.i.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.i.f(annotations, "annotations");
        kotlin.jvm.internal.i.f(kind, "kind");
        kotlin.jvm.internal.i.f(proto, "proto");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(typeTable, "typeTable");
        kotlin.jvm.internal.i.f(versionRequirementTable, "versionRequirementTable");
        this.E = proto;
        this.F = nameResolver;
        this.G = typeTable;
        this.H = versionRequirementTable;
        this.I = qVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    @NotNull
    public final gw1.h A() {
        return this.G;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    @NotNull
    public final gw1.d D() {
        return this.F;
    }

    @Override // tv1.q0, tv1.z
    @NotNull
    public final tv1.z D0(@NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i newOwner, @Nullable kotlin.reflect.jvm.internal.impl.descriptors.t tVar, @NotNull u0 u0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g annotations) {
        kotlin.reflect.jvm.internal.impl.name.f fVar2;
        kotlin.jvm.internal.i.f(newOwner, "newOwner");
        kotlin.jvm.internal.i.f(kind, "kind");
        kotlin.jvm.internal.i.f(annotations, "annotations");
        t0 t0Var = (t0) tVar;
        if (fVar == null) {
            kotlin.reflect.jvm.internal.impl.name.f name = getName();
            kotlin.jvm.internal.i.e(name, "getName(...)");
            fVar2 = name;
        } else {
            fVar2 = fVar;
        }
        z zVar = new z(newOwner, t0Var, annotations, fVar2, kind, this.E, this.F, this.G, this.H, this.I, u0Var);
        zVar.w = this.w;
        return zVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    @Nullable
    public final p E() {
        return this.I;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    public final kotlin.reflect.jvm.internal.impl.protobuf.m X() {
        return this.E;
    }
}
