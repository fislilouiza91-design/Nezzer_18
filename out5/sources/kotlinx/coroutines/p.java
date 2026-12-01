package kotlinx.coroutines;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p extends j1 implements o {

    @JvmField
    @NotNull
    public final n1 e;

    public p(@NotNull n1 n1Var) {
        this.e = n1Var;
    }

    @Override // kotlinx.coroutines.o
    public final boolean a(@NotNull Throwable th) {
        return i().H(th);
    }

    @Override // kotlinx.coroutines.v
    public final void h(@Nullable Throwable th) {
        this.e.w(i());
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
        h(th);
        return kotlin.l.a;
    }
}
