package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.g1;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.p1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d0 implements kv1.l {
    public final h0 a;

    public d0(h0 h0Var) {
        this.a = h0Var;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0129  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, tv1.m0] */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, kotlin.reflect.jvm.internal.impl.load.java.descriptors.e, tv1.m0] */
    @Override // kv1.l
    public final Object invoke(Object obj) {
        kotlin.reflect.jvm.internal.impl.name.f name = (kotlin.reflect.jvm.internal.impl.name.f) obj;
        kotlin.jvm.internal.i.f(name, "name");
        h0 h0Var = this.a;
        v vVar = h0Var.c;
        if (vVar != null) {
            return vVar.g.invoke(name);
        }
        cw1.n nVarF = h0Var.e.invoke().f(name);
        if (nVarF == null || nVarF.B()) {
            return null;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        boolean z = !nVarF.isFinal();
        zv1.k kVar = h0Var.b;
        zv1.g gVarA = zv1.h.a(kVar, nVarF);
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarQ = h0Var.q();
        Modality modality = Modality.FINAL;
        kotlin.reflect.jvm.internal.impl.descriptors.q qVarA = kotlin.reflect.jvm.internal.impl.load.java.j0.a(nVarF.getVisibility());
        kotlin.reflect.jvm.internal.impl.name.f name2 = nVarF.getName();
        zv1.d dVar = kVar.a;
        ?? J0 = kotlin.reflect.jvm.internal.impl.load.java.descriptors.e.J0(iVarQ, gVarA, modality, qVarA, z, name2, dVar.j.a(nVarF), nVarF.isFinal() && nVarF.isStatic());
        ref$ObjectRef.element = J0;
        J0.G0(null, null, null, null);
        kotlin.reflect.jvm.internal.impl.types.e0 e0VarD = kVar.d.d(nVarF.getType(), aw1.b.a(TypeUsage.COMMON, false, null, 7));
        if ((qv1.l.G(e0VarD) || qv1.l.H(e0VarD)) && nVarF.isFinal()) {
            nVarF.isStatic();
        }
        tv1.m0 m0Var = (tv1.m0) ref$ObjectRef.element;
        EmptyList emptyList = EmptyList.INSTANCE;
        m0Var.I0(e0VarD, emptyList, h0Var.p(), null, emptyList);
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarQ2 = h0Var.q();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar2 = iVarQ2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) iVarQ2 : null;
        if (dVar2 != null) {
            ref$ObjectRef.element = dVar.x.b(dVar2, (tv1.m0) ref$ObjectRef.element, kVar);
        }
        T t = ref$ObjectRef.element;
        g1 g1Var = (g1) t;
        kotlin.reflect.jvm.internal.impl.types.e0 type = ((tv1.m0) t).getType();
        if (g1Var == null) {
            iw1.h.a(65);
            throw null;
        }
        if (type == null) {
            iw1.h.a(66);
            throw null;
        }
        int i = iw1.h.a;
        if (!g1Var.I() && !kotlin.reflect.jvm.internal.impl.types.i0.a(type)) {
            if (p1.b(type)) {
                ((tv1.m0) ref$ObjectRef.element).z0(null, new a0(h0Var, nVarF, ref$ObjectRef));
            } else {
                qv1.l lVarE = DescriptorUtilsKt.e(g1Var);
                if (qv1.l.G(type)) {
                    ((tv1.m0) ref$ObjectRef.element).z0(null, new a0(h0Var, nVarF, ref$ObjectRef));
                } else {
                    kotlin.reflect.jvm.internal.impl.types.checker.m mVar = kotlin.reflect.jvm.internal.impl.types.checker.d.a;
                    if (mVar.c(lVarE.u(), type) || mVar.c(lVarE.k("Number").n(), type) || mVar.c(lVarE.e(), type) || qv1.p.a(type)) {
                        ((tv1.m0) ref$ObjectRef.element).z0(null, new a0(h0Var, nVarF, ref$ObjectRef));
                    }
                }
            }
        }
        kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var = (kotlin.reflect.jvm.internal.impl.descriptors.n0) ref$ObjectRef.element;
        dVar.g.getClass();
        if (n0Var != null) {
            return (kotlin.reflect.jvm.internal.impl.descriptors.n0) ref$ObjectRef.element;
        }
        Object[] objArr = new Object[3];
        switch (6) {
            case 1:
                objArr[0] = "member";
                break;
            case 2:
            case 4:
            case 6:
            case 8:
                objArr[0] = "descriptor";
                break;
            case 3:
                objArr[0] = "element";
                break;
            case 5:
                objArr[0] = "field";
                break;
            case 7:
                objArr[0] = "javaClass";
                break;
            default:
                objArr[0] = "fqName";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
        switch (6) {
            case 1:
            case 2:
                objArr[2] = "recordMethod";
                break;
            case 3:
            case 4:
                objArr[2] = "recordConstructor";
                break;
            case 5:
            case 6:
                objArr[2] = "recordField";
                break;
            case 7:
            case 8:
                objArr[2] = "recordClass";
                break;
            default:
                objArr[2] = "getClassResolvedFromSource";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
