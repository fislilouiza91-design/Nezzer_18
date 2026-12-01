package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final g f58319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.types.i1> f58320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final l0 f58321c;

    /* JADX WARN: Multi-variable type inference failed */
    public l0(@NotNull g classifierDescriptor, @NotNull List<? extends kotlin.reflect.jvm.internal.impl.types.i1> arguments, @Nullable l0 l0Var) {
        kotlin.jvm.internal.i.f(classifierDescriptor, "classifierDescriptor");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        this.f58319a = classifierDescriptor;
        this.f58320b = arguments;
        this.f58321c = l0Var;
    }
}
