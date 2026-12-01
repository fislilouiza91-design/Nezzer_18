package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nRuntimeTypeMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeTypeMapper.kt\nkotlin/reflect/jvm/internal/RuntimeTypeMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
public final class x2 {

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.b a;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("java.lang.Void");
        a = new kotlin.reflect.jvm.internal.impl.name.b(cVar.b(), cVar.a.f());
    }

    public static l.e a(kotlin.reflect.jvm.internal.impl.descriptors.t tVar) {
        String strA = kotlin.reflect.jvm.internal.impl.load.java.i0.a(tVar);
        if (strA == null) {
            if (tVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.o0) {
                String strB = DescriptorUtilsKt.k(tVar).getName().b();
                kotlin.jvm.internal.i.e(strB, "asString(...)");
                strA = kotlin.reflect.jvm.internal.impl.load.java.z.a(strB);
            } else if (tVar instanceof kotlin.reflect.jvm.internal.impl.descriptors.p0) {
                String strB2 = DescriptorUtilsKt.k(tVar).getName().b();
                kotlin.jvm.internal.i.e(strB2, "asString(...)");
                strA = kotlin.reflect.jvm.internal.impl.load.java.z.b(strB2);
            } else {
                strA = tVar.getName().b();
                kotlin.jvm.internal.i.e(strA, "asString(...)");
            }
        }
        return new l.e(new hw1.d.b(strA, kotlin.reflect.jvm.internal.impl.load.kotlin.a0.a(tVar, 1)));
    }

    @NotNull
    public static n b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.n0 possiblyOverriddenProperty) {
        kotlin.jvm.internal.i.f(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        kotlin.reflect.jvm.internal.impl.descriptors.n0 n0VarZ0 = ((kotlin.reflect.jvm.internal.impl.descriptors.n0) iw1.h.t(possiblyOverriddenProperty)).z0();
        kotlin.jvm.internal.i.e(n0VarZ0, "getOriginal(...)");
        if (n0VarZ0 instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y) {
            kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y yVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.y) n0VarZ0;
            GeneratedMessageLite.e<ProtoBuf$Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.d;
            kotlin.jvm.internal.i.e(propertySignature, "propertySignature");
            ProtoBuf$Property protoBuf$Property = yVar.A;
            JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) gw1.f.a(protoBuf$Property, propertySignature);
            if (jvmPropertySignature != null) {
                return new n.c(n0VarZ0, protoBuf$Property, jvmPropertySignature, yVar.B, yVar.C);
            }
        } else if (n0VarZ0 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) {
            kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar = (kotlin.reflect.jvm.internal.impl.load.java.descriptors.e) n0VarZ0;
            kotlin.reflect.jvm.internal.impl.descriptors.u0 u0VarF = eVar.f();
            bw1.a aVar = u0VarF instanceof bw1.a ? (bw1.a) u0VarF : null;
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVarA = aVar != null ? aVar.a() : null;
            if (sVarA instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u) {
                return new n.a(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.u) sVarA).a);
            }
            if (!(sVarA instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x)) {
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java field " + n0VarZ0 + " (source = " + sVarA + ')');
            }
            Method method = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x) sVarA).a;
            tv1.o0 o0Var = eVar.x;
            kotlin.reflect.jvm.internal.impl.descriptors.u0 u0VarF2 = o0Var != null ? o0Var.f() : null;
            bw1.a aVar2 = u0VarF2 instanceof bw1.a ? (bw1.a) u0VarF2 : null;
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVarA2 = aVar2 != null ? aVar2.a() : null;
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x xVar = sVarA2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x ? (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x) sVarA2 : null;
            return new n.b(method, xVar != null ? xVar.a : null);
        }
        tv1.n0 getter = n0VarZ0.getGetter();
        kotlin.jvm.internal.i.c(getter);
        l.e eVarA = a(getter);
        kotlin.reflect.jvm.internal.impl.descriptors.p0 setter = n0VarZ0.getSetter();
        return new n.d(eVarA, setter != null ? a(setter) : null);
    }

    @NotNull
    public static l c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.t possiblySubstitutedFunction) {
        Method method;
        kotlin.jvm.internal.i.f(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        kotlin.reflect.jvm.internal.impl.descriptors.t tVarZ0 = ((kotlin.reflect.jvm.internal.impl.descriptors.t) iw1.h.t(possiblySubstitutedFunction)).z0();
        kotlin.jvm.internal.i.e(tVarZ0, "getOriginal(...)");
        if (!(tVarZ0 instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.b)) {
            if (tVarZ0 instanceof JavaMethodDescriptor) {
                kotlin.reflect.jvm.internal.impl.descriptors.u0 u0VarF = ((JavaMethodDescriptor) tVarZ0).f();
                bw1.a aVar = u0VarF instanceof bw1.a ? (bw1.a) u0VarF : null;
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVarA = aVar != null ? aVar.a() : null;
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x xVar = sVarA instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x ? (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x) sVarA : null;
                if (xVar != null && (method = xVar.a) != null) {
                    return new l.c(method);
                }
                throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java method " + tVarZ0);
            }
            if (!(tVarZ0 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.b)) {
                if ((tVarZ0.getName().equals(qv1.n.c) && iw1.g.k(tVarZ0)) || ((tVarZ0.getName().equals(qv1.n.a) && iw1.g.k(tVarZ0)) || (kotlin.jvm.internal.i.a(tVarZ0.getName(), kotlin.reflect.jvm.internal.impl.builtins.jvm.a.e) && tVarZ0.e().isEmpty()))) {
                    return a(tVarZ0);
                }
                throw new KotlinReflectionInternalError("Unknown origin of " + tVarZ0 + " (" + tVarZ0.getClass() + ')');
            }
            kotlin.reflect.jvm.internal.impl.descriptors.u0 u0VarF2 = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.b) tVarZ0).f();
            bw1.a aVar2 = u0VarF2 instanceof bw1.a ? (bw1.a) u0VarF2 : null;
            kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s sVarA2 = aVar2 != null ? aVar2.a() : null;
            if (sVarA2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r) {
                return new l.b(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.r) sVarA2).a);
            }
            if (sVarA2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o) {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o oVar = (kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o) sVarA2;
                if (oVar.a.isAnnotation()) {
                    return new l.a(oVar.a);
                }
            }
            throw new KotlinReflectionInternalError("Incorrect resolution sequence for Java constructor " + tVarZ0 + " (" + sVarA2 + ')');
        }
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q qVar = (kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.q) tVarZ0;
        kotlin.reflect.jvm.internal.impl.protobuf.m mVarX = qVar.X();
        if (mVarX instanceof ProtoBuf$Function) {
            kotlin.reflect.jvm.internal.impl.protobuf.e eVar = hw1.g.a;
            hw1.d.b bVarC = hw1.g.c((ProtoBuf$Function) mVarX, qVar.D(), qVar.A());
            if (bVarC != null) {
                return new l.e(bVarC);
            }
        }
        if (mVarX instanceof ProtoBuf$Constructor) {
            kotlin.reflect.jvm.internal.impl.protobuf.e eVar2 = hw1.g.a;
            hw1.d.b bVarA = hw1.g.a((ProtoBuf$Constructor) mVarX, qVar.D(), qVar.A());
            if (bVarA != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = possiblySubstitutedFunction.d();
                kotlin.jvm.internal.i.e(iVarD, "getContainingDeclaration(...)");
                if (iw1.i.b(iVarD)) {
                    return new l.e(bVarA);
                }
                kotlin.reflect.jvm.internal.impl.descriptors.i iVarD2 = possiblySubstitutedFunction.d();
                kotlin.jvm.internal.i.e(iVarD2, "getContainingDeclaration(...)");
                if (!iw1.i.d(iVarD2)) {
                    return new l.d(bVarA);
                }
                kotlin.reflect.jvm.internal.impl.descriptors.h hVar = (kotlin.reflect.jvm.internal.impl.descriptors.h) possiblySubstitutedFunction;
                boolean zU = hVar.U();
                String name = bVarA.a;
                String str = bVarA.b;
                if (zU) {
                    if (!kotlin.jvm.internal.i.a(name, "constructor-impl") || !kotlin.text.t.l(str, ")V", false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarA).toString());
                    }
                } else {
                    if (!kotlin.jvm.internal.i.a(name, "constructor-impl")) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarA).toString());
                    }
                    kotlin.reflect.jvm.internal.impl.descriptors.d dVarV = hVar.V();
                    kotlin.jvm.internal.i.e(dVarV, "getConstructedClass(...)");
                    kotlin.reflect.jvm.internal.impl.name.b bVarF = DescriptorUtilsKt.f(dVarV);
                    kotlin.jvm.internal.i.c(bVarF);
                    String strB = hw1.b.b(bVarF.b());
                    if (kotlin.text.t.l(str, ")V", false)) {
                        String desc = kotlin.text.w.J(str, "V") + strB;
                        kotlin.jvm.internal.i.f(name, "name");
                        kotlin.jvm.internal.i.f(desc, "desc");
                        bVarA = new hw1.d.b(name, desc);
                    } else if (!kotlin.text.t.l(str, strB, false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarA).toString());
                    }
                }
                return new l.e(bVarA);
            }
        }
        return a(tVarZ0);
    }
}
