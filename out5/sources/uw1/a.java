package uw1;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<K, V> implements Iterable<V>, lv1.a {

    /* JADX INFO: renamed from: uw1.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0159a<K, V, T extends V> {
        public final int a;

        public AbstractC0159a(int i) {
            this.a = i;
        }
    }

    @NotNull
    public abstract c<V> a();

    public final boolean isEmpty() {
        return ((e) this).a.a() == 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<V> iterator() {
        return a().iterator();
    }
}
