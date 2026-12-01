package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final v f58754b;

    public x(@NotNull v vVar, @NotNull DeserializedContainerAbiStability abiStability) {
        kotlin.jvm.internal.i.f(abiStability, "abiStability");
        this.f58754b = vVar;
    }

    @NotNull
    public final String toString() {
        return x.class.getSimpleName() + ": " + this.f58754b;
    }
}
