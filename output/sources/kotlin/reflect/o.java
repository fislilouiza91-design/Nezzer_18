package kotlin.reflect;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface o<D, E, V> extends l<V>, kv1.p<D, E, V> {

    public interface a<D, E, V> extends l.a<V>, kv1.p<D, E, V> {
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    Object getDelegate(D d12, E e12);

    @Override // kotlin.reflect.l
    @NotNull
    a<D, E, V> getGetter();
}
