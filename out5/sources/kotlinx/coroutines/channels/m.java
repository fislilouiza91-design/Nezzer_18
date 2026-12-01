package kotlinx.coroutines.channels;

import kotlinx.coroutines.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m<E> extends d<E> implements n<E> {
    @Override // kotlinx.coroutines.a
    public final void e0(boolean z, @NotNull Throwable th) {
        if (this.d.q(false, th) || z) {
            return;
        }
        b0.a(th, this.c);
    }

    @Override // kotlinx.coroutines.a
    public final void g0(kotlin.l lVar) {
        this.d.o(null);
    }

    @Override // kotlinx.coroutines.channels.n
    public final m getChannel() {
        return this;
    }
}
