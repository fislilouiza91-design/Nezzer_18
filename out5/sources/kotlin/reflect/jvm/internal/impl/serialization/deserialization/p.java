package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDeserializedClassDataFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeserializedClassDataFinder.kt\norg/jetbrains/kotlin/serialization/deserialization/DeserializedClassDataFinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
public final class p implements i {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.descriptors.i0 a;

    public p(@NotNull kotlin.reflect.jvm.internal.impl.descriptors.i0 i0Var) {
        this.a = i0Var;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.i
    @Nullable
    public final h a(@NotNull kotlin.reflect.jvm.internal.impl.name.b classId) {
        h hVarA;
        kotlin.jvm.internal.i.f(classId, "classId");
        for (kotlin.reflect.jvm.internal.impl.descriptors.d0 d0Var : kotlin.reflect.jvm.internal.impl.descriptors.h0.c(this.a, classId.a)) {
            if ((d0Var instanceof q) && (hVarA = ((q) d0Var).z0().a(classId)) != null) {
                return hVarA;
            }
        }
        return null;
    }
}
