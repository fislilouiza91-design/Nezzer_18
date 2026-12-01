package com.aliexpress.common.channel;

import android.os.Build;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "787180679")) {
            return (String) iSurgeon.surgeon$dispatch("787180679", new Object[0]);
        }
        File file = new File(Build.VERSION.SDK_INT >= 30 ? android.taobao.windvane.jsbridge.api.d.b(ph.n.a("ro.preinstall.path"), "/aliexpress.txt") : "/data/etc/appchannel/aliexpress.txt");
        if (!file.exists()) {
            return InitSecurityBridge.BLANK_STRING;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return InitSecurityBridge.BLANK_STRING;
                }
                if (line.contains("com.aliexpress.channelId")) {
                    String[] strArrSplit = line.split("=");
                    if (strArrSplit.length >= 2) {
                        return strArrSplit[1].trim();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.aliexpress.common.channel.s
    public final boolean b(String str) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "687284164")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("687284164", new Object[]{this, str})).booleanValue();
        }
        try {
            String strF = f();
            z = !TextUtils.isEmpty(strF) && strF.equals("play_out_pre_oppo");
        } catch (Throwable th) {
            d.a("OPPOPreInstalledChannel", th, new Object[0]);
        }
        d.e("OPPOPreInstalledChannel", "app " + str + " is preinstalled app " + z, new Object[0]);
        return z;
    }

    @Override // com.aliexpress.common.channel.s
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-5729679") ? (String) iSurgeon.surgeon$dispatch("-5729679", new Object[]{this}) : "play_out_pre_oppo";
    }

    @Override // com.aliexpress.common.channel.s
    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1087340874")) {
            iSurgeon.surgeon$dispatch("1087340874", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map mapB = InstrumentAPI.support(iSurgeon2, "-1848060954") ? (Map) iSurgeon2.surgeon$dispatch("-1848060954", new Object[]{this}) : androidx.appcompat.widget.k.b("utDid", ne.a.c(c.b().a()));
        if (z) {
            d.e("OPPOPreInstalledChannel", "this is preinstalled app", new Object[0]);
            mapB.put("PreInstalled_OPPO_PreInstalled", "1");
        } else {
            d.e("OPPOPreInstalledChannel", "this is not preinstalled app", new Object[0]);
            mapB.put("PreInstalled_Not_OPPO_PreInstalled", "1");
        }
        String strD = h.b().d("csp_preinstalled_oppo_preinstalled", null);
        if (strD == null) {
            d.e("OPPOPreInstalledChannel", androidx.work.impl.utils.d.a("first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            h.b().f("csp_preinstalled_oppo_preinstalled", String.valueOf(z));
            if (z) {
                mapB.put("PreInstalled_First_Read_OPPO_PreInstalled", "1");
            } else {
                mapB.put("PreInstalled_First_Read_Not_OPPO_PreInstalled", "1");
            }
        } else {
            d.e("OPPOPreInstalledChannel", androidx.work.impl.utils.d.a("non first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            if (z) {
                mapB.put("PreInstalled_Non_First_Read_OPPO_PreInstalled", "1");
            } else {
                mapB.put("PreInstalled_Non_First_Read_Not_OPPO_PreInstalled", "1");
            }
            d.e("OPPOPreInstalledChannel", "oldValue: ".concat(strD), new Object[0]);
            if (strD.equals(Boolean.TRUE.toString()) || strD.equals(Boolean.FALSE.toString())) {
                d.e("OPPOPreInstalledChannel", "valid old value", new Object[0]);
                if (strD.equals(String.valueOf(z))) {
                    d.e("OPPOPreInstalledChannel", "old value equals new value, do nothing", new Object[0]);
                } else {
                    d.g("OPPOPreInstalledChannel", "old value not equals new value, may be fraud", new Object[0]);
                    if (strD.equals(Boolean.FALSE.toString())) {
                        d.g("OPPOPreInstalledChannel", "old value not equals new value, non preinstalled to preinstalled", new Object[0]);
                        mapB.put("PreInstalled_Non_OPPO_PreInstalled_To_OPPO_PreInstalled", "1");
                    } else {
                        d.g("OPPOPreInstalledChannel", "old value not equals new value, preinstalled to non preinstalled", new Object[0]);
                        mapB.put("PreInstalled_OPPO_PreInstalled_To_Non_OPPO_PreInstalled", "1");
                    }
                }
            } else {
                d.g("OPPOPreInstalledChannel", "may be malicious user illegally tamper data", new Object[0]);
                mapB.put("PreInstalled_OPPO_PreInstalled_Malicious_User_Tamper_Data", "1");
            }
        }
        j.b("OPPOPreInstalledChannel", mapB);
    }
}
