package xi1;

import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z implements Executor {
    public final ri1.a a;

    public z() {
        ri1.a aVar = new ri1.a(Looper.getMainLooper());
        Looper.getMainLooper();
        this.a = aVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.a.post(runnable);
    }
}
