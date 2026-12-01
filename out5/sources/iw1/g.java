package iw1;

import com.taobao.phenix.loader.file.FileLoader;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.z;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.e1;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.m0;
import tv1.n0;
import tv1.o0;
import tv1.p0;
import tv1.q0;
import tv1.x0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g {

    public static class a extends tv1.k {
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 12 || i == 23 || i == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 12 || i == 23 || i == 25) ? 2 : 3];
        switch (i) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case FileLoader.LOCAL_FILE /* 33 */:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i == 12) {
            objArr[1] = "createSetter";
        } else if (i == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case FileLoader.LOCAL_FILE /* 33 */:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 12 && i != 23 && i != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Nullable
    public static p0 b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @Nullable e0 e0Var, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull rv1.g gVar, int i) {
        if (gVar == null) {
            a(33);
            throw null;
        }
        if (e0Var == null) {
            return null;
        }
        ow1.c cVar = new ow1.c(aVar, e0Var, fVar, null);
        Regex regex = kotlin.reflect.jvm.internal.impl.name.g.a;
        return new p0(aVar, cVar, gVar, kotlin.reflect.jvm.internal.impl.name.f.i(kotlin.reflect.jvm.internal.impl.name.g.b + '_' + i));
    }

    @NotNull
    public static n0 c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, @NotNull rv1.g gVar) {
        return i(n0Var, gVar, true, n0Var.f());
    }

    @NotNull
    public static o0 d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, @NotNull rv1.g gVar) {
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        u0 u0VarF = n0Var.f();
        if (u0VarF != null) {
            return j(n0Var, gVar, c0153a, true, n0Var.getVisibility(), u0VarF);
        }
        a(6);
        throw null;
    }

    @Nullable
    public static m0 e(@NotNull tv1.a aVar) {
        if (aVar == null) {
            a(26);
            throw null;
        }
        z zVarD = h.d(aVar);
        kotlin.jvm.internal.i.f(zVarD, "<this>");
        t tVar = (t) zVarD.A0(u.a);
        if (tVar == null) {
            tVar = c.a;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarA = tVar.a(zVarD);
        if (dVarA == null) {
            return null;
        }
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        Modality modality = Modality.FINAL;
        kotlin.reflect.jvm.internal.impl.descriptors.p.h hVar = kotlin.reflect.jvm.internal.impl.descriptors.p.e;
        kotlin.reflect.jvm.internal.impl.name.f fVar = qv1.n.b;
        CallableMemberDescriptor.Kind kind = CallableMemberDescriptor.Kind.SYNTHESIZED;
        m0 m0VarE0 = m0.E0(aVar, modality, hVar, false, fVar, kind, aVar.f());
        n0 n0Var = new n0(m0VarE0, c0153a, modality, hVar, false, false, false, kind, null, aVar.f());
        m0VarE0.G0(n0Var, null, null, null);
        c1.b.getClass();
        c1 attributes = c1.c;
        e1 constructor = dVarA.g();
        List arguments = Collections.singletonList(new k1(aVar.n()));
        kotlin.jvm.internal.i.f(attributes, "attributes");
        kotlin.jvm.internal.i.f(constructor, "constructor");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        kotlin.reflect.jvm.internal.impl.types.n0 n0VarC = h0.c(attributes, constructor, arguments, false, null);
        List list = Collections.EMPTY_LIST;
        m0VarE0.I0(n0VarC, list, null, null, list);
        n0Var.F0(m0VarE0.getReturnType());
        return m0VarE0;
    }

    @NotNull
    public static q0 f(@NotNull tv1.a aVar) {
        if (aVar == null) {
            a(24);
            throw null;
        }
        rv1.g.a.C0153a c0153a = rv1.g.a.a;
        q0 q0VarN0 = q0.N0(aVar, qv1.n.c, CallableMemberDescriptor.Kind.SYNTHESIZED, aVar.f());
        x0 x0Var = new x0(q0VarN0, null, 0, c0153a, kotlin.reflect.jvm.internal.impl.name.f.i("value"), DescriptorUtilsKt.e(aVar).u(), false, false, false, null, aVar.f());
        List list = Collections.EMPTY_LIST;
        return q0VarN0.G0(null, null, list, list, Collections.singletonList(x0Var), aVar.n(), Modality.FINAL, kotlin.reflect.jvm.internal.impl.descriptors.p.e);
    }

    @NotNull
    public static q0 g(@NotNull tv1.a aVar) {
        if (aVar == null) {
            a(22);
            throw null;
        }
        q0 q0VarN0 = q0.N0(aVar, qv1.n.a, CallableMemberDescriptor.Kind.SYNTHESIZED, aVar.f());
        List list = Collections.EMPTY_LIST;
        return q0VarN0.G0(null, null, list, list, list, DescriptorUtilsKt.e(aVar).i(Variance.INVARIANT, aVar.n()), Modality.FINAL, kotlin.reflect.jvm.internal.impl.descriptors.p.e);
    }

    @Nullable
    public static p0 h(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @Nullable e0 e0Var, @NotNull rv1.g gVar) {
        if (e0Var == null) {
            return null;
        }
        return new p0(aVar, new ow1.d(aVar, e0Var, null), gVar);
    }

    @NotNull
    public static n0 i(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, @NotNull rv1.g gVar, boolean z, @NotNull u0 u0Var) {
        if (gVar == null) {
            a(18);
            throw null;
        }
        if (u0Var != null) {
            return new n0(n0Var, gVar, n0Var.p(), n0Var.getVisibility(), z, false, false, CallableMemberDescriptor.Kind.DECLARATION, null, u0Var);
        }
        a(19);
        throw null;
    }

    @NotNull
    public static o0 j(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.n0 n0Var, @NotNull rv1.g gVar, @NotNull rv1.g gVar2, boolean z, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.q qVar, @NotNull u0 u0Var) {
        if (gVar == null) {
            a(8);
            throw null;
        }
        if (gVar2 == null) {
            a(9);
            throw null;
        }
        if (qVar == null) {
            a(10);
            throw null;
        }
        if (u0Var == null) {
            a(11);
            throw null;
        }
        o0 o0Var = new o0(n0Var, gVar, n0Var.p(), qVar, z, false, false, CallableMemberDescriptor.Kind.DECLARATION, null, u0Var);
        o0Var.m = o0.E0(o0Var, n0Var.getType(), gVar2);
        return o0Var;
    }

    public static boolean k(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.t tVar) {
        if (tVar.getKind() != CallableMemberDescriptor.Kind.SYNTHESIZED) {
            return false;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = tVar.d();
        int i = h.a;
        return h.n(iVarD, ClassKind.ENUM_CLASS);
    }
}
