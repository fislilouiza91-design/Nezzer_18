package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nKPropertyImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KPropertyImpl.kt\nkotlin/reflect/jvm/internal/KPropertyImplKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
public final class j2 {
    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object, kotlin.e] */
    public static final kotlin.reflect.jvm.internal.calls.f a(e2.a aVar, boolean z) {
        l.e eVar;
        Method method;
        kotlin.reflect.jvm.internal.calls.f aVar2;
        JvmProtoBuf.JvmMethodSignature setter;
        kotlin.reflect.jvm.internal.calls.f cVar;
        KDeclarationContainerImpl.INSTANCE.getClass();
        if (KDeclarationContainerImpl.LOCAL_PROPERTY_SIGNATURE.matches(aVar.n().i)) {
            return kotlin.reflect.jvm.internal.calls.j.a;
        }
        kotlin.reflect.jvm.internal.impl.name.b bVar = x2.a;
        n nVarB = x2.b(aVar.n().i());
        if (nVarB instanceof n.c) {
            n.c cVar2 = (n.c) nVarB;
            Method methodFindMethodBySignature = null;
            JvmProtoBuf.JvmPropertySignature jvmPropertySignature = cVar2.c;
            if (z) {
                if (jvmPropertySignature.hasGetter()) {
                    setter = jvmPropertySignature.getGetter();
                } else {
                    setter = null;
                }
            } else if (jvmPropertySignature.hasSetter()) {
                setter = jvmPropertySignature.getSetter();
            } else {
                setter = null;
            }
            if (setter != null) {
                KDeclarationContainerImpl kDeclarationContainerImpl = aVar.n().g;
                int name = setter.getName();
                gw1.d dVar = cVar2.d;
                methodFindMethodBySignature = kDeclarationContainerImpl.findMethodBySignature(dVar.getString(name), dVar.getString(setter.getDesc()));
            }
            if (methodFindMethodBySignature != null) {
                if (!Modifier.isStatic(methodFindMethodBySignature.getModifiers())) {
                    cVar = aVar.l() ? new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.a(methodFindMethodBySignature, d(aVar)) : new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.e(methodFindMethodBySignature);
                } else if (aVar.n().i().getAnnotations().S(z2.a)) {
                    cVar = aVar.l() ? new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.b(methodFindMethodBySignature) : new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.f(methodFindMethodBySignature);
                } else {
                    cVar = aVar.l() ? new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.c(methodFindMethodBySignature, false, d(aVar)) : new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.C0092g(methodFindMethodBySignature);
                }
                aVar2 = cVar;
            } else if (iw1.i.e(aVar.n().i()) && kotlin.jvm.internal.i.a(aVar.n().i().getVisibility(), kotlin.reflect.jvm.internal.impl.descriptors.p.d)) {
                Class<?> clsG = kotlin.reflect.jvm.internal.calls.l.g(aVar.n().i().d());
                if (clsG == null) {
                    throw new KotlinReflectionInternalError("Underlying property of inline class " + aVar.n() + " should have a field");
                }
                Method methodD = kotlin.reflect.jvm.internal.calls.l.d(clsG, aVar.n().i());
                aVar2 = aVar.l() ? new kotlin.reflect.jvm.internal.calls.i.a(methodD, d(aVar)) : new kotlin.reflect.jvm.internal.calls.i.b(methodD, kotlin.collections.q.b(methodD.getDeclaringClass()));
            } else {
                Field field = (Field) aVar.n().k.getValue();
                if (field == null) {
                    throw new KotlinReflectionInternalError("No accessors or field is found for property " + aVar.n());
                }
                aVar2 = b(aVar, z, field);
            }
        } else if (nVarB instanceof n.a) {
            aVar2 = b(aVar, z, ((n.a) nVarB).a);
        } else {
            if (!(nVarB instanceof n.b)) {
                if (!(nVarB instanceof n.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z) {
                    eVar = ((n.d) nVarB).a;
                } else {
                    eVar = ((n.d) nVarB).b;
                    if (eVar == null) {
                        throw new KotlinReflectionInternalError("No setter found for property " + aVar.n());
                    }
                }
                KDeclarationContainerImpl kDeclarationContainerImpl2 = aVar.n().g;
                hw1.d.b bVar2 = eVar.a;
                Method methodFindMethodBySignature2 = kDeclarationContainerImpl2.findMethodBySignature(bVar2.a, bVar2.b);
                if (methodFindMethodBySignature2 != null) {
                    Modifier.isStatic(methodFindMethodBySignature2.getModifiers());
                    return aVar.l() ? new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.a(methodFindMethodBySignature2, d(aVar)) : new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.e(methodFindMethodBySignature2);
                }
                throw new KotlinReflectionInternalError("No accessor found for property " + aVar.n());
            }
            if (z) {
                method = ((n.b) nVarB).a;
            } else {
                n.b bVar3 = (n.b) nVarB;
                method = bVar3.b;
                if (method == null) {
                    throw new KotlinReflectionInternalError("No source found for setter of Java method property: " + bVar3.a);
                }
            }
            aVar2 = aVar.l() ? new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.a(method, d(aVar)) : new kotlin.reflect.jvm.internal.calls.g.AbstractC0091g.e(method);
        }
        return kotlin.reflect.jvm.internal.calls.l.b(aVar2, aVar.m(), false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    public static final kotlin.reflect.jvm.internal.calls.g<Field> b(e2.a<?, ?> aVar, boolean z, Field field) {
        kotlin.reflect.jvm.internal.impl.descriptors.n0 n0VarI = aVar.n().i();
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = n0VarI.d();
        kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
        if (iw1.h.l(iVarD)) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = iVarD.d();
            if ((iw1.h.n(iVarD2, ClassKind.INTERFACE) || iw1.h.n(iVarD2, ClassKind.ANNOTATION_CLASS)) && (!(n0VarI instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y) || !hw1.g.d(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y) n0VarI).A))) {
                if (Modifier.isStatic(field.getModifiers())) {
                    if (aVar.n().i().getAnnotations().S(z2.a)) {
                        if (z) {
                        }
                    }
                    if (z) {
                        if (aVar.l()) {
                        }
                    }
                    if (aVar.l()) {
                    }
                }
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            if (aVar.n().i().getAnnotations().S(z2.a)) {
                return z ? new kotlin.reflect.jvm.internal.calls.g.e.C0090e(field, false) : new kotlin.reflect.jvm.internal.calls.g.f.e(field, c(aVar), false);
            }
            if (z) {
                return aVar.l() ? new kotlin.reflect.jvm.internal.calls.g.e.b(field, false) : new kotlin.reflect.jvm.internal.calls.g.e.d(field, true);
            }
            return aVar.l() ? new kotlin.reflect.jvm.internal.calls.g.f.b(field, c(aVar), false) : new kotlin.reflect.jvm.internal.calls.g.f.d(field, c(aVar), true);
        }
        if (z) {
            if (aVar.l()) {
                return new kotlin.reflect.jvm.internal.calls.g.e.a(field, d(aVar));
            }
            kotlin.jvm.internal.i.f(field, "field");
            return new kotlin.reflect.jvm.internal.calls.g.e.c(field, true);
        }
        if (aVar.l()) {
            return new kotlin.reflect.jvm.internal.calls.g.f.a(field, c(aVar), d(aVar));
        }
        boolean zC = c(aVar);
        kotlin.jvm.internal.i.f(field, "field");
        return new kotlin.reflect.jvm.internal.calls.g.f.c(field, zC, true);
    }

    public static final boolean c(e2.a<?, ?> aVar) {
        return !kotlin.reflect.jvm.internal.impl.types.p1.e(aVar.n().i().getType());
    }

    @Nullable
    public static final Object d(@NotNull e2.a<?, ?> aVar) {
        e2<?> e2VarN = aVar.n();
        return kotlin.reflect.jvm.internal.calls.l.a(e2VarN.j, e2VarN.i());
    }
}
