package androidx.fragment.app;

import com.aliexpress.module.settings.network.NetworkMultiPathConfig;
import com.facebook.internal.FeatureManager;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements FeatureManager.a, uu1.n, zg0.c {
    public static StringBuilder a(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        return sb2;
    }

    public void b(boolean z10) {
        if (z10) {
            com.facebook.p.q = true;
        }
    }

    public void onConfigUpdate(String str, Map map) {
        NetworkMultiPathConfig.a(str, map);
    }

    public void subscribe(uu1.m mVar) {
        d20.f.k(mVar);
    }
}
