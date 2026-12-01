package kotlin.jvm.internal;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.1")
public final class k implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f58003a;

    public k(@NotNull Class<?> jClass, @NotNull String moduleName) {
        i.f(jClass, "jClass");
        i.f(moduleName, "moduleName");
        this.f58003a = jClass;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof k) {
            return i.a(this.f58003a, ((k) obj).f58003a);
        }
        return false;
    }

    @Override // kotlin.jvm.internal.c
    @NotNull
    public final Class<?> getJClass() {
        return this.f58003a;
    }

    public final int hashCode() {
        return this.f58003a.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.f58003a + " (Kotlin reflection is not available)";
    }
}
