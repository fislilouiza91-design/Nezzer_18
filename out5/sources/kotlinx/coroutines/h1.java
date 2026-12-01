package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h1 extends m1 {

    @NotNull
    public final kv1.l<Throwable, kotlin.l> e;

    /* JADX WARN: Multi-variable type inference failed */
    public h1(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        this.e = lVar;
    }

    @Override // kotlinx.coroutines.v
    public final void h(@Nullable Throwable th) {
        this.e.invoke(th);
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
        h(th);
        return kotlin.l.a;
    }
}
