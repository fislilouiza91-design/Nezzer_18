package uw1;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.f1;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.u0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m implements f {

    @NotNull
    public static final m a = new m();

    @Override // uw1.f
    public final boolean a(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        n0 n0VarB;
        f1 f1Var = javaMethodDescriptor.e().get(1);
        qv1.m.b bVar = qv1.m.d;
        kotlin.jvm.internal.i.c(f1Var);
        kotlin.reflect.jvm.internal.impl.descriptors.z zVarJ = DescriptorUtilsKt.j(f1Var);
        bVar.getClass();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarA = FindClassInModuleKt.a(zVarJ, qv1.n.a.R);
        if (dVarA == null) {
            n0VarB = null;
        } else {
            c1.b.getClass();
            c1 c1Var = c1.c;
            List<z0> parameters = dVarA.g().getParameters();
            kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
            Object objZ = kotlin.collections.y.Z(parameters);
            kotlin.jvm.internal.i.e(objZ, "single(...)");
            n0VarB = h0.b(c1Var, dVarA, kotlin.collections.q.b(new u0((z0) objZ)));
        }
        if (n0VarB == null) {
            return false;
        }
        e0 type = f1Var.getType();
        kotlin.jvm.internal.i.e(type, "getType(...)");
        return sw1.c.i(n0VarB, p1.g(type, false));
    }

    @Override // uw1.f
    @Nullable
    public final String b(@NotNull JavaMethodDescriptor javaMethodDescriptor) {
        return f.a.a(this, javaMethodDescriptor);
    }

    @Override // uw1.f
    @NotNull
    public final String getDescription() {
        return "second parameter must be of type KProperty<*> or its supertype";
    }
}
