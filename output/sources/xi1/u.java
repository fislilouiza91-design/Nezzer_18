package xi1;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f73092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f73093b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public e f73094c;

    public u(@NonNull Executor executor, @NonNull e eVar) {
        this.f73092a = executor;
        this.f73094c = eVar;
    }

    @Override // xi1.w
    public final void a(@NonNull g gVar) {
        if (gVar.o()) {
            synchronized (this.f73093b) {
                try {
                    if (this.f73094c == null) {
                        return;
                    }
                    this.f73092a.execute(new t(this, gVar));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // xi1.w
    public final void zzc() {
        synchronized (this.f73093b) {
            this.f73094c = null;
        }
    }
}
