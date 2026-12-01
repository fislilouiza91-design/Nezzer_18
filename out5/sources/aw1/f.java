package aw1;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.h1;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.k1;
import kotlin.reflect.jvm.internal.impl.types.p1;
import kotlin.reflect.jvm.internal.impl.types.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends w {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JavaTypeFlexibility.values().length];
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JavaTypeFlexibility.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.w
    @NotNull
    public final i1 a(@NotNull z0 z0Var, @NotNull aw1.a typeAttr, @NotNull h1 typeParameterUpperBoundEraser, @NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(typeAttr, "typeAttr");
        kotlin.jvm.internal.i.f(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        if (!(typeAttr instanceof aw1.a)) {
            return super.a(z0Var, typeAttr, typeParameterUpperBoundEraser, e0Var);
        }
        if (!typeAttr.c) {
            typeAttr = typeAttr.c(JavaTypeFlexibility.INFLEXIBLE);
        }
        int i = a.a[typeAttr.b.ordinal()];
        if (i == 1) {
            return new k1(e0Var, Variance.INVARIANT);
        }
        if (i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (!z0Var.i().getAllowsOutPosition()) {
            return new k1(DescriptorUtilsKt.e(z0Var).n(), Variance.INVARIANT);
        }
        List<z0> parameters = e0Var.F0().getParameters();
        kotlin.jvm.internal.i.e(parameters, "getParameters(...)");
        return !parameters.isEmpty() ? new k1(e0Var, Variance.OUT_VARIANCE) : p1.k(z0Var, typeAttr);
    }
}
