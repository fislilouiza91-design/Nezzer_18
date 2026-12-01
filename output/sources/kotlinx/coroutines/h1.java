package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h1 extends m1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final kv1.l<Throwable, kotlin.l> f60029e;

    /* JADX WARN: Multi-variable type inference failed */
    public h1(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        this.f60029e = lVar;
    }

    @Override // kotlinx.coroutines.v
    public final void h(@Nullable Throwable th2) {
        this.f60029e.invoke(th2);
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
        h(th2);
        return kotlin.l.f58020a;
    }
}
