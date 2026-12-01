package androidx.p004lifecycle;

import androidx.annotation.MainThread;
import java.util.ArrayDeque;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3456c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3454a = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayDeque f3457d = new ArrayDeque();

    @MainThread
    public final void a() {
        if (this.f3456c) {
            return;
        }
        try {
            this.f3456c = true;
            while (true) {
                ArrayDeque arrayDeque = this.f3457d;
                if (arrayDeque.isEmpty()) {
                    break;
                }
                if (!(this.f3455b || !this.f3454a)) {
                    break;
                }
                Runnable runnable = (Runnable) arrayDeque.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
        } finally {
            this.f3456c = false;
        }
    }
}
