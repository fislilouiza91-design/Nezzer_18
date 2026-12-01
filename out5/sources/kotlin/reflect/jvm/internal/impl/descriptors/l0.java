package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l0 {

    @NotNull
    public final g a;

    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.types.i1> b;

    @Nullable
    public final l0 c;

    /* JADX WARN: Multi-variable type inference failed */
    public l0(@NotNull g classifierDescriptor, @NotNull List<? extends kotlin.reflect.jvm.internal.impl.types.i1> arguments, @Nullable l0 l0Var) {
        kotlin.jvm.internal.i.f(classifierDescriptor, "classifierDescriptor");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        this.a = classifierDescriptor;
        this.b = arguments;
        this.c = l0Var;
    }
}
