package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.Volatile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g1 extends j1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f60024f = AtomicIntegerFieldUpdater.newUpdater(g1.class, "_invoked");

    @Volatile
    private volatile int _invoked;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final kv1.l<Throwable, kotlin.l> f60025e;

    /* JADX WARN: Multi-variable type inference failed */
    public g1(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        this.f60025e = lVar;
    }

    @Override // kotlinx.coroutines.v
    public final void h(@Nullable Throwable th2) {
        if (f60024f.compareAndSet(this, 0, 1)) {
            this.f60025e.invoke(th2);
        }
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th2) {
        h(th2);
        return kotlin.l.f58020a;
    }
}
