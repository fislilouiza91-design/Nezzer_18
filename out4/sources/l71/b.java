package l71;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import o71.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean a = false;

    public static void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1452354558")) {
            iSurgeon.surgeon$dispatch("-1452354558", new Object[]{Boolean.valueOf(z)});
            return;
        }
        a = z;
        try {
            Field declaredField = FirebaseAnalytics.class.getDeclaredField("zzb");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(FirebaseAnalytics.getInstance(g71.a.c().b()));
            if (obj != null) {
                Bundle bundle = new Bundle();
                Method method = obj.getClass().getMethod("zzG", Bundle.class);
                if (z) {
                    bundle.putString("ad_storage", "granted");
                    bundle.putString("analytics_storage", "granted");
                    bundle.putString("ad_user_data", "granted");
                    bundle.putString("ad_personalization", "granted");
                } else {
                    bundle.putString("ad_storage", "denied");
                    bundle.putString("analytics_storage", "denied");
                    bundle.putString("ad_user_data", "denied");
                    bundle.putString("ad_personalization", "denied");
                }
                method.invoke(obj, bundle);
                c.c("FirebaseConsentUtil", "firebaseSetConsent var2:" + bundle);
            }
        } catch (Exception e) {
            c.b("FirebaseConsentUtil", "firebaseSetConsent error:" + e);
        }
    }
}
