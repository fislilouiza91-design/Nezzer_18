package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import dw1.n1;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.i;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.q;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.load.java.a0;
import kotlin.reflect.jvm.internal.impl.storage.j;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qv1.l;
import qv1.p;
import tv1.m0;
import tv1.o0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class e extends m0 implements a {
    public final boolean A;

    @Nullable
    public final Pair<kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<?>, ?> B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull i iVar, @NotNull rv1.g gVar, @NotNull Modality modality, @NotNull q qVar, boolean z, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull u0 u0Var, @Nullable n0 n0Var, @NotNull CallableMemberDescriptor.Kind kind, boolean z2, @Nullable Pair<kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<?>, ?> pair) {
        super(iVar, n0Var, gVar, modality, qVar, z, fVar, kind, u0Var, false, false, false, false, false);
        if (iVar == null) {
            Z(0);
            throw null;
        }
        if (gVar == null) {
            Z(1);
            throw null;
        }
        if (modality == null) {
            Z(2);
            throw null;
        }
        if (qVar == null) {
            Z(3);
            throw null;
        }
        if (fVar == null) {
            Z(4);
            throw null;
        }
        if (u0Var == null) {
            Z(5);
            throw null;
        }
        if (kind == null) {
            Z(6);
            throw null;
        }
        this.A = z2;
        this.B = pair;
    }

    @NotNull
    public static e J0(@NotNull i iVar, @NotNull zv1.g gVar, @NotNull Modality modality, @NotNull q qVar, boolean z, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull bw1.a aVar, boolean z2) {
        if (iVar == null) {
            Z(7);
            throw null;
        }
        if (modality == null) {
            Z(9);
            throw null;
        }
        if (fVar == null) {
            Z(11);
            throw null;
        }
        if (aVar != null) {
            return new e(iVar, gVar, modality, qVar, z, fVar, aVar, null, CallableMemberDescriptor.Kind.DECLARATION, z2, null);
        }
        Z(12);
        throw null;
    }

    public static /* synthetic */ void Z(int i) {
        String str = i != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 21 ? 3 : 2];
        switch (i) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = OfficialTabModelKey.NAME;
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // tv1.m0
    @NotNull
    public final m0 F0(@NotNull i iVar, @NotNull Modality modality, @NotNull q qVar, @Nullable n0 n0Var, @NotNull CallableMemberDescriptor.Kind kind, @NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        u0.a aVar = u0.a;
        if (iVar == null) {
            Z(13);
            throw null;
        }
        if (modality == null) {
            Z(14);
            throw null;
        }
        if (qVar == null) {
            Z(15);
            throw null;
        }
        if (kind == null) {
            Z(16);
            throw null;
        }
        if (fVar == null) {
            Z(17);
            throw null;
        }
        return new e(iVar, getAnnotations(), modality, qVar, this.f, fVar, aVar, n0Var, kind, this.A, this.B);
    }

    @Override // tv1.m0
    public final void H0(@NotNull e0 e0Var) {
    }

    @Override // tv1.y0, kotlin.reflect.jvm.internal.impl.descriptors.a
    public final boolean Y() {
        return false;
    }

    @Override // tv1.m0, kotlin.reflect.jvm.internal.impl.descriptors.g1
    public final boolean isConst() {
        e0 type = getType();
        if (!this.A) {
            return false;
        }
        kotlin.jvm.internal.i.f(type, "type");
        if (((!l.G(type) && !p.a(type)) || p1.e(type)) && !l.H(type)) {
            return false;
        }
        dw1.f fVar = n1.a;
        kotlin.reflect.jvm.internal.impl.name.c ENHANCED_NULLABILITY_ANNOTATION = a0.p;
        kotlin.jvm.internal.i.e(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return !kotlin.reflect.jvm.internal.impl.types.checker.b.a.t(type, ENHANCED_NULLABILITY_ANNOTATION) || l.H(type);
    }

    @Override // tv1.m0, kotlin.reflect.jvm.internal.impl.descriptors.a
    @Nullable
    public final <V> V m0(kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<V> interfaceC0093a) {
        Pair<kotlin.reflect.jvm.internal.impl.descriptors.a.InterfaceC0093a<?>, ?> pair = this.B;
        if (pair == null || !pair.getFirst().equals(interfaceC0093a)) {
            return null;
        }
        return (V) pair.getSecond();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    @NotNull
    public final a o0(@Nullable e0 e0Var, @NotNull ArrayList arrayList, @NotNull e0 e0Var2, @Nullable Pair pair) {
        e0 e0Var3;
        tv1.n0 n0Var;
        o0 o0Var;
        n0 n0VarZ0 = z0() == this ? null : z0();
        e eVar = new e(d(), getAnnotations(), p(), getVisibility(), this.f, getName(), f(), n0VarZ0, getKind(), this.A, pair);
        tv1.n0 n0Var2 = this.w;
        if (n0Var2 != null) {
            tv1.n0 n0Var3 = new tv1.n0(eVar, n0Var2.getAnnotations(), n0Var2.p(), n0Var2.getVisibility(), n0Var2.e, n0Var2.f, n0Var2.i, getKind(), n0VarZ0 == null ? null : n0VarZ0.getGetter(), n0Var2.f());
            n0Var3.l = n0Var2.l;
            e0Var3 = e0Var2;
            n0Var3.m = e0Var3;
            n0Var = n0Var3;
        } else {
            e0Var3 = e0Var2;
            n0Var = null;
        }
        o0 o0Var2 = this.x;
        if (o0Var2 != null) {
            o0Var = new o0(eVar, o0Var2.getAnnotations(), o0Var2.p(), o0Var2.getVisibility(), o0Var2.e, o0Var2.f, o0Var2.i, getKind(), n0VarZ0 == null ? null : n0VarZ0.getSetter(), o0Var2.f());
            o0Var.l = o0Var.l;
            f1 f1Var = o0Var2.e().get(0);
            if (f1Var == null) {
                o0.Z(6);
                throw null;
            }
            o0Var.m = f1Var;
        } else {
            o0Var = null;
        }
        eVar.G0(n0Var, o0Var, this.y, this.z);
        kv1.a<j<kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>>> aVar = this.h;
        if (aVar != null) {
            eVar.z0(this.g, aVar);
        }
        eVar.v0(k());
        eVar.I0(e0Var3, getTypeParameters(), this.t, e0Var != null ? iw1.g.h(this, e0Var, rv1.g.a.a) : null, EmptyList.INSTANCE);
        return eVar;
    }
}
