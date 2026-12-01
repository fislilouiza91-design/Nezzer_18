package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class p0 extends h0 {
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    public void n(@NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.name.f name) {
        kotlin.jvm.internal.i.f(name, "name");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.descriptors.q0 p() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h0
    @NotNull
    public final h0.a s(@NotNull cw1.q method, @NotNull ArrayList arrayList, @NotNull kotlin.reflect.jvm.internal.impl.types.e0 e0Var, @NotNull List valueParameters) {
        kotlin.jvm.internal.i.f(method, "method");
        kotlin.jvm.internal.i.f(valueParameters, "valueParameters");
        return new h0.a(e0Var, valueParameters, arrayList, EmptyList.INSTANCE);
    }
}
