package kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r1 implements kv1.a {
    public final s1 a;

    public r1(s1 s1Var) {
        this.a = s1Var;
    }

    @Override // kv1.a
    public final Object invoke() {
        List listC0;
        s1 s1Var = this.a;
        kotlin.reflect.jvm.internal.impl.descriptors.k0 k0VarE = s1Var.e();
        boolean z = k0VarE instanceof kotlin.reflect.jvm.internal.impl.descriptors.q0;
        y<?> yVar = s1Var.a;
        if (z && kotlin.jvm.internal.i.a(z2.g(yVar.i()), k0VarE) && yVar.i().getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            kotlin.reflect.jvm.internal.impl.descriptors.i iVarD = yVar.i().d();
            kotlin.jvm.internal.i.d(iVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class<?> clsK = z2.k((kotlin.reflect.jvm.internal.impl.descriptors.d) iVarD);
            if (clsK != null) {
                return clsK;
            }
            throw new KotlinReflectionInternalError("Cannot determine receiver Java type of inherited declaration: " + k0VarE);
        }
        kotlin.reflect.jvm.internal.calls.f<?> fVarF = yVar.f();
        boolean z2 = fVarF instanceof kotlin.reflect.jvm.internal.calls.k;
        int i = s1Var.b;
        if (!z2) {
            if (!(fVarF instanceof kotlin.reflect.jvm.internal.calls.k.b)) {
                return fVarF.a().get(i);
            }
            Class[] clsArr = (Class[]) ((Collection) ((kotlin.reflect.jvm.internal.calls.k.b) fVarF).d.get(i)).toArray(new Class[0]);
            Type[] typeArr = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
            int length = typeArr.length;
            if (length != 0) {
                return length != 1 ? new s1.a(typeArr) : (Type) kotlin.collections.o.w(typeArr);
            }
            throw new KotlinReflectionNotSupportedError("Expected at least 1 type for compound type");
        }
        if (yVar.l()) {
            kotlin.reflect.jvm.internal.calls.k kVar = (kotlin.reflect.jvm.internal.calls.k) fVarF;
            IntRange intRangeD = kVar.d(i + 1);
            int last = kVar.d(0).getLast() + 1;
            listC0 = kotlin.collections.y.c0(kVar.b.a(), new IntRange(intRangeD.getFirst() - last, intRangeD.getLast() - last));
        } else {
            kotlin.reflect.jvm.internal.calls.k kVar2 = (kotlin.reflect.jvm.internal.calls.k) fVarF;
            listC0 = kotlin.collections.y.c0(kVar2.b.a(), kVar2.d(i));
        }
        Type[] typeArr2 = (Type[]) listC0.toArray(new Type[0]);
        Type[] typeArr3 = (Type[]) Arrays.copyOf(typeArr2, typeArr2.length);
        int length2 = typeArr3.length;
        if (length2 != 0) {
            return length2 != 1 ? new s1.a(typeArr3) : (Type) kotlin.collections.o.w(typeArr3);
        }
        throw new KotlinReflectionNotSupportedError("Expected at least 1 type for compound type");
    }
}
