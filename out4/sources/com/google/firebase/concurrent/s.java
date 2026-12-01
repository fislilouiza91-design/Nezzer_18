package com.google.firebase.concurrent;

import com.aliexpress.module.module_store.SellerStoreActivity;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.p0;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class s implements com.google.firebase.components.d, FeatureManager.a, zg0.c {
    @Override // com.facebook.internal.FeatureManager.a
    public void b(boolean z) {
        if (z) {
            ModelManager modelManager = ModelManager.a;
            if (dh1.a.b(ModelManager.class)) {
                return;
            }
            try {
                p0.K(new tg1.c());
            } catch (Throwable th) {
                dh1.a.a(ModelManager.class, th);
            }
        }
    }

    @Override // com.google.firebase.components.d
    public Object create(com.google.firebase.components.b bVar) {
        return ExecutorsRegistrar.b.get();
    }

    public void onConfigUpdate(String str, Map map) {
        String str2 = SellerStoreActivity.SELLER_ADMINSEQ;
        if (map == null) {
            return;
        }
        if (map.containsKey("use_new_store_url")) {
            ib0.a.c().A("use_new_store_url", (String) map.get("use_new_store_url"));
        }
        if (map.containsKey("support_pre_download")) {
            ib0.a.c().A("support_pre_download", (String) map.get("support_pre_download"));
        }
    }
}
