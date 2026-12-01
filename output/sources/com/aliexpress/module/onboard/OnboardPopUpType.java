package com.aliexpress.module.onboard;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class OnboardPopUpType {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Retention(RetentionPolicy.SOURCE)
    public @interface NodeId {
    }

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813729854")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1813729854", new Object[]{str})).booleanValue();
        }
        return "GDPR_KRPermissionList".equals(str) || "GDPR_EUVoyageCookies".equals(str) || "Business_Pop_NewUserGift".equals(str) || "Basic_PushPermission".equals(str) || "Basic_ShiptoCountry".equals(str);
    }
}
