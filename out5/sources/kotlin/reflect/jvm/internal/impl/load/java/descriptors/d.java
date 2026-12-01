package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.jvm.internal.i;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.n0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends e {

    @NotNull
    public final t0 C;

    @Nullable
    public final t0 D;

    @NotNull
    public final n0 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d ownerDescriptor, @NotNull t0 t0Var, @Nullable t0 t0Var2, @NotNull n0 n0Var) {
        super(ownerDescriptor, rv1.g.a.a, t0Var.p(), t0Var.getVisibility(), t0Var2 != null, n0Var.getName(), t0Var.f(), null, CallableMemberDescriptor.Kind.DECLARATION, false, null);
        i.f(ownerDescriptor, "ownerDescriptor");
        this.C = t0Var;
        this.D = t0Var2;
        this.E = n0Var;
    }
}
