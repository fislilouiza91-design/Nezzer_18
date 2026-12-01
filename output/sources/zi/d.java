package zi;

import android.content.Context;
import androidx.core.app.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f75385b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f75386a;

    public d(Context context) {
        this.f75386a = context;
    }

    public static b a() {
        b bVar = new b();
        bVar.f75384a = new v(f75385b.f75386a, null);
        return bVar;
    }

    public static d b(Context context) {
        if (f75385b == null) {
            synchronized (d.class) {
                try {
                    if (f75385b == null) {
                        if (context == null) {
                            throw new IllegalArgumentException("Context must not be null.");
                        }
                        f75385b = new d(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f75385b;
    }
}
