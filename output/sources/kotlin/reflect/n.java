package kotlin.reflect;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface n<T, V> extends l<V>, kv1.l<T, V> {

    public interface a<T, V> extends l.a<V>, kv1.l<T, V> {
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    Object getDelegate(T t7);

    @Override // kotlin.reflect.l
    @NotNull
    a<T, V> getGetter();
}
