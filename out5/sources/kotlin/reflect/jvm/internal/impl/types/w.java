package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class w {
    @NotNull
    public i1 a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.z0 z0Var, @NotNull aw1.a typeAttr, @NotNull h1 typeParameterUpperBoundEraser, @NotNull e0 e0Var) {
        kotlin.jvm.internal.i.f(typeAttr, "typeAttr");
        kotlin.jvm.internal.i.f(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        return new k1(e0Var, Variance.OUT_VARIANCE);
    }
}
