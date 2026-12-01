package androidx.p004lifecycle;

import com.facebook.internal.FeatureManager;
import com.google.firebase.components.b;
import com.google.firebase.components.d;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import vg1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class r0 implements d, FeatureManager.a {
    public static String a(Class cls, String str) {
        return str + cls;
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z12) {
        if (z12) {
            a aVar = a.f71503a;
            if (dh1.a.b(a.class)) {
                return;
            }
            try {
                a.f71504b = true;
                a.f71503a.b();
            } catch (Throwable th2) {
                dh1.a.a(a.class, th2);
            }
        }
    }

    @Override // com.google.firebase.components.d
    public Object create(b bVar) {
        return ExecutorsRegistrar.f46408c.get();
    }
}
