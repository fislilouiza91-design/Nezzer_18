package com.alibaba.sky.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(FirebaseAnalytics firebaseAnalytics) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-658630112")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-658630112", new Object[]{firebaseAnalytics})).booleanValue();
        }
        return vg0.d.i().f() != 1 && "true".equals(OrangeConfig.getInstance().getConfig(InitSecurityBridge.ORANGE_APP_CONFIG_GROUP, "firebase_event_switch", "false"));
    }

    public static void b(FirebaseAnalytics firebaseAnalytics, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1747855006")) {
            iSurgeon.surgeon$dispatch("-1747855006", new Object[]{firebaseAnalytics, str});
        } else {
            if (!a(firebaseAnalytics) || TextUtils.isEmpty(str)) {
                return;
            }
            firebaseAnalytics.setUserId(str);
            firebaseAnalytics.setUserProperty("u_id", str);
        }
    }

    public static void c(FirebaseAnalytics firebaseAnalytics) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055842378")) {
            iSurgeon.surgeon$dispatch("-1055842378", new Object[]{firebaseAnalytics});
        } else if (a(firebaseAnalytics)) {
            Object obj = com.google.firebase.installations.a.m;
            ((com.google.firebase.installations.a) mk1.e.c().b(xk1.d.class)).getId().c(new b(firebaseAnalytics));
        }
    }
}
