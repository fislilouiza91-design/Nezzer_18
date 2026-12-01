package vv1;

import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class i implements u {

    @NotNull
    public static final i b = new i();

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.u
    public final void a(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d descriptor, @NotNull ArrayList arrayList) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.u
    public final void b(@NotNull CallableMemberDescriptor descriptor) {
        kotlin.jvm.internal.i.f(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }
}
