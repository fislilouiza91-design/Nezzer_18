package ng1;

import com.facebook.internal.FeatureManager;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class m implements FeatureManager.a, zg0.c {
    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z) {
        if (z) {
            sg1.i iVar = sg1.i.a;
            if (dh1.a.b(sg1.i.class)) {
                return;
            }
            try {
                sg1.i.b.set(true);
                sg1.i.a();
            } catch (Throwable th) {
                dh1.a.a(sg1.i.class, th);
            }
        }
    }

    public void onConfigUpdate(String str, Map map) {
        uf.a.a(new com.aliexpress.module.home.homev3.view.manager.f(str, map, 2));
    }
}
