package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.1")
public final class k implements c {

    @NotNull
    public final Class<?> a;

    public k(@NotNull Class<?> jClass, @NotNull String moduleName) {
        i.f(jClass, "jClass");
        i.f(moduleName, "moduleName");
        this.a = jClass;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof k) {
            return i.a(this.a, ((k) obj).a);
        }
        return false;
    }

    @Override // kotlin.jvm.internal.c
    @NotNull
    public final Class<?> getJClass() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
