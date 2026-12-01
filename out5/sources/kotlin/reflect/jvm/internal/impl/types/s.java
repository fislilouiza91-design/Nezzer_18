package kotlin.reflect.jvm.internal.impl.types;

import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class s {
    public static /* synthetic */ void a(int i) {
        String str = i != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 4 ? 3 : 2];
        switch (i) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = MtopConnection.KEY_RESULT;
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i == 4) {
            throw new IllegalStateException(str2);
        }
    }

    @NotNull
    public static TypeSubstitutor b(@NotNull List list, @NotNull l1 l1Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull ArrayList arrayList) {
        if (l1Var == null) {
            a(1);
            throw null;
        }
        if (iVar == null) {
            a(2);
            throw null;
        }
        if (arrayList == null) {
            a(3);
            throw null;
        }
        TypeSubstitutor typeSubstitutorC = c(list, l1Var, iVar, arrayList, null);
        if (typeSubstitutorC != null) {
            return typeSubstitutorC;
        }
        throw new AssertionError("Substitution failed");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bd  */
    @Nullable
    public static TypeSubstitutor c(@NotNull List list, @NotNull l1 l1Var, @NotNull kotlin.reflect.jvm.internal.impl.descriptors.i iVar, @NotNull ArrayList arrayList, @Nullable boolean[] zArr) {
        TypeSubstitutor typeSubstitutor;
        if (l1Var == null) {
            a(6);
            throw null;
        }
        if (iVar == null) {
            a(7);
            throw null;
        }
        if (arrayList == null) {
            a(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var = (kotlin.reflect.jvm.internal.impl.descriptors.z0) it.next();
            tv1.v0 v0VarF0 = tv1.v0.F0(iVar, z0Var.getAnnotations(), z0Var.t(), z0Var.i(), z0Var.getName(), i, z0Var.H());
            map.put(z0Var.g(), new k1(v0VarF0.n()));
            map2.put(z0Var, v0VarF0);
            arrayList.add(v0VarF0);
            i++;
        }
        g1.a aVar = g1.b;
        f1 f1Var = new f1(map);
        TypeSubstitutor typeSubstitutorF = TypeSubstitutor.f(l1Var, f1Var);
        TypeSubstitutor typeSubstitutorF2 = TypeSubstitutor.f(new m1(l1Var), f1Var);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var2 = (kotlin.reflect.jvm.internal.impl.descriptors.z0) it2.next();
            tv1.v0 v0Var = (tv1.v0) map2.get(z0Var2);
            for (e0 e0Var : z0Var2.getUpperBounds()) {
                kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
                if (fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.z0) {
                    kotlin.reflect.jvm.internal.impl.descriptors.z0 typeParameter = (kotlin.reflect.jvm.internal.impl.descriptors.z0) fVarB;
                    kotlin.jvm.internal.i.f(typeParameter, "typeParameter");
                    if (sw1.c.h(typeParameter, null, 6)) {
                        typeSubstitutor = typeSubstitutorF;
                    } else {
                        typeSubstitutor = typeSubstitutorF2;
                    }
                } else {
                    typeSubstitutor = typeSubstitutorF2;
                }
                e0 e0VarJ = typeSubstitutor.j(e0Var, Variance.OUT_VARIANCE);
                if (e0VarJ == null) {
                    return null;
                }
                if (e0VarJ != e0Var && zArr != null) {
                    zArr[0] = true;
                }
                if (v0Var.l) {
                    throw new IllegalStateException("Type parameter descriptor is already initialized: " + v0Var.H0());
                }
                if (!i0.a(e0VarJ)) {
                    v0Var.k.add(e0VarJ);
                }
            }
            if (v0Var.l) {
                throw new IllegalStateException("Type parameter descriptor is already initialized: " + v0Var.H0());
            }
            v0Var.l = true;
        }
        return typeSubstitutorF;
    }
}
