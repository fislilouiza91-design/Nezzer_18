package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.internal.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j<T> extends z<T> {
    @Override // kotlinx.coroutines.n1
    public final boolean H(@NotNull Throwable th) {
        if (th instanceof ChildCancelledException) {
            return true;
        }
        return w(th);
    }
}
