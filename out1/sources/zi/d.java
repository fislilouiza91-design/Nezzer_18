package zi;

import android.content.Context;
import androidx.core.app.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f17477b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17478a;

    public d(Context context) {
        this.f17478a = context;
    }

    public static b a() {
        b bVar = new b();
        bVar.f17476a = new v(f17477b.f17478a, null);
        return bVar;
    }

    public static d b(Context context) {
        if (f17477b == null) {
            synchronized (d.class) {
                try {
                    if (f17477b == null) {
                        if (context == null) {
                            throw new IllegalArgumentException("Context must not be null.");
                        }
                        f17477b = new d(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17477b;
    }
}
