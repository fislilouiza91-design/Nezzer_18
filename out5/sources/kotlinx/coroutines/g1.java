package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.Volatile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class g1 extends j1 {

    @NotNull
    public static final AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(g1.class, "_invoked");

    @Volatile
    private volatile int _invoked;

    @NotNull
    public final kv1.l<Throwable, kotlin.l> e;

    /* JADX WARN: Multi-variable type inference failed */
    public g1(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        this.e = lVar;
    }

    @Override // kotlinx.coroutines.v
    public final void h(@Nullable Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.e.invoke(th);
        }
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
        h(th);
        return kotlin.l.a;
    }
}
