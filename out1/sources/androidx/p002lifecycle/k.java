package androidx.p002lifecycle;

import androidx.annotation.MainThread;
import java.util.ArrayDeque;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2928c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2926a = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayDeque f2929d = new ArrayDeque();

    @MainThread
    public final void a() {
        if (this.f2928c) {
            return;
        }
        try {
            this.f2928c = true;
            while (true) {
                ArrayDeque arrayDeque = this.f2929d;
                if (arrayDeque.isEmpty()) {
                    break;
                }
                if (!(this.f2927b || !this.f2926a)) {
                    break;
                }
                Runnable runnable = (Runnable) arrayDeque.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
        } finally {
            this.f2928c = false;
        }
    }
}
