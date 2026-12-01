package androidx.core.os;

import android.os.CancellationSignal;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f1849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CancellationSignal f1850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1851d;

    @RequiresApi(16)
    public static class a {
        @DoNotInline
        public static void a(Object obj) {
            ((CancellationSignal) obj).cancel();
        }

        @DoNotInline
        public static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    public interface b {
        void onCancel();
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.f1848a) {
                    return;
                }
                this.f1848a = true;
                this.f1851d = true;
                b bVar = this.f1849b;
                CancellationSignal cancellationSignal = this.f1850c;
                if (bVar != null) {
                    try {
                        bVar.onCancel();
                    } catch (Throwable th2) {
                        synchronized (this) {
                            this.f1851d = false;
                            notifyAll();
                            throw th2;
                        }
                    }
                }
                if (cancellationSignal != null) {
                    a.a(cancellationSignal);
                }
                synchronized (this) {
                    this.f1851d = false;
                    notifyAll();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void b(@Nullable b bVar) {
        synchronized (this) {
            while (this.f1851d) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f1849b == bVar) {
                return;
            }
            this.f1849b = bVar;
            if (this.f1848a) {
                bVar.onCancel();
            }
        }
    }
}
