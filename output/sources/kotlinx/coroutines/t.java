package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f60218b = AtomicIntegerFieldUpdater.newUpdater(t.class, "_handled");

    @Volatile
    private volatile int _handled;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public final Throwable f60219a;

    public t(boolean z12, @NotNull Throwable th2) {
        this.f60219a = th2;
        this._handled = z12 ? 1 : 0;
    }

    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f60219a + ']';
    }
}
