package ow1;

import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b extends a implements f {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.d c;

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.d dVar, @NotNull e0 receiverType, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar) {
        super(receiverType, null);
        kotlin.jvm.internal.i.f(receiverType, "receiverType");
        this.c = dVar;
        this.d = fVar;
    }

    @Override // ow1.f
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f a() {
        return this.d;
    }

    @NotNull
    public final String toString() {
        return getType() + ": Ctx { " + this.c + " }";
    }
}
