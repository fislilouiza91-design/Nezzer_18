package tv1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t0 implements kv1.a {
    public final u0 a;
    public final kotlin.reflect.jvm.internal.impl.descriptors.c b;

    public t0(u0 u0Var, kotlin.reflect.jvm.internal.impl.descriptors.c cVar) {
        this.a = u0Var;
        this.b = cVar;
    }

    @Override // kv1.a
    public final Object invoke() {
        u0 u0Var = this.a;
        kotlin.reflect.jvm.internal.impl.storage.n nVar = u0Var.E;
        kotlin.reflect.jvm.internal.impl.descriptors.c cVar = this.b;
        rv1.g annotations = cVar.getAnnotations();
        CallableMemberDescriptor.Kind kind = cVar.getKind();
        kotlin.jvm.internal.i.e(kind, "getKind(...)");
        kotlin.reflect.jvm.internal.impl.descriptors.y0 y0Var = u0Var.F;
        kotlin.reflect.jvm.internal.impl.descriptors.u0 u0VarF = y0Var.f();
        kotlin.jvm.internal.i.e(u0VarF, "getSource(...)");
        u0 u0Var2 = new u0(nVar, u0Var.F, cVar, u0Var, annotations, kind, u0VarF);
        u0.I.getClass();
        TypeSubstitutor typeSubstitutorD = y0Var.r() == null ? null : TypeSubstitutor.d(y0Var.C());
        if (typeSubstitutorD == null) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.q0 q0VarG = cVar.G();
        c cVarB = q0VarG != null ? q0VarG.b(typeSubstitutorD) : null;
        List<kotlin.reflect.jvm.internal.impl.descriptors.q0> listQ0 = cVar.q0();
        kotlin.jvm.internal.i.e(listQ0, "getContextReceiverParameters(...)");
        List<kotlin.reflect.jvm.internal.impl.descriptors.q0> list = listQ0;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((kotlin.reflect.jvm.internal.impl.descriptors.q0) it.next()).b(typeSubstitutorD));
        }
        List<kotlin.reflect.jvm.internal.impl.descriptors.z0> listO = y0Var.o();
        List<f1> listE = u0Var.e();
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var = u0Var.g;
        kotlin.jvm.internal.i.c(e0Var);
        u0Var2.G0(null, cVarB, arrayList, listO, listE, e0Var, Modality.FINAL, y0Var.getVisibility());
        return u0Var2;
    }
}
