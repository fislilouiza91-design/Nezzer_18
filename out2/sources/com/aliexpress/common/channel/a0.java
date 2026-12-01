package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a0 extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.common.channel.s
    public final boolean b(String str) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2048011999")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2048011999", new Object[]{this, str})).booleanValue();
        }
        try {
            zBooleanValue = ((Boolean) Class.forName("miui.os.MiuiInit").getMethod("isPreinstalledPackage", String.class).invoke(null, str)).booleanValue();
        } catch (Throwable th) {
            d.a("XiaoMiPreInstalledChannel", th, new Object[0]);
            zBooleanValue = false;
        }
        d.e("XiaoMiPreInstalledChannel", "app " + str + " is preinstalled app " + zBooleanValue, new Object[0]);
        return zBooleanValue;
    }

    @Override // com.aliexpress.common.channel.s
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1351189578") ? (String) iSurgeon.surgeon$dispatch("-1351189578", new Object[]{this}) : "play_out_pre_xiaomi";
    }

    @Override // com.aliexpress.common.channel.s
    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "94820005")) {
            iSurgeon.surgeon$dispatch("94820005", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map map = InstrumentAPI.support(iSurgeon2, "1492351233") ? (Map) iSurgeon2.surgeon$dispatch("1492351233", new Object[]{this}) : new HashMap();
        if (z) {
            d.e("XiaoMiPreInstalledChannel", "this is preinstalled app", new Object[0]);
            map.put("PreInstalled_XiaoMi_PreInstalled", "1");
        } else {
            d.e("XiaoMiPreInstalledChannel", "this is not preinstalled app", new Object[0]);
            map.put("PreInstalled_Not_XiaoMi_PreInstalled", "1");
        }
        String strD = h.b().d("csp_preinstalled_xiaomi_preinstalled", null);
        if (strD == null) {
            d.e("XiaoMiPreInstalledChannel", androidx.work.impl.utils.d.a("first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            h.b().f("csp_preinstalled_xiaomi_preinstalled", String.valueOf(z));
            if (z) {
                map.put("PreInstalled_First_Read_XiaoMi_PreInstalled", "1");
            } else {
                map.put("PreInstalled_First_Read_Not_XiaoMi_PreInstalled", "1");
            }
        } else {
            d.e("XiaoMiPreInstalledChannel", androidx.work.impl.utils.d.a("non first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            if (z) {
                map.put("PreInstalled_Non_First_Read_XiaoMi_PreInstalled", "1");
            } else {
                map.put("PreInstalled_Non_First_Read_Not_XiaoMi_PreInstalled", "1");
            }
            d.e("XiaoMiPreInstalledChannel", "oldValue: ".concat(strD), new Object[0]);
            if (strD.equals(Boolean.TRUE.toString()) || strD.equals(Boolean.FALSE.toString())) {
                d.e("XiaoMiPreInstalledChannel", "valid old value", new Object[0]);
                if (strD.equals(String.valueOf(z))) {
                    d.e("XiaoMiPreInstalledChannel", "old value equals new value, do nothing", new Object[0]);
                } else {
                    d.g("XiaoMiPreInstalledChannel", "old value not equals new value, may be fraud", new Object[0]);
                    if (strD.equals(Boolean.FALSE.toString())) {
                        d.g("XiaoMiPreInstalledChannel", "old value not equals new value, non preinstalled to preinstalled", new Object[0]);
                        map.put("PreInstalled_Non_XiaoMi_PreInstalled_To_XiaoMi_PreInstalled", "1");
                    } else {
                        d.g("XiaoMiPreInstalledChannel", "old value not equals new value, preinstalled to non preinstalled", new Object[0]);
                        map.put("PreInstalled_XiaoMi_PreInstalled_To_Non_XiaoMi_PreInstalled", "1");
                    }
                }
            } else {
                d.g("XiaoMiPreInstalledChannel", "may be malicious user illegally tamper data", new Object[0]);
                map.put("PreInstalled_XiaoMi_PreInstalled_Malicious_User_Tamper_Data", "1");
            }
        }
        j.b("XiaoMiPreInstalledChannel", map);
    }
}
