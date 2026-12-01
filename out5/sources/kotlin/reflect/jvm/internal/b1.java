package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b1 implements kv1.a {
    public final d1 a;

    public b1(d1 d1Var) {
        this.a = d1Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        Object objFindMethodBySignature;
        kotlin.reflect.jvm.internal.calls.g<Constructor<?>> gVarN;
        kotlin.reflect.jvm.internal.calls.g<Constructor<?>> bVar;
        kotlin.reflect.jvm.internal.impl.name.b bVar2 = x2.a;
        d1 d1Var = this.a;
        l lVarC = x2.c(d1Var.i());
        boolean z = lVarC instanceof l.d;
        KDeclarationContainerImpl kDeclarationContainerImpl = d1Var.g;
        if (z) {
            if (d1Var.k()) {
                Class<?> jClass = kDeclarationContainerImpl.getJClass();
                List<KParameter> parameters = d1Var.getParameters();
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(parameters));
                Iterator<T> it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((KParameter) it.next()).getName();
                    kotlin.jvm.internal.i.c(name);
                    arrayList.add(name);
                }
                return new AnnotationConstructorCaller(jClass, arrayList, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.KOTLIN);
            }
            objFindMethodBySignature = kDeclarationContainerImpl.findConstructorBySignature(((l.d) lVarC).a.b);
        } else if (lVarC instanceof l.e) {
            kotlin.reflect.jvm.internal.impl.descriptors.t tVarI = d1Var.i();
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = tVarI.d();
            kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
            if (iw1.i.d(iVarD) && (tVarI instanceof kotlin.reflect.jvm.internal.impl.descriptors.h) && ((kotlin.reflect.jvm.internal.impl.descriptors.h) tVarI).U()) {
                kotlin.reflect.jvm.internal.impl.descriptors.t tVarI2 = d1Var.i();
                String str = ((l.e) lVarC).a.b;
                List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE = d1Var.i().e();
                kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
                return new kotlin.reflect.jvm.internal.calls.k.b(tVarI2, kDeclarationContainerImpl, str, listE);
            }
            hw1.d.b bVar3 = ((l.e) lVarC).a;
            objFindMethodBySignature = kDeclarationContainerImpl.findMethodBySignature(bVar3.a, bVar3.b);
        } else if (lVarC instanceof l.c) {
            objFindMethodBySignature = ((l.c) lVarC).a;
            kotlin.jvm.internal.i.d(objFindMethodBySignature, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(lVarC instanceof l.b)) {
                if (!(lVarC instanceof l.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                Class<?> jClass2 = kDeclarationContainerImpl.getJClass();
                List<Method> list = ((l.a) lVarC).a;
                List<Method> list2 = list;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list2));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new AnnotationConstructorCaller(jClass2, arrayList2, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.JAVA, list);
            }
            objFindMethodBySignature = ((l.b) lVarC).a;
            kotlin.jvm.internal.i.d(objFindMethodBySignature, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objFindMethodBySignature instanceof Constructor) {
            gVarN = d1Var.m((Constructor) objFindMethodBySignature, d1Var.i(), false);
        } else {
            if (!(objFindMethodBySignature instanceof Method)) {
                throw new KotlinReflectionInternalError("Could not compute caller for function: " + d1Var.i() + " (member = " + objFindMethodBySignature + ')');
            }
            Method method = (Method) objFindMethodBySignature;
            if (Modifier.isStatic(method.getModifiers())) {
                if (d1Var.i().getAnnotations().i(z2.a) != null) {
                    bVar = d1Var.l() ? new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.b(method) : new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.f(method);
                } else {
                    gVarN = d1Var.n(method, false);
                }
            } else if (d1Var.l()) {
                bVar = new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.a(method, kotlin.reflect.jvm.internal.calls.l.a(d1Var.i, d1Var.i()));
            } else {
                bVar = new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.e(method);
            }
            gVarN = bVar;
        }
        return kotlin.reflect.jvm.internal.calls.l.b(gVarN, d1Var.i(), false);
    }
}
