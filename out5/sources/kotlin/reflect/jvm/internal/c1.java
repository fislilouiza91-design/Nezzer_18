package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c1 implements kv1.a {
    public final d1 a;

    public c1(d1 d1Var) {
        this.a = d1Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0095  */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x0202  */
    /* JADX WARN: Code duplicated, block: B:92:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00ef A[EDGE_INSN: B:93:0x00ef->B:43:0x00ef BREAK  A[LOOP:0: B:29:0x00b3->B:94:0x00b3, LOOP_LABEL: LOOP:0: B:29:0x00b3->B:94:0x00b3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[LOOP:1: B:37:0x00db->B:97:?, LOOP_END, SYNTHETIC] */
    @Override // kv1.a
    public final Object invoke() {
        GenericDeclaration genericDeclarationFindDefaultConstructor;
        kotlin.reflect.jvm.internal.calls.g<Constructor<?>> gVarN;
        kotlin.reflect.jvm.internal.impl.descriptors.t tVar;
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD;
        Member memberB;
        kotlin.sequences.f.a aVar;
        Object next;
        List<kotlin.reflect.jvm.internal.impl.descriptors.f1> list;
        Iterator<T> it;
        kotlin.reflect.jvm.internal.impl.name.b bVar = x2.a;
        d1 d1Var = this.a;
        l lVarC = x2.c(d1Var.i());
        boolean z = lVarC instanceof l.e;
        KDeclarationContainerImpl kDeclarationContainerImpl = d1Var.g;
        if (z) {
            kotlin.reflect.jvm.internal.impl.descriptors.t tVarI = d1Var.i();
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = tVarI.d();
            kotlin.jvm.internal.i.e(iVarD2, "getContainingDeclaration(...)");
            if (iw1.i.d(iVarD2) && (tVarI instanceof kotlin.reflect.jvm.internal.impl.descriptors.h) && ((kotlin.reflect.jvm.internal.impl.descriptors.h) tVarI).U()) {
                throw new KotlinReflectionInternalError(d1Var.i().d() + " cannot have default arguments");
            }
            kotlin.reflect.jvm.internal.impl.descriptors.t tVarI2 = d1Var.i();
            List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE = tVarI2.e();
            kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
            List<kotlin.reflect.jvm.internal.impl.descriptors.f1> list2 = listE;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                iVarD = tVarI2.d();
                kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
                if (iw1.i.f(iVarD)) {
                    memberB = d1Var.f().b();
                    kotlin.jvm.internal.i.c(memberB);
                    if (Modifier.isStatic(memberB.getModifiers())) {
                        aVar = new kotlin.sequences.f.a(DescriptorUtilsKt.l(tVarI2));
                        loop0: while (true) {
                            if (aVar.hasNext()) {
                                next = null;
                                break;
                            }
                            next = aVar.next();
                            List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE2 = ((CallableMemberDescriptor) next).e();
                            kotlin.jvm.internal.i.e(listE2, "getValueParameters(...)");
                            list = listE2;
                            if (list instanceof Collection) {
                            }
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (((kotlin.reflect.jvm.internal.impl.descriptors.f1) it.next()).t0()) {
                                    break loop0;
                                    break loop0;
                                }
                            }
                        }
                        if (next instanceof kotlin.reflect.jvm.internal.impl.descriptors.t) {
                            tVar = (kotlin.reflect.jvm.internal.impl.descriptors.t) next;
                        } else {
                            tVar = null;
                        }
                    } else {
                        tVar = null;
                    }
                } else {
                    tVar = null;
                }
            } else {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        iVarD = tVarI2.d();
                        kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
                        if (iw1.i.f(iVarD)) {
                            memberB = d1Var.f().b();
                            kotlin.jvm.internal.i.c(memberB);
                            if (Modifier.isStatic(memberB.getModifiers())) {
                                aVar = new kotlin.sequences.f.a(DescriptorUtilsKt.l(tVarI2));
                                loop0: while (true) {
                                    if (aVar.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = aVar.next();
                                    List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE3 = ((CallableMemberDescriptor) next).e();
                                    kotlin.jvm.internal.i.e(listE3, "getValueParameters(...)");
                                    list = listE3;
                                    if ((list instanceof Collection) || !list.isEmpty()) {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            if (((kotlin.reflect.jvm.internal.impl.descriptors.f1) it.next()).t0()) {
                                                break loop0;
                                            }
                                        }
                                    }
                                }
                                if (next instanceof kotlin.reflect.jvm.internal.impl.descriptors.t) {
                                    tVar = (kotlin.reflect.jvm.internal.impl.descriptors.t) next;
                                }
                            }
                        }
                    } else if (((kotlin.reflect.jvm.internal.impl.descriptors.f1) it2.next()).t0()) {
                    }
                    tVar = null;
                }
            }
            if (tVar != null) {
                hw1.d.b bVar2 = ((l.e) x2.c(tVar)).a;
                genericDeclarationFindDefaultConstructor = kDeclarationContainerImpl.findDefaultMethod(bVar2.a, bVar2.b, true);
            } else {
                hw1.d.b bVar3 = ((l.e) lVarC).a;
                String str = bVar3.a;
                Member memberB2 = d1Var.f().b();
                kotlin.jvm.internal.i.c(memberB2);
                genericDeclarationFindDefaultConstructor = kDeclarationContainerImpl.findDefaultMethod(str, bVar3.b, !Modifier.isStatic(memberB2.getModifiers()));
            }
        } else if (lVarC instanceof l.d) {
            if (d1Var.k()) {
                Class<?> jClass = kDeclarationContainerImpl.getJClass();
                List<KParameter> parameters = d1Var.getParameters();
                ArrayList arrayList = new ArrayList(kotlin.collections.s.m(parameters));
                Iterator<T> it3 = parameters.iterator();
                while (it3.hasNext()) {
                    String name = ((KParameter) it3.next()).getName();
                    kotlin.jvm.internal.i.c(name);
                    arrayList.add(name);
                }
                return new AnnotationConstructorCaller(jClass, arrayList, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.KOTLIN);
            }
            genericDeclarationFindDefaultConstructor = kDeclarationContainerImpl.findDefaultConstructor(((l.d) lVarC).a.b);
        } else {
            if (lVarC instanceof l.a) {
                Class<?> jClass2 = kDeclarationContainerImpl.getJClass();
                List<Method> list3 = ((l.a) lVarC).a;
                List<Method> list4 = list3;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.m(list4));
                Iterator<T> it4 = list4.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((Method) it4.next()).getName());
                }
                return new AnnotationConstructorCaller(jClass2, arrayList2, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.JAVA, list3);
            }
            genericDeclarationFindDefaultConstructor = null;
        }
        if (genericDeclarationFindDefaultConstructor instanceof Constructor) {
            gVarN = d1Var.m((Constructor) genericDeclarationFindDefaultConstructor, d1Var.i(), true);
        } else if (!(genericDeclarationFindDefaultConstructor instanceof Method)) {
            gVarN = null;
        } else if (d1Var.i().getAnnotations().i(z2.a) != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD3 = d1Var.i().d();
            kotlin.jvm.internal.i.d(iVarD3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD3).T()) {
                gVarN = d1Var.n((Method) genericDeclarationFindDefaultConstructor, d1Var.f().c());
            } else {
                Method method = (Method) genericDeclarationFindDefaultConstructor;
                gVarN = d1Var.l() ? new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.b(method) : new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.f(method);
            }
        } else {
            gVarN = d1Var.n((Method) genericDeclarationFindDefaultConstructor, d1Var.f().c());
        }
        if (gVarN != null) {
            return kotlin.reflect.jvm.internal.calls.l.b(gVarN, d1Var.i(), true);
        }
        return null;
    }
}
