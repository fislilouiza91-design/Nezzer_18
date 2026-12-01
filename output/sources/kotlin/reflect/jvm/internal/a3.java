package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final WeakReference<ClassLoader> f58080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f58081b;

    public a3(@NotNull ClassLoader classLoader) {
        this.f58080a = new WeakReference<>(classLoader);
        this.f58081b = System.identityHashCode(classLoader);
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof a3) && this.f58080a.get() == ((a3) obj).f58080a.get();
    }

    public final int hashCode() {
        return this.f58081b;
    }

    @NotNull
    public final String toString() {
        String string;
        ClassLoader classLoader = this.f58080a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
