package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t0 extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final s0 f60220a;

    public t0(@NotNull s0 s0Var) {
        this.f60220a = s0Var;
    }

    @Override // kotlinx.coroutines.h
    public final void e(@Nullable Throwable th2) {
        this.f60220a.dispose();
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((Throwable) obj);
        return kotlin.l.f58020a;
    }

    @NotNull
    public final String toString() {
        return "DisposeOnCancel[" + this.f60220a + ']';
    }
}
