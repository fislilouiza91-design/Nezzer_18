package rv1;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements c {
    public final n0 a;
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> b;
    public final u0 c;

    public d(@NotNull n0 n0Var, @NotNull Map map, @NotNull u0 u0Var) {
        if (n0Var == null) {
            d(0);
            throw null;
        }
        if (map == null) {
            d(1);
            throw null;
        }
        this.a = n0Var;
        this.b = map;
        this.c = u0Var;
    }

    public static /* synthetic */ void d(int i) {
        String str = (i == 3 || i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4 || i == 5) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "valueArguments";
        } else if (i == 2) {
            objArr[0] = "source";
        } else if (i == 3 || i == 4 || i == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i == 3) {
            objArr[1] = "getType";
        } else if (i == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i != 3 && i != 4 && i != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 4 && i != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // rv1.c
    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> a() {
        Map<kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>> map = this.b;
        if (map != null) {
            return map;
        }
        d(4);
        throw null;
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
    public final u0 f() {
        u0 u0Var = this.c;
        if (u0Var != null) {
            return u0Var;
        }
        d(5);
        throw null;
    }

    @Override // rv1.c
    @NotNull
    public final e0 getType() {
        n0 n0Var = this.a;
        if (n0Var != null) {
            return n0Var;
        }
        d(3);
        throw null;
    }

    public final String toString() {
        return kotlin.reflect.jvm.internal.impl.renderer.m.a.x(this, null);
    }
}
