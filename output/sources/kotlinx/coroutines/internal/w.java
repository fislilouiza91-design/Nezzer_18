package kotlinx.coroutines.internal;

import com.taobao.tao.util.OssImageUrlStrategy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class w {
    @Nullable
    public abstract Object a(@Nullable Object obj);

    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + kotlinx.coroutines.g0.a(this);
    }
}
