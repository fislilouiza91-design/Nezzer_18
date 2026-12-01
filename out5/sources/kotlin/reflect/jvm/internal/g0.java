package kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.text.Regex;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g0 implements kv1.a {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ g0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r15v0, types: [kotlin.reflect.jvm.internal.impl.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.t, tv1.u0, tv1.z] */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    @Override // kv1.a
    public final Object invoke() {
        kotlin.reflect.jvm.internal.impl.descriptors.c cVarB;
        ?? arrayList;
        ?? r13;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                KClassImpl.a aVar = (KClassImpl.a) obj;
                aVar.getClass();
                kotlin.reflect.l<Object>[] lVarArr = KClassImpl.a.t;
                kotlin.reflect.l<Object> lVar = lVarArr[10];
                Object objInvoke = aVar.n.invoke();
                kotlin.jvm.internal.i.e(objInvoke, "getValue(...)");
                kotlin.reflect.l<Object> lVar2 = lVarArr[12];
                Object objInvoke2 = aVar.p.invoke();
                kotlin.jvm.internal.i.e(objInvoke2, "getValue(...)");
                return kotlin.collections.y.V((Collection) objInvoke, (Collection) objInvoke2);
            case 1:
                return ((kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0) obj).o(nw1.d.q);
            default:
                tv1.f fVar = (tv1.f) obj;
                fVar.getClass();
                kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a0 a0Var = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a0) fVar;
                kotlin.reflect.jvm.internal.impl.descriptors.d dVarR = a0Var.r();
                if (dVarR == null) {
                    return EmptyList.INSTANCE;
                }
                Collection<kotlin.reflect.jvm.internal.impl.descriptors.c> collectionH = dVarR.h();
                kotlin.jvm.internal.i.e(collectionH, "getConstructors(...)");
                ArrayList arrayList2 = new ArrayList();
                for (kotlin.reflect.jvm.internal.impl.descriptors.c cVar : collectionH) {
                    tv1.u0.a aVar2 = tv1.u0.I;
                    kotlin.jvm.internal.i.c(cVar);
                    aVar2.getClass();
                    LockBasedStorageManager storageManager = fVar.e;
                    kotlin.jvm.internal.i.f(storageManager, "storageManager");
                    TypeSubstitutor typeSubstitutorD = a0Var.r() == null ? null : TypeSubstitutor.d(a0Var.C());
                    if (typeSubstitutorD == null || (cVarB = cVar.b(typeSubstitutorD)) == null) {
                        r13 = 0;
                    } else {
                        rv1.g annotations = cVar.getAnnotations();
                        CallableMemberDescriptor.Kind kind = cVar.getKind();
                        kotlin.jvm.internal.i.e(kind, "getKind(...)");
                        kotlin.reflect.jvm.internal.impl.descriptors.u0 u0VarF = fVar.f();
                        kotlin.jvm.internal.i.e(u0VarF, "getSource(...)");
                        ?? u0Var = new tv1.u0(storageManager, fVar, cVarB, null, annotations, kind, u0VarF);
                        List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE = cVar.e();
                        if (listE == null) {
                            tv1.z.Z(28);
                            throw null;
                        }
                        TypeSubstitutor typeSubstitutor = typeSubstitutorD;
                        ArrayList arrayListF0 = tv1.z.F0(u0Var, listE, typeSubstitutor, false, false, null);
                        if (arrayListF0 == null) {
                            r13 = 0;
                        } else {
                            kotlin.reflect.jvm.internal.impl.types.n0 n0VarC = kotlin.reflect.jvm.internal.impl.types.r0.c(kotlin.reflect.jvm.internal.impl.types.a0.b(cVarB.getReturnType().I0()), a0Var.n());
                            kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarG = cVar.G();
                            rv1.g.a.C0153a c0153a = rv1.g.a.a;
                            tv1.p0 p0VarH = q0VarG != null ? iw1.g.h(u0Var, typeSubstitutor.h(q0VarG.getType(), Variance.INVARIANT), c0153a) : null;
                            kotlin.reflect.jvm.internal.impl.descriptors.d dVarR2 = a0Var.r();
                            if (dVarR2 != null) {
                                List<kotlin.reflect.jvm.internal.impl.descriptors.q0> listQ0 = cVar.q0();
                                kotlin.jvm.internal.i.e(listQ0, "getContextReceiverParameters(...)");
                                List<kotlin.reflect.jvm.internal.impl.descriptors.q0> list = listQ0;
                                arrayList = new ArrayList(kotlin.collections.s.m(list));
                                int i = 0;
                                for (Object obj2 : list) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        kotlin.collections.r.l();
                                        throw null;
                                    }
                                    kotlin.reflect.jvm.internal.impl.descriptors.q0 q0Var = (kotlin.reflect.jvm.internal.impl.descriptors.q0) obj2;
                                    kotlin.reflect.jvm.internal.impl.types.e0 e0VarH = typeSubstitutor.h(q0Var.getType(), Variance.INVARIANT);
                                    ow1.g value = q0Var.getValue();
                                    kotlin.jvm.internal.i.d(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                                    ow1.b bVar = new ow1.b(dVarR2, e0VarH, ((ow1.f) value).a());
                                    Regex regex = kotlin.reflect.jvm.internal.impl.name.g.a;
                                    arrayList.add(new tv1.p0(dVarR2, bVar, c0153a, kotlin.reflect.jvm.internal.impl.name.f.i(kotlin.reflect.jvm.internal.impl.name.g.b + '_' + i)));
                                    i = i2;
                                }
                            } else {
                                arrayList = EmptyList.INSTANCE;
                            }
                            u0Var.G0(p0VarH, null, arrayList, fVar.o(), arrayListF0, n0VarC, Modality.FINAL, fVar.f);
                            r13 = u0Var;
                        }
                    }
                    if (r13 != 0) {
                        arrayList2.add(r13);
                    }
                }
                return arrayList2;
        }
    }
}
