package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t0 extends h {

    @NotNull
    public final s0 a;

    public t0(@NotNull s0 s0Var) {
        this.a = s0Var;
    }

    @Override // kotlinx.coroutines.h
    public final void e(@Nullable Throwable th) {
        this.a.dispose();
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((Throwable) obj);
        return kotlin.l.a;
    }

    @NotNull
    public final String toString() {
        return "DisposeOnCancel[" + this.a + ']';
    }
}
