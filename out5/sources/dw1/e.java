package dw1;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements rv1.c {

    @NotNull
    public static final e a = new e();

    @Override // rv1.c
    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // rv1.c
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        kotlin.reflect.jvm.internal.impl.descriptors.d dVarD = DescriptorUtilsKt.d(this);
        if (dVarD != null) {
            if (qw1.i.f(dVarD)) {
                dVarD = null;
            }
            if (dVarD != null) {
                return DescriptorUtilsKt.c(dVarD);
            }
        }
        return null;
    }

    @Override // rv1.c
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.u0 f() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // rv1.c
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.types.e0 getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @NotNull
    public final String toString() {
        return "[EnhancedType]";
    }
}
