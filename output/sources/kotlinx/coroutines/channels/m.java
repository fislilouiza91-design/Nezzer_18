package kotlinx.coroutines.channels;

import kotlinx.coroutines.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m<E> extends d<E> implements n<E> {
    @Override // kotlinx.coroutines.a
    public final void e0(boolean z12, @NotNull Throwable th2) {
        if (this.f59872d.q(false, th2) || z12) {
            return;
        }
        b0.a(th2, this.f59811c);
    }

    @Override // kotlinx.coroutines.a
    public final void g0(kotlin.l lVar) {
        this.f59872d.o(null);
    }

    @Override // kotlinx.coroutines.channels.n
    public final m getChannel() {
        return this;
    }
}
