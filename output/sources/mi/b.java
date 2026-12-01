package mi;

import android.app.Activity;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f61896c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f61897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<Activity> f61898b;

    static {
        b bVar = new b();
        bVar.f61897a = false;
        f61896c = bVar;
    }

    @Nullable
    public final Activity a() {
        WeakReference<Activity> weakReference = this.f61898b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
