package com.aliexpress.app;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitGeoIpUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import ec.e;
import ec.g;
import ec.k;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements e.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(k kVar, e eVar, g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-704849899")) {
            iSurgeon.surgeon$dispatch("-704849899", new Object[]{this, kVar, eVar, aVar});
            return;
        }
        String strSubstring = i.c;
        if (!TextUtils.isEmpty(strSubstring)) {
            if (strSubstring.length() > 100) {
                strSubstring = strSubstring.substring(0, 100);
            }
            String strB = kc.a.b(strSubstring);
            aVar.a("p", strB);
            aVar.a("scenario", strB);
        }
        AEGlobalExperimentSDK aEGlobalExperimentSDK = AEGlobalExperimentSDK.a;
        String strQ = aEGlobalExperimentSDK.q();
        if (!TextUtils.isEmpty(strQ)) {
            aVar.a("global_abtest", strQ);
        }
        String strP = aEGlobalExperimentSDK.p();
        if (!TextUtils.isEmpty(strP)) {
            aVar.a("exp_bitmap", strP);
        }
        if (vg0.d.i().f() >= 0 && !TextUtils.isEmpty(vg0.d.i().j())) {
            aVar.a(InitGeoIpUtil.AE_U_P_S_KEY, Integer.toString(vg0.d.i().f()));
            aVar.a(InitGeoIpUtil.UPS_D, vg0.d.i().j());
        }
        String strN = ib0.a.c().n("affiliateParameter", InitSecurityBridge.BLANK_STRING);
        if (TextUtils.isEmpty(strN)) {
            return;
        }
        aVar.a("affi_params", strN);
    }
}
