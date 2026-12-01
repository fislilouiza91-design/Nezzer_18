package kotlin.reflect;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface l<V> extends c<V> {

    public interface a<V> extends KFunction<V> {
    }

    @NotNull
    a<V> getGetter();

    boolean isConst();

    boolean isLateinit();
}
