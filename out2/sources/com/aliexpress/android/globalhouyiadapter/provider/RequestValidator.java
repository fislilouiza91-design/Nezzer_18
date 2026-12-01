package com.aliexpress.android.globalhouyiadapter.provider;

import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.CommonConfigRule;
import com.aliexpress.android.globalhouyi.trigger.InternalTriggerController;
import com.aliexpress.android.globalhouyi.trigger.k;
import r30.c;
import t30.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RequestValidator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean isValid(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392150851")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1392150851", new Object[]{baseConfigItem})).booleanValue();
        }
        try {
            k kVar = new k(c.K(baseConfigItem.uri, baseConfigItem.params, InternalTriggerController.f(), InternalTriggerController.g(), InternalTriggerController.d()), baseConfigItem, PopLayer.m().r(), null);
            if (CommonConfigRule.a(kVar, true) == CommonConfigRule.ConfigStatus.VALIED && com.aliexpress.android.globalhouyi.layermanager.c.a(kVar)) {
                f.a("freqCheck", "pageFreq check finish, isShouldPop = true");
                return true;
            }
            return false;
        } catch (Throwable th) {
            l.b("LMConfigCheck.error.", th);
            f.h("LMConfigCheck.error.", th);
            return false;
        }
    }
}
