package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.Volatile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class m extends t {

    @NotNull
    public static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(m.class, "_resumed");

    @Volatile
    private volatile int _resumed;

    public m(@NotNull j jVar, @Nullable Throwable th, boolean z) {
        if (th == null) {
            th = new CancellationException("Continuation " + jVar + " was cancelled normally");
        }
        super(z, th);
        this._resumed = 0;
    }
}
