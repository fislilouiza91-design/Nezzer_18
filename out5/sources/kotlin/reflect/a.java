package kotlin.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.ExperimentalStdlibApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@ExperimentalStdlibApi
public final class a implements GenericArrayType, Type {

    @NotNull
    public final Type a;

    public a(@NotNull Type elementType) {
        kotlin.jvm.internal.i.f(elementType, "elementType");
        this.a = elementType;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof GenericArrayType) {
            return kotlin.jvm.internal.i.a(this.a, ((GenericArrayType) obj).getGenericComponentType());
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    @NotNull
    public final Type getGenericComponentType() {
        return this.a;
    }

    @Override // java.lang.reflect.Type
    @NotNull
    public final String getTypeName() {
        return t.a(this.a) + "[]";
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        return getTypeName();
    }
}
