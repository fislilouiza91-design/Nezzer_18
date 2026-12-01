package kotlinx.coroutines;

import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x1 extends m1 {

    @NotNull
    public final j e;

    public x1(@NotNull j jVar) {
        this.e = jVar;
    }

    @Override // kotlinx.coroutines.v
    public final void h(@Nullable Throwable th) {
        this.e.resumeWith(Result.m42constructorimpl(kotlin.l.a));
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
        h(th);
        return kotlin.l.a;
    }
}
