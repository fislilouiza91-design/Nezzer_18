package ng1;

import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.p0;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class n implements FeatureManager.a, yu1.g, zg0.c {
    public void accept(Object obj) {
    }

    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z) {
        if (z) {
            com.facebook.appevents.integrity.a aVar = com.facebook.appevents.integrity.a.a;
            if (dh1.a.b(com.facebook.appevents.integrity.a.class)) {
                return;
            }
            try {
                com.facebook.appevents.integrity.a aVar2 = com.facebook.appevents.integrity.a.a;
                aVar2.getClass();
                if (!dh1.a.b(aVar2)) {
                    try {
                        FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
                        com.facebook.internal.o oVarH = FetchedAppSettingsManager.h(com.facebook.p.b(), false);
                        if (oVarH != null) {
                            p0 p0Var = p0.a;
                            HashSet<String> hashSetF = p0.f(oVarH.r);
                            if (hashSetF != null) {
                                com.facebook.appevents.integrity.a.c = hashSetF;
                            }
                        }
                    } catch (Throwable th) {
                        dh1.a.a(aVar2, th);
                    }
                }
                HashSet hashSet = com.facebook.appevents.integrity.a.c;
                if (hashSet != null && !hashSet.isEmpty()) {
                    com.facebook.appevents.integrity.a.b = true;
                }
            } catch (Throwable th2) {
                dh1.a.a(com.facebook.appevents.integrity.a.class, th2);
            }
        }
    }

    public void onConfigUpdate(String str, Map map) {
        wf.c.a(str, map);
    }
}
