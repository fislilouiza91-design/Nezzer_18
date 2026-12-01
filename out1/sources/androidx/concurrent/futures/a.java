package androidx.concurrent.futures;

import com.aliexpress.android.aeflash.health.tools.StaticHook;
import com.aliexpress.android.aeflash.health.tools.e;
import com.facebook.internal.FeatureManager;
import pg1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements e, FeatureManager.a {
    public static StringBuilder a(long j10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j10);
        sb2.append(str2);
        return sb2;
    }

    public void b(boolean z10) {
        if (z10) {
            d dVar = d.a;
            if (dh1.a.b(d.class)) {
                return;
            }
            try {
                d.f.set(true);
                return;
            } catch (Throwable th2) {
                dh1.a.a(d.class, th2);
                return;
            }
        }
        d dVar2 = d.a;
        if (dh1.a.b(d.class)) {
            return;
        }
        try {
            d.f.set(false);
        } catch (Throwable th3) {
            dh1.a.a(d.class, th3);
        }
    }

    public Long get() {
        return Long.valueOf(StaticHook.e);
    }
}
