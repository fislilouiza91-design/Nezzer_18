package androidx.fragment.app;

import com.aliexpress.module.settings.network.NetworkMultiPathConfig;
import com.facebook.internal.FeatureManager;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements FeatureManager.a, uu1.n, zg0.c {
    public static StringBuilder a(int i12, String str) {
        StringBuilder sb2 = new StringBuilder(i12);
        sb2.append(str);
        return sb2;
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z12) {
        if (z12) {
            com.facebook.p.f42898q = true;
        }
    }

    @Override // zg0.c
    public void onConfigUpdate(String str, Map map) {
        NetworkMultiPathConfig.a(str, map);
    }

    @Override // uu1.n
    public void subscribe(uu1.m mVar) {
        d20.f.k(mVar);
    }
}
