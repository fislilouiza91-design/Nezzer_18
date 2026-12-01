package il;

import android.app.Application;
import com.alibaba.sdk.android.media.upload.Upload$UploadImpl;
import com.google.android.gms.cloudmessaging.h;
import com.google.android.gms.cloudmessaging.i;
import ol.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public static volatile a b;
    public final Upload$UploadImpl a = Upload$UploadImpl.a();

    public a() {
        if (ll.a.b == null) {
            synchronized (ll.a.class) {
                try {
                    if (ll.a.b == null) {
                        ll.a.b = new ll.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static a b() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final synchronized void a(Application application) {
        try {
            if (application == null) {
                throw new IllegalArgumentException(" context can not be initialized with null");
            }
            e.a(new h(application, 1));
            new Thread((Runnable) new i(application, 2)).start();
        } catch (Throwable th) {
            throw th;
        }
    }
}
