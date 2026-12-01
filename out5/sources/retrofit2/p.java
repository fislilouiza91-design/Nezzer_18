package retrofit2;

import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p implements d<Object> {
    public final /* synthetic */ kotlinx.coroutines.j a;

    public p(kotlinx.coroutines.j jVar) {
        this.a = jVar;
    }

    @Override // retrofit2.d
    public final void a(@NotNull b<Object> call, @NotNull Throwable th) {
        kotlin.jvm.internal.i.g(call, "call");
        this.a.resumeWith(Result.m42constructorimpl(kotlin.g.a(th)));
    }

    @Override // retrofit2.d
    public final void b(@NotNull b<Object> call, @NotNull z<Object> zVar) {
        kotlin.jvm.internal.i.g(call, "call");
        this.a.resumeWith(Result.m42constructorimpl(zVar));
    }
}
