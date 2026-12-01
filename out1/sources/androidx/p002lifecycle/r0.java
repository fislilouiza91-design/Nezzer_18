package androidx.p002lifecycle;

import com.facebook.internal.FeatureManager;
import com.google.firebase.components.b;
import com.google.firebase.components.d;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.concurrent.ScheduledExecutorService;
import vg1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class r0 implements d, FeatureManager.a {
    public static String a(Class cls, String str) {
        return str + cls;
    }

    public void b(boolean z10) {
        if (z10) {
            a aVar = a.a;
            if (dh1.a.b(a.class)) {
                return;
            }
            try {
                a.b = true;
                a.a.b();
            } catch (Throwable th2) {
                dh1.a.a(a.class, th2);
            }
        }
    }

    public Object create(b bVar) {
        return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
    }
}
