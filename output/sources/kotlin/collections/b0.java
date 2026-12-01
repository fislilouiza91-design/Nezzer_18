package kotlin.collections;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0<T> implements Iterable<a0<? extends T>>, lv1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kv1.a<Iterator<T>> f57898a;

    /* JADX WARN: Multi-variable type inference failed */
    public b0(@NotNull kv1.a<? extends Iterator<? extends T>> aVar) {
        this.f57898a = aVar;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<a0<T>> iterator() {
        return new c0(this.f57898a.invoke());
    }
}
