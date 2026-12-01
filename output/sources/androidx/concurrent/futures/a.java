package androidx.concurrent.futures;

import com.aliexpress.android.aeflash.health.tools.StaticHook;
import com.aliexpress.android.aeflash.health.tools.e;
import com.facebook.internal.FeatureManager;
import pg1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements e, FeatureManager.a {
    public static StringBuilder a(long j12, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j12);
        sb2.append(str2);
        return sb2;
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z12) {
        if (z12) {
            d dVar = d.f65637a;
            if (dh1.a.b(d.class)) {
                return;
            }
            try {
                d.f65642f.set(true);
                return;
            } catch (Throwable th2) {
                dh1.a.a(d.class, th2);
                return;
            }
        }
        d dVar2 = d.f65637a;
        if (dh1.a.b(d.class)) {
            return;
        }
        try {
            d.f65642f.set(false);
        } catch (Throwable th3) {
            dh1.a.a(d.class, th3);
        }
    }

    @Override // com.aliexpress.android.aeflash.health.tools.e
    public Long get() {
        return Long.valueOf(StaticHook.f17513e);
    }
}
