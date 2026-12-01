package com.aliexpress.common.channel;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;

    @Override // com.aliexpress.common.channel.s
    public final boolean b(String str) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439834224")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1439834224", new Object[]{this, str})).booleanValue();
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.channel.honor.ae.pre");
            if (str2 == null || !str2.startsWith("play_out_pre_honor")) {
                z = false;
            } else {
                this.a = str2;
            }
        } catch (Throwable th) {
            d.a("HonorPreInstalledChannel", th, new Object[0]);
        }
        d.e("HonorPreInstalledChannel", "app " + str + " is preinstalled app " + z, new Object[0]);
        return z;
    }

    @Override // com.aliexpress.common.channel.s
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1571340325")) {
            return (String) iSurgeon.surgeon$dispatch("1571340325", new Object[]{this});
        }
        return !TextUtils.isEmpty(this.a) ? this.a : "play_out_pre_honor";
    }

    @Override // com.aliexpress.common.channel.s
    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12067350")) {
            iSurgeon.surgeon$dispatch("12067350", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map map = InstrumentAPI.support(iSurgeon2, "-801068110") ? (Map) iSurgeon2.surgeon$dispatch("-801068110", new Object[]{this}) : new HashMap();
        if (z) {
            d.e("HonorPreInstalledChannel", "this is preinstalled app", new Object[0]);
            map.put("PreInstalled_Honor_PreInstalled", "1");
        } else {
            d.e("HonorPreInstalledChannel", "this is not preinstalled app", new Object[0]);
            map.put("PreInstalled_Not_Honor_PreInstalled", "1");
        }
        String strD = h.b().d("csp_preinstalled_honor_preinstalled", null);
        if (strD == null) {
            d.e("HonorPreInstalledChannel", androidx.work.impl.utils.d.a("first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            h.b().f("csp_preinstalled_honor_preinstalled", String.valueOf(z));
            if (z) {
                map.put("PreInstalled_First_Read_Honor_PreInstalled", "1");
            } else {
                map.put("PreInstalled_First_Read_Not_Honor_PreInstalled", "1");
            }
        } else {
            d.e("HonorPreInstalledChannel", androidx.work.impl.utils.d.a("non first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            if (z) {
                map.put("PreInstalled_Non_First_Read_Honor_PreInstalled", "1");
            } else {
                map.put("PreInstalled_Non_First_Read_Not_Honor_PreInstalled", "1");
            }
            d.e("HonorPreInstalledChannel", "oldValue: ".concat(strD), new Object[0]);
            if (strD.equals(Boolean.TRUE.toString()) || strD.equals(Boolean.FALSE.toString())) {
                d.e("HonorPreInstalledChannel", "valid old value", new Object[0]);
                if (strD.equals(String.valueOf(z))) {
                    d.e("HonorPreInstalledChannel", "old value equals new value, do nothing", new Object[0]);
                } else {
                    d.g("HonorPreInstalledChannel", "old value not equals new value, may be fraud", new Object[0]);
                    if (strD.equals(Boolean.FALSE.toString())) {
                        d.g("HonorPreInstalledChannel", "old value not equals new value, non preinstalled to preinstalled", new Object[0]);
                        map.put("PreInstalled_Non_Honor_PreInstalled_To_Honor_PreInstalled", "1");
                    } else {
                        d.g("HonorPreInstalledChannel", "old value not equals new value, preinstalled to non preinstalled", new Object[0]);
                        map.put("PreInstalled_Honor_PreInstalled_To_Non_Honor_PreInstalled", "1");
                    }
                }
            } else {
                d.g("HonorPreInstalledChannel", "may be malicious user illegally tamper data", new Object[0]);
                map.put("PreInstalled_Honor_PreInstalled_Malicious_User_Tamper_Data", "1");
            }
        }
        j.b("HonorPreInstalledChannel", map);
    }
}
