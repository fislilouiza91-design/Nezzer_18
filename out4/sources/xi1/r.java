package xi1;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements w {
    public final Executor a;
    public final Object b = new Object();

    @Nullable
    public c c;

    public r(@NonNull Executor executor, @NonNull c cVar) {
        this.a = executor;
        this.c = cVar;
    }

    @Override // xi1.w
    public final void a(@NonNull g gVar) {
        synchronized (this.b) {
            try {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new com.soundcloud.android.crop.f(this, gVar, 1));
            } catch (Throwable th) {
                throw th;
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
