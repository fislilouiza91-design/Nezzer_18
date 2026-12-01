package nv1;

import anet.channel.session.h;
import kotlin.jvm.internal.i;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b<V> implements d<Object, V> {
    public V a;

    public b() {
        throw null;
    }

    @Override // nv1.d
    public final void a(@Nullable Object obj, @NotNull l<?> property, V v) {
        i.f(property, "property");
        c(property);
        this.a = v;
    }

    @Override // nv1.c
    public final V b(@Nullable Object obj, @NotNull l<?> property) {
        i.f(property, "property");
        return this.a;
    }

    public void c(@NotNull l property) {
        i.f(property, "property");
    }

    @NotNull
    public final String toString() {
        return h.c(new StringBuilder("ObservableProperty(value="), this.a, ')');
    }
}
