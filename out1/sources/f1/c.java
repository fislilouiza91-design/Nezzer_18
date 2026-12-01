package f1;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class c extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f13250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public static final a f13251c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public static final b f13252d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final d f13253a = new d();

    @NonNull
    public static c a() {
        if (f13250b != null) {
            return f13250b;
        }
        synchronized (c.class) {
            try {
                if (f13250b == null) {
                    f13250b = new c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f13250b;
    }

    public final boolean b() {
        return this.f13253a.b();
    }

    public final void c(@NonNull Runnable runnable) {
        d dVar = this.f13253a;
        if (dVar.f13256c == null) {
            synchronized (dVar.f13254a) {
                try {
                    if (dVar.f13256c == null) {
                        dVar.f13256c = d.a(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        dVar.f13256c.post(runnable);
    }
}
