package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.common.channel.s
    public final boolean b(String str) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938203189")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1938203189", new Object[]{this, str})).booleanValue();
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.huawei.ae.pre.channel");
            z = str2 != null && str2.equals("play_out_pre_huawei");
        } catch (Throwable th) {
            d.a("HuaWeiPreInstalledChannel", th, new Object[0]);
        }
        d.e("HuaWeiPreInstalledChannel", "app " + str + " is preinstalled app " + z, new Object[0]);
        return z;
    }

    @Override // com.aliexpress.common.channel.s
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "34012746") ? (String) iSurgeon.surgeon$dispatch("34012746", new Object[]{this}) : "play_out_pre_huawei";
    }

    @Override // com.aliexpress.common.channel.s
    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849950575")) {
            iSurgeon.surgeon$dispatch("-1849950575", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map map = InstrumentAPI.support(iSurgeon2, "-1735524371") ? (Map) iSurgeon2.surgeon$dispatch("-1735524371", new Object[]{this}) : new HashMap();
        if (z) {
            d.e("HuaWeiPreInstalledChannel", "this is preinstalled app", new Object[0]);
            map.put("PreInstalled_HuaWei_PreInstalled", "1");
        } else {
            d.e("HuaWeiPreInstalledChannel", "this is not preinstalled app", new Object[0]);
            map.put("PreInstalled_Not_HuaWei_PreInstalled", "1");
        }
        String strD = h.b().d("csp_preinstalled_huawei_preinstalled", null);
        if (strD == null) {
            d.e("HuaWeiPreInstalledChannel", androidx.work.impl.utils.d.a("first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            h.b().f("csp_preinstalled_huawei_preinstalled", String.valueOf(z));
            if (z) {
                map.put("PreInstalled_First_Read_HuaWei_PreInstalled", "1");
            } else {
                map.put("PreInstalled_First_Read_Not_HuaWei_PreInstalled", "1");
            }
        } else {
            d.e("HuaWeiPreInstalledChannel", androidx.work.impl.utils.d.a("non first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            if (z) {
                map.put("PreInstalled_Non_First_Read_HuaWei_PreInstalled", "1");
            } else {
                map.put("PreInstalled_Non_First_Read_Not_HuaWei_PreInstalled", "1");
            }
            d.e("HuaWeiPreInstalledChannel", "oldValue: ".concat(strD), new Object[0]);
            if (strD.equals(Boolean.TRUE.toString()) || strD.equals(Boolean.FALSE.toString())) {
                d.e("HuaWeiPreInstalledChannel", "valid old value", new Object[0]);
                if (strD.equals(String.valueOf(z))) {
                    d.e("HuaWeiPreInstalledChannel", "old value equals new value, do nothing", new Object[0]);
                } else {
                    d.g("HuaWeiPreInstalledChannel", "old value not equals new value, may be fraud", new Object[0]);
                    if (strD.equals(Boolean.FALSE.toString())) {
                        d.g("HuaWeiPreInstalledChannel", "old value not equals new value, non preinstalled to preinstalled", new Object[0]);
                        map.put("PreInstalled_Non_HuaWei_PreInstalled_To_HuaWei_PreInstalled", "1");
                    } else {
                        d.g("HuaWeiPreInstalledChannel", "old value not equals new value, preinstalled to non preinstalled", new Object[0]);
                        map.put("PreInstalled_HuaWei_PreInstalled_To_Non_HuaWei_PreInstalled", "1");
                    }
                }
            } else {
                d.g("HuaWeiPreInstalledChannel", "may be malicious user illegally tamper data", new Object[0]);
                map.put("PreInstalled_HuaWei_PreInstalled_Malicious_User_Tamper_Data", "1");
            }
        }
        j.b("HuaWeiPreInstalledChannel", map);
    }
}
