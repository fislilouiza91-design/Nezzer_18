package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.c1;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.f0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.n1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 extends tv1.f implements q {

    @NotNull
    public final ProtoBuf$TypeAlias j;

    @NotNull
    public final gw1.d k;

    @NotNull
    public final gw1.h l;

    @NotNull
    public final gw1.i m;

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.load.kotlin.q n;
    public n0 o;
    public n0 p;
    public List<? extends z0> q;
    public n0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(@NotNull LockBasedStorageManager storageManager, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i containingDeclaration, @NotNull rv1.g gVar, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.n visibility, @NotNull ProtoBuf$TypeAlias proto, @NotNull gw1.d nameResolver, @NotNull gw1.h typeTable, @NotNull gw1.i versionRequirementTable, @Nullable kotlin.reflect.jvm.internal.impl.load.kotlin.q qVar) {
        super(storageManager, containingDeclaration, gVar, fVar, visibility);
        kotlin.jvm.internal.i.f(storageManager, "storageManager");
        kotlin.jvm.internal.i.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.i.f(visibility, "visibility");
        kotlin.jvm.internal.i.f(proto, "proto");
        kotlin.jvm.internal.i.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.i.f(typeTable, "typeTable");
        kotlin.jvm.internal.i.f(versionRequirementTable, "versionRequirementTable");
        this.j = proto;
        this.k = nameResolver;
        this.l = typeTable;
        this.m = versionRequirementTable;
        this.n = qVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    @NotNull
    public final gw1.h A() {
        return this.l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.y0
    @NotNull
    public final n0 C() {
        n0 n0Var = this.p;
        if (n0Var != null) {
            return n0Var;
        }
        kotlin.jvm.internal.i.o("expandedType");
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    @NotNull
    public final gw1.d D() {
        return this.k;
    }

    public final void D0(@NotNull List<? extends z0> declaredTypeParameters, @NotNull n0 underlyingType, @NotNull n0 expandedType) {
        nw1.j jVarQ;
        kotlin.jvm.internal.i.f(declaredTypeParameters, "declaredTypeParameters");
        kotlin.jvm.internal.i.f(underlyingType, "underlyingType");
        kotlin.jvm.internal.i.f(expandedType, "expandedType");
        this.g = declaredTypeParameters;
        this.o = underlyingType;
        this.p = expandedType;
        this.q = c1.b(this);
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarR = r();
        if (dVarR == null || (jVarQ = dVarR.Q()) == null) {
            jVarQ = nw1.j.b.b;
        }
        f0 f0Var = new f0(this, 1);
        qw1.g gVar = p1.a;
        this.r = qw1.i.f(this) ? qw1.i.c(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, toString()) : p1.l(g(), jVarQ, f0Var);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    @Nullable
    public final p E() {
        return this.n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q
    public final kotlin.reflect.jvm.internal.impl.protobuf.m X() {
        return this.j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.w0
    public final kotlin.reflect.jvm.internal.impl.descriptors.j b(TypeSubstitutor substitutor) {
        kotlin.jvm.internal.i.f(substitutor, "substitutor");
        if (substitutor.a.e()) {
            return this;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = d();
        kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
        rv1.g annotations = getAnnotations();
        kotlin.jvm.internal.i.e(annotations, "<get-annotations>(...)");
        kotlin.reflect.jvm.internal.impl.name.f name = getName();
        kotlin.jvm.internal.i.e(name, "getName(...)");
        a0 a0Var = new a0(this.e, iVarD, annotations, name, this.f, this.j, this.k, this.l, this.m, this.n);
        List<z0> listO = o();
        n0 n0VarL0 = l0();
        Variance variance = Variance.INVARIANT;
        a0Var.D0(listO, n1.a(substitutor.h(n0VarL0, variance)), n1.a(substitutor.h(C(), variance)));
        return a0Var;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.y0
    @NotNull
    public final n0 l0() {
        n0 n0Var = this.o;
        if (n0Var != null) {
            return n0Var;
        }
        kotlin.jvm.internal.i.o("underlyingType");
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final n0 n() {
        n0 n0Var = this.r;
        if (n0Var != null) {
            return n0Var;
        }
        kotlin.jvm.internal.i.o("defaultTypeImpl");
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.y0
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.d r() {
        if (i0.a(C())) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = C().F0().b();
        if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d) {
            return (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB;
        }
        return null;
    }

    @Override // tv1.f
    @NotNull
    public final List<z0> z0() {
        List list = this.q;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.i.o("typeConstructorParameters");
        throw null;
    }
}
