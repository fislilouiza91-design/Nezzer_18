package uw1;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<K, V> implements Iterable<V>, lv1.a {

    /* JADX INFO: renamed from: uw1.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC1007a<K, V, T extends V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f71054a;

        public AbstractC1007a(int i12) {
            this.f71054a = i12;
        }
    }

    @NotNull
    public abstract c<V> a();

    public final boolean isEmpty() {
        return ((e) this).f71068a.a() == 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<V> iterator() {
        return a().iterator();
    }
}
