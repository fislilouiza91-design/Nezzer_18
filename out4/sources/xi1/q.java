package xi1;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements w {
    public final Executor a;
    public final Object b = new Object();

    @Nullable
    public b c;

    public q(@NonNull Executor executor, @NonNull b bVar) {
        this.a = executor;
        this.c = bVar;
    }

    @Override // xi1.w
    public final void a(@NonNull g gVar) {
        if (gVar.m()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new p(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // xi1.w
    public final void zzc() {
        synchronized (this.b) {
            this.c = null;
        }
    }
}
