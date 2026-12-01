package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface v {

    public static final class a implements v {

        @NotNull
        public static final a a = new a();

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.v
        @NotNull
        public final kotlin.reflect.jvm.internal.impl.types.e0 a(@NotNull ProtoBuf$Type proto, @NotNull String flexibleId, @NotNull kotlin.reflect.jvm.internal.impl.types.n0 lowerBound, @NotNull kotlin.reflect.jvm.internal.impl.types.n0 upperBound) {
            kotlin.jvm.internal.i.f(proto, "proto");
            kotlin.jvm.internal.i.f(flexibleId, "flexibleId");
            kotlin.jvm.internal.i.f(lowerBound, "lowerBound");
            kotlin.jvm.internal.i.f(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    @NotNull
    kotlin.reflect.jvm.internal.impl.types.e0 a(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull String str, @NotNull kotlin.reflect.jvm.internal.impl.types.n0 n0Var, @NotNull kotlin.reflect.jvm.internal.impl.types.n0 n0Var2);
}
