package k50;

import android.os.Bundle;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.orange.OrangeConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.i;
import vg0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public final boolean a(@Nullable FirebaseAnalytics firebaseAnalytics) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "867940731")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("867940731", new Object[]{this, firebaseAnalytics})).booleanValue();
        }
        return (firebaseAnalytics == null || d.i().f() == 1 || !"true".equals(OrangeConfig.getInstance().getConfig(InitSecurityBridge.ORANGE_APP_CONFIG_GROUP, "firebase_event_switch", "false"))) ? false : true;
    }

    public final void b(@Nullable FirebaseAnalytics firebaseAnalytics, @Nullable String str) {
        String strSubstring;
        String strConcat;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "712807492")) {
            iSurgeon.surgeon$dispatch("712807492", new Object[]{this, firebaseAnalytics, str});
            return;
        }
        Bundle bundle = new Bundle();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "91467879")) {
            strConcat = (String) iSurgeon2.surgeon$dispatch("91467879", new Object[]{this, str});
        } else {
            String appLanguage = i.e().getAppLanguage();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-269798635")) {
                strConcat = (String) iSurgeon3.surgeon$dispatch("-269798635", new Object[]{this, appLanguage, str});
            } else {
                if (appLanguage != null) {
                    strSubstring = appLanguage.substring(0, Math.min(2, appLanguage.length()));
                    kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                } else {
                    strSubstring = InitSecurityBridge.BLANK_STRING;
                }
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                strConcat = strSubstring.concat(str);
            }
        }
        bundle.putString("item_id", strConcat);
        if (firebaseAnalytics != null) {
            firebaseAnalytics.logEvent("view_item", bundle);
        }
    }
}
