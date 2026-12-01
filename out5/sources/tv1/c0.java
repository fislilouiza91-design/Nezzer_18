package tv1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.d1;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c0 extends d0 {
    public final d0 a;
    public final TypeSubstitutor b;
    public TypeSubstitutor c;
    public ArrayList d;
    public ArrayList e;
    public kotlin.reflect.jvm.internal.impl.types.l f;

    public c0(d0 d0Var, TypeSubstitutor typeSubstitutor) {
        this.a = d0Var;
        this.b = typeSubstitutor;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    public static /* synthetic */ void w0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10 || i == 13 || i == 23) ? 3 : 2];
        if (i == 2) {
            objArr[0] = "typeArguments";
        } else if (i == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i == 8) {
            objArr[0] = "typeArguments";
        } else if (i == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i == 2 || i == 3 || i == 5 || i == 6 || i == 8 || i == 10) {
            objArr[2] = "getMemberScope";
        } else if (i == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i != 2 && i != 3 && i != 5 && i != 6 && i != 8 && i != 10 && i != 13 && i != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean B0() {
        return this.a.B0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 C0() {
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final nw1.j N() {
        nw1.j jVarN = this.a.N();
        if (jVarN != null) {
            return jVarN;
        }
        w0(28);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @Nullable
    public final d1<kotlin.reflect.jvm.internal.impl.types.n0> O() {
        d1<kotlin.reflect.jvm.internal.impl.types.n0> d1VarO = this.a.O();
        if (d1VarO == null) {
            return null;
        }
        boolean z = d1VarO instanceof kotlin.reflect.jvm.internal.impl.descriptors.u;
        TypeSubstitutor typeSubstitutor = this.b;
        if (z) {
            kotlin.reflect.jvm.internal.impl.descriptors.u uVar = (kotlin.reflect.jvm.internal.impl.descriptors.u) d1VarO;
            kotlin.reflect.jvm.internal.impl.types.n0 n0Var = (kotlin.reflect.jvm.internal.impl.types.n0) uVar.b;
            if (n0Var != null && !typeSubstitutor.a.e()) {
                n0Var = (kotlin.reflect.jvm.internal.impl.types.n0) z0().j(n0Var, Variance.INVARIANT);
            }
            return new kotlin.reflect.jvm.internal.impl.descriptors.u(uVar.a, n0Var);
        }
        if (!(d1VarO instanceof kotlin.reflect.jvm.internal.impl.descriptors.a0)) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList<Pair> arrayList = ((kotlin.reflect.jvm.internal.impl.descriptors.a0) d1VarO).a;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(arrayList));
        for (Pair pair : arrayList) {
            kotlin.reflect.jvm.internal.impl.name.f fVar = (kotlin.reflect.jvm.internal.impl.name.f) pair.component1();
            kotlin.reflect.jvm.internal.impl.types.n0 n0Var2 = (kotlin.reflect.jvm.internal.impl.types.n0) ((rw1.e) pair.component2());
            if (n0Var2 != null && !typeSubstitutor.a.e()) {
                n0Var2 = (kotlin.reflect.jvm.internal.impl.types.n0) z0().j(n0Var2, Variance.INVARIANT);
            }
            arrayList2.add(new Pair(fVar, n0Var2));
        }
        return new kotlin.reflect.jvm.internal.impl.descriptors.a0(arrayList2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final nw1.j Q() {
        return a0(DescriptorUtilsKt.i(iw1.h.d(this.a)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean R() {
        return this.a.R();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.q0> S() {
        List<kotlin.reflect.jvm.internal.impl.descriptors.q0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        w0(17);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean T() {
        return this.a.T();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean W() {
        return this.a.W();
    }

    @Override // tv1.d0
    @NotNull
    public final nw1.j Z(@NotNull l1 l1Var, @NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar) {
        if (fVar == null) {
            w0(6);
            throw null;
        }
        nw1.j jVarZ = this.a.Z(l1Var, fVar);
        if (!this.b.a.e()) {
            return new nw1.q(jVarZ, z0());
        }
        if (jVarZ != null) {
            return jVarZ;
        }
        w0(7);
        throw null;
    }

    @Override // tv1.d0
    @NotNull
    public final nw1.j a0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.f fVar) {
        if (fVar == null) {
            w0(13);
            throw null;
        }
        nw1.j jVarA0 = this.a.a0(fVar);
        if (!this.b.a.e()) {
            return new nw1.q(jVarA0, z0());
        }
        if (jVarA0 != null) {
            return jVarA0;
        }
        w0(14);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.w0
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.j b(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor != null) {
            return typeSubstitutor.a.e() ? this : new c0(this, TypeSubstitutor.f(typeSubstitutor.g(), z0().g()));
        }
        w0(23);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean b0() {
        return this.a.b0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i d() {
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = this.a.d();
        if (iVarD != null) {
            return iVarD;
        }
        w0(22);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final nw1.j d0() {
        nw1.j jVarD0 = this.a.d0();
        if (jVarD0 != null) {
            return jVarD0;
        }
        w0(15);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final kotlin.reflect.jvm.internal.impl.descriptors.d e0() {
        return this.a.e0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.l
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.u0 f() {
        return kotlin.reflect.jvm.internal.impl.descriptors.u0.a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final e1 g() {
        e1 e1VarG = this.a.g();
        if (this.b.a.e()) {
            if (e1VarG != null) {
                return e1VarG;
            }
            w0(0);
            throw null;
        }
        if (this.f == null) {
            TypeSubstitutor typeSubstitutorZ0 = z0();
            Collection<kotlin.reflect.jvm.internal.impl.types.e0> supertypes = e1VarG.getSupertypes();
            ArrayList arrayList = new ArrayList(supertypes.size());
            Iterator<kotlin.reflect.jvm.internal.impl.types.e0> it = supertypes.iterator();
            while (it.hasNext()) {
                arrayList.add(typeSubstitutorZ0.j(it.next(), Variance.INVARIANT));
            }
            this.f = new kotlin.reflect.jvm.internal.impl.types.l(this, this.d, arrayList, LockBasedStorageManager.e);
        }
        kotlin.reflect.jvm.internal.impl.types.l lVar = this.f;
        if (lVar != null) {
            return lVar;
        }
        w0(1);
        throw null;
    }

    @Override // rv1.a
    @NotNull
    public final rv1.g getAnnotations() {
        rv1.g annotations = this.a.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        w0(19);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final ClassKind getKind() {
        ClassKind kind = this.a.getKind();
        if (kind != null) {
            return kind;
        }
        w0(25);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f getName() {
        kotlin.reflect.jvm.internal.impl.name.f name = this.a.getName();
        if (name != null) {
            return name;
        }
        w0(20);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.x, kotlin.reflect.jvm.internal.impl.descriptors.m
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.q getVisibility() {
        kotlin.reflect.jvm.internal.impl.descriptors.q visibility = this.a.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        w0(27);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> h() {
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> collectionH = this.a.h();
        ArrayList arrayList = new ArrayList(collectionH.size());
        for (kotlin.reflect.jvm.internal.impl.descriptors.c cVar : collectionH) {
            arrayList.add(((kotlin.reflect.jvm.internal.impl.descriptors.c) cVar.y0().l(cVar.z0()).m(cVar.p()).g(cVar.getVisibility()).q(cVar.getKind()).e().build()).b(z0()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final nw1.j h0(@NotNull l1 l1Var) {
        return Z(l1Var, DescriptorUtilsKt.i(iw1.h.d(this)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.x
    public final boolean isExternal() {
        return this.a.isExternal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean isInline() {
        return this.a.isInline();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    public final boolean isValue() {
        return this.a.isValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.f
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.n0 n() {
        c1 c1VarA;
        List<i1> listD = p1.d(g().getParameters());
        rv1.g annotations = getAnnotations();
        if (annotations.isEmpty()) {
            c1.b.getClass();
            c1VarA = c1.c;
        } else {
            c1.a aVar = c1.b;
            List listB = kotlin.collections.q.b(new kotlin.reflect.jvm.internal.impl.types.j(annotations));
            aVar.getClass();
            c1VarA = c1.a.a(listB);
        }
        return kotlin.reflect.jvm.internal.impl.types.h0.e(listD, c1VarA, g(), Q(), false);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.g
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.descriptors.z0> o() {
        z0();
        ArrayList arrayList = this.e;
        if (arrayList != null) {
            return arrayList;
        }
        w0(30);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.x
    @NotNull
    public final Modality p() {
        Modality modalityP = this.a.p();
        if (modalityP != null) {
            return modalityP;
        }
        w0(26);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @NotNull
    public final Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> u() {
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> collectionU = this.a.u();
        if (collectionU != null) {
            return collectionU;
        }
        w0(31);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.i
    public final <R, D> R v(kotlin.reflect.jvm.internal.impl.descriptors.k<R, D> kVar, D d) {
        return (R) kVar.f(this, d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g
    public final boolean w() {
        return this.a.w();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.c z() {
        return this.a.z();
    }

    public final TypeSubstitutor z0() {
        if (this.c == null) {
            TypeSubstitutor typeSubstitutor = this.b;
            if (typeSubstitutor.a.e()) {
                this.c = typeSubstitutor;
            } else {
                List<kotlin.reflect.jvm.internal.impl.descriptors.z0> parameters = this.a.g().getParameters();
                this.d = new ArrayList(parameters.size());
                this.c = kotlin.reflect.jvm.internal.impl.types.s.b(parameters, typeSubstitutor.g(), this, this.d);
                ArrayList arrayList = this.d;
                kotlin.jvm.internal.i.f(arrayList, "<this>");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!((kotlin.reflect.jvm.internal.impl.descriptors.z0) obj).L()) {
                        arrayList2.add(obj);
                    }
                }
                this.e = arrayList2;
            }
        }
        return this.c;
    }

    @Override // tv1.d0, kotlin.reflect.jvm.internal.impl.descriptors.i
    @NotNull
    /* JADX INFO: renamed from: a */
    public final kotlin.reflect.jvm.internal.impl.descriptors.d z0() {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarZ0 = this.a.z0();
        if (dVarZ0 != null) {
            return dVarZ0;
        }
        w0(21);
        throw null;
    }
}
