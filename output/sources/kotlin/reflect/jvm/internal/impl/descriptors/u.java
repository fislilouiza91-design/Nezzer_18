package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rw1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nInlineClassRepresentation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InlineClassRepresentation.kt\norg/jetbrains/kotlin/descriptors/InlineClassRepresentation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class u<Type extends rw1.e> extends d1<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f f58396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Type f58397b;

    public u(@NotNull kotlin.reflect.jvm.internal.impl.name.f underlyingPropertyName, @NotNull Type underlyingType) {
        kotlin.jvm.internal.i.f(underlyingPropertyName, "underlyingPropertyName");
        kotlin.jvm.internal.i.f(underlyingType, "underlyingType");
        this.f58396a = underlyingPropertyName;
        this.f58397b = underlyingType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.d1
    public final boolean a(@NotNull kotlin.reflect.jvm.internal.impl.name.f fVar) {
        return kotlin.jvm.internal.i.a(this.f58396a, fVar);
    }

    @NotNull
    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f58396a + ", underlyingType=" + this.f58397b + ')';
    }
}
