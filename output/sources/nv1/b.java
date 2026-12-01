package nv1;

import anet.channel.session.h;
import kotlin.jvm.internal.i;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b<V> implements d<Object, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V f63407a;

    public b() {
        throw null;
    }

    @Override // nv1.d
    public final void a(@Nullable Object obj, @NotNull l<?> property, V v12) {
        i.f(property, "property");
        c(property);
        this.f63407a = v12;
    }

    @Override // nv1.c
    public final V b(@Nullable Object obj, @NotNull l<?> property) {
        i.f(property, "property");
        return this.f63407a;
    }

    public void c(@NotNull l property) {
        i.f(property, "property");
    }

    @NotNull
    public final String toString() {
        return h.c(new StringBuilder("ObservableProperty(value="), this.f63407a, ')');
    }
}
