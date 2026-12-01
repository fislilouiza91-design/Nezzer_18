package f1;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class c extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f52545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public static final a f52546c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public static final b f52547d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final d f52548a = new d();

    @NonNull
    public static c a() {
        if (f52545b != null) {
            return f52545b;
        }
        synchronized (c.class) {
            try {
                if (f52545b == null) {
                    f52545b = new c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f52545b;
    }

    public final boolean b() {
        return this.f52548a.b();
    }

    public final void c(@NonNull Runnable runnable) {
        d dVar = this.f52548a;
        if (dVar.f52551c == null) {
            synchronized (dVar.f52549a) {
                try {
                    if (dVar.f52551c == null) {
                        dVar.f52551c = d.a(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        dVar.f52551c.post(runnable);
    }
}
