package xi1;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f73081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f73082b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public b f73083c;

    public q(@NonNull Executor executor, @NonNull b bVar) {
        this.f73081a = executor;
        this.f73083c = bVar;
    }

    @Override // xi1.w
    public final void a(@NonNull g gVar) {
        if (gVar.m()) {
            synchronized (this.f73082b) {
                try {
                    if (this.f73083c == null) {
                        return;
                    }
                    this.f73081a.execute(new p(this));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // xi1.w
    public final void zzc() {
        synchronized (this.f73082b) {
            this.f73083c = null;
        }
    }
}
