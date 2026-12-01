package ng1;

import androidx.lifecycle.r0;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements FetchedAppSettingsManager.a {
    @Override // com.facebook.internal.FetchedAppSettingsManager.a
    public final void onSuccess() {
        FeatureManager featureManager = FeatureManager.a;
        FeatureManager.a(new com.aliexpress.framework.pojo.b(), FeatureManager.Feature.AAM);
        FeatureManager.a(new r0(), FeatureManager.Feature.RestrictiveDataFiltering);
        FeatureManager.a(new com.google.firebase.concurrent.s(), FeatureManager.Feature.PrivacyProtection);
        FeatureManager.a(new com.alibaba.felin.core.popup.a(), FeatureManager.Feature.EventDeactivation);
        FeatureManager.a(new m(), FeatureManager.Feature.IapLogging);
        FeatureManager.a(new androidx.core.util.c(), FeatureManager.Feature.ProtectedMode);
        FeatureManager.a(new com.aliexpress.module.placeorder.service.internal.preload.creator.galaxy.impl.a(), FeatureManager.Feature.MACARuleMatching);
        FeatureManager.a(new n(), FeatureManager.Feature.BlocklistEvents);
        FeatureManager.a(new com.aliexpress.module.view.im.e(), FeatureManager.Feature.FilterRedactedEvents);
        FeatureManager.a(new com.alibaba.fastjson.serializer.a(), FeatureManager.Feature.FilterSensitiveParams);
        FeatureManager.a(new com.alibaba.fastjson.serializer.b(), FeatureManager.Feature.CloudBridge);
    }
}
