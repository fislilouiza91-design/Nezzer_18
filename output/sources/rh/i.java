package rh;

import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Runnable> f67442a;

    public i(@NonNull Runnable runnable) {
        this.f67442a = new WeakReference<>(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f67442a.get();
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }
}
