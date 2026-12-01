package androidx.core.util;

import com.aliexpress.module.launcher.biz.task.InitSecurityBridge;
import com.aliexpress.module.share.service.pojo.PublisherCommissionResp;
import com.aliexpress.module.share.service.pojo.ShareContentResp;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.internal.FeatureManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements APSecuritySdk.InitResultListener, FeatureManager.a, yu1.c {
    public static String a(StringBuilder sb2, String str, Object obj) {
        sb2.append(obj);
        sb2.append(str);
        return sb2.toString();
    }

    public Object apply(Object obj, Object obj2) {
        return new Pair((ShareContentResp) obj, (PublisherCommissionResp) obj2);
    }

    public void b(boolean z10) {
        if (z10) {
            ProtectedModeManager protectedModeManager = ProtectedModeManager.a;
            if (dh1.a.b(ProtectedModeManager.class)) {
                return;
            }
            try {
                ProtectedModeManager.b = true;
                ProtectedModeManager.a.a();
            } catch (Throwable th2) {
                dh1.a.a(ProtectedModeManager.class, th2);
            }
        }
    }

    public void onResult(APSecuritySdk.TokenResult tokenResult) {
        InitSecurityBridge.b(tokenResult);
    }
}
