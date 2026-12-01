package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class a<E> extends d<E> implements p {
    @Override // kotlinx.coroutines.n1
    public final boolean Q(@NotNull Throwable th) {
        b0.a(th, this.c);
        return true;
    }

    @Override // kotlinx.coroutines.n1
    public final void X(@Nullable Throwable th) {
        CancellationException cancellationException = null;
        if (th != null) {
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationException == null) {
                CancellationException cancellationException2 = new CancellationException(getClass().getSimpleName().concat(" was cancelled"));
                cancellationException2.initCause(th);
                cancellationException = cancellationException2;
            }
        }
        this.d.n(cancellationException);
    }
}
