package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface g<A> {
    @NotNull
    ArrayList a(@NotNull k0.a aVar);

    @NotNull
    List<A> b(@NotNull k0 k0Var, @NotNull ProtoBuf$EnumEntry protoBuf$EnumEntry);

    @NotNull
    List c(@NotNull k0 k0Var, @NotNull GeneratedMessageLite.ExtendableMessage extendableMessage, @NotNull AnnotatedCallableKind annotatedCallableKind, int i, @NotNull ProtoBuf$ValueParameter protoBuf$ValueParameter);

    @NotNull
    List d(@NotNull k0 k0Var, @NotNull GeneratedMessageLite.ExtendableMessage extendableMessage, @NotNull AnnotatedCallableKind annotatedCallableKind);

    @NotNull
    List g(@NotNull k0 k0Var, @NotNull GeneratedMessageLite.ExtendableMessage extendableMessage, @NotNull AnnotatedCallableKind annotatedCallableKind);

    @NotNull
    ArrayList h(@NotNull ProtoBuf$TypeParameter protoBuf$TypeParameter, @NotNull gw1.d dVar);

    @NotNull
    List<A> i(@NotNull k0 k0Var, @NotNull ProtoBuf$Property protoBuf$Property);

    @NotNull
    ArrayList j(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull gw1.d dVar);

    @NotNull
    List<A> k(@NotNull k0 k0Var, @NotNull ProtoBuf$Property protoBuf$Property);
}
