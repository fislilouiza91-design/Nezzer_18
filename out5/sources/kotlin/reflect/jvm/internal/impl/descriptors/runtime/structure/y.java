package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.Collection;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y extends s implements cw1.t {

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c a;

    public y(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        this.a = fqName;
    }

    @Override // cw1.t
    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.c c() {
        return this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof y) {
            return kotlin.jvm.internal.i.a(this.a, ((y) obj).a);
        }
        return false;
    }

    @Override // cw1.d
    public final Collection getAnnotations() {
        return EmptyList.INSTANCE;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // cw1.d
    @Nullable
    public final cw1.a i(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.i.f(fqName, "fqName");
        return null;
    }

    @Override // cw1.t
    @NotNull
    public final EmptyList o() {
        return EmptyList.INSTANCE;
    }

    @NotNull
    public final String toString() {
        return y.class.getName() + ": " + this.a;
    }

    @Override // cw1.t
    @NotNull
    public final EmptyList v(@NotNull kv1.l lVar) {
        return EmptyList.INSTANCE;
    }
}
