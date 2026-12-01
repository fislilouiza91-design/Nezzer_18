package av1;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface g<T> {
    void clear();

    boolean isEmpty();

    boolean offer(@NonNull T t7);

    @Nullable
    T poll() throws Exception;
}
