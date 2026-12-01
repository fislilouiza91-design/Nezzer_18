package ow1;

import kotlin.reflect.jvm.internal.impl.types.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv1.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c extends a implements f {

    @NotNull
    public final p c;

    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.a aVar, @NotNull e0 receiverType, @Nullable kotlin.reflect.jvm.internal.impl.name.f fVar, @Nullable g gVar) {
        super(receiverType, gVar);
        kotlin.jvm.internal.i.f(receiverType, "receiverType");
        this.c = (p) aVar;
        this.d = fVar;
    }

    @Override // ow1.f
    @Nullable
    public final kotlin.reflect.jvm.internal.impl.name.f a() {
        return this.d;
    }

    @NotNull
    public final String toString() {
        return "Cxt { " + this.c + " }";
    }
}
