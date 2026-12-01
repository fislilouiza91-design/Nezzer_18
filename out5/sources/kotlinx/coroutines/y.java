package kotlinx.coroutines;

import java.lang.Throwable;
import kotlinx.coroutines.y;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@ExperimentalCoroutinesApi
public interface y<T extends Throwable & y<T>> {
    @Nullable
    T createCopy();
}
