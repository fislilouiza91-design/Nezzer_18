package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.common.channel.s
    public final boolean b(String str) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340892132")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("340892132", new Object[]{this, str})).booleanValue();
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.huawei.ae.pre.channel");
            z = str2 != null && str2.equals("play_out_pre_hwgms");
        } catch (Throwable th) {
            d.a("HwGmsPreInstalledChannel", th, new Object[0]);
        }
        d.e("HwGmsPreInstalledChannel", "app " + str + " is preinstalled app " + z, new Object[0]);
        return z;
    }

    @Override // com.aliexpress.common.channel.s
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "578108497") ? (String) iSurgeon.surgeon$dispatch("578108497", new Object[]{this}) : "play_out_pre_hwgms";
    }

    @Override // com.aliexpress.common.channel.s
    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364883094")) {
            iSurgeon.surgeon$dispatch("-364883094", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map map = InstrumentAPI.support(iSurgeon2, "-525627898") ? (Map) iSurgeon2.surgeon$dispatch("-525627898", new Object[]{this}) : new HashMap();
        if (z) {
            d.e("HwGmsPreInstalledChannel", "this is preinstalled app", new Object[0]);
            map.put("PreInstalled_HwGms_PreInstalled", "1");
        } else {
            d.e("HwGmsPreInstalledChannel", "this is not preinstalled app", new Object[0]);
            map.put("PreInstalled_Not_HwGms_PreInstalled", "1");
        }
        String strD = h.b().d("csp_preinstalled_hwgms_preinstalled", null);
        if (strD == null) {
            d.e("HwGmsPreInstalledChannel", androidx.work.impl.utils.d.a("first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            h.b().f("csp_preinstalled_hwgms_preinstalled", String.valueOf(z));
            if (z) {
                map.put("PreInstalled_First_Read_HwGms_PreInstalled", "1");
            } else {
                map.put("PreInstalled_First_Read_Not_HwGms_PreInstalled", "1");
            }
        } else {
            d.e("HwGmsPreInstalledChannel", androidx.work.impl.utils.d.a("non first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            if (z) {
                map.put("PreInstalled_Non_First_Read_HwGms_PreInstalled", "1");
            } else {
                map.put("PreInstalled_Non_First_Read_Not_HwGms_PreInstalled", "1");
            }
            d.e("HwGmsPreInstalledChannel", "oldValue: ".concat(strD), new Object[0]);
            if (strD.equals(Boolean.TRUE.toString()) || strD.equals(Boolean.FALSE.toString())) {
                d.e("HwGmsPreInstalledChannel", "valid old value", new Object[0]);
                if (strD.equals(String.valueOf(z))) {
                    d.e("HwGmsPreInstalledChannel", "old value equals new value, do nothing", new Object[0]);
                } else {
                    d.g("HwGmsPreInstalledChannel", "old value not equals new value, may be fraud", new Object[0]);
                    if (strD.equals(Boolean.FALSE.toString())) {
                        d.g("HwGmsPreInstalledChannel", "old value not equals new value, non preinstalled to preinstalled", new Object[0]);
                        map.put("PreInstalled_Non_HwGms_PreInstalled_To_HwGms_PreInstalled", "1");
                    } else {
                        d.g("HwGmsPreInstalledChannel", "old value not equals new value, preinstalled to non preinstalled", new Object[0]);
                        map.put("PreInstalled_HwGms_PreInstalled_To_Non_HwGms_PreInstalled", "1");
                    }
                }
            } else {
                d.g("HwGmsPreInstalledChannel", "may be malicious user illegally tamper data", new Object[0]);
                map.put("PreInstalled_HwGms_PreInstalled_Malicious_User_Tamper_Data", "1");
            }
        }
        j.b("HwGmsPreInstalledChannel", map);
    }
}
