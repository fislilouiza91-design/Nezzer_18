package com.aliexpress.common.channel;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y extends s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static String f() throws Throwable {
        String[] strArrSplit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1438427944")) {
            return (String) iSurgeon.surgeon$dispatch("1438427944", new Object[0]);
        }
        ?? r1 = 0;
        ?? Contains = 0;
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/system/etc/Aliexpress.prop"));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                bufferedReader2.close();
                                r1 = Contains;
                                break;
                            }
                            Contains = line.contains("channel");
                            if (Contains != 0 && (Contains = (strArrSplit = line.split("=")).length) >= 2) {
                                bufferedReader2.close();
                                String strTrim = strArrSplit[1].trim();
                                try {
                                    bufferedReader2.close();
                                    return strTrim;
                                } catch (IOException e) {
                                    e.printStackTrace();
                                    return strTrim;
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                            bufferedReader = bufferedReader2;
                            e.printStackTrace();
                            if (bufferedReader == null) {
                                return InitSecurityBridge.BLANK_STRING;
                            }
                            bufferedReader.close();
                            r1 = bufferedReader;
                        } catch (Throwable th) {
                            th = th;
                            r1 = bufferedReader2;
                            if (r1 != 0) {
                                try {
                                    r1.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                    return InitSecurityBridge.BLANK_STRING;
                }
            } catch (IOException e5) {
                e = e5;
            }
            return InitSecurityBridge.BLANK_STRING;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.aliexpress.common.channel.s
    public final boolean b(String str) {
        boolean z;
        boolean z2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075806915")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2075806915", new Object[]{this, str})).booleanValue();
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "ro.Aliexpress.channel");
            z = !TextUtils.isEmpty(str2) && str2.equals("play_out_pre_tcl");
            try {
                String strF = f();
                z2 = (TextUtils.isEmpty(strF) || !strF.equals("play_out_pre_tcl")) ? z : true;
            } catch (Throwable th) {
                th = th;
                d.a("TCLPreInstalledChannel", th, new Object[0]);
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
        d.e("TCLPreInstalledChannel", "app " + str + " is preinstalled app " + z2, new Object[0]);
        return z2;
    }

    @Override // com.aliexpress.common.channel.s
    public final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2051508654") ? (String) iSurgeon.surgeon$dispatch("-2051508654", new Object[]{this}) : "play_out_pre_tcl";
    }

    @Override // com.aliexpress.common.channel.s
    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "999978889")) {
            iSurgeon.surgeon$dispatch("999978889", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map mapB = InstrumentAPI.support(iSurgeon2, "247193317") ? (Map) iSurgeon2.surgeon$dispatch("247193317", new Object[]{this}) : androidx.appcompat.widget.k.b("utDid", ne.a.c(c.b().a()));
        if (z) {
            d.e("TCLPreInstalledChannel", "this is preinstalled app", new Object[0]);
            mapB.put("PreInstalled_TCL_PreInstalled", "1");
        } else {
            d.e("TCLPreInstalledChannel", "this is not preinstalled app", new Object[0]);
            mapB.put("PreInstalled_Not_TCL_PreInstalled", "1");
        }
        String strD = h.b().d("csp_preinstalled_tcl_preinstalled", null);
        if (strD == null) {
            d.e("TCLPreInstalledChannel", androidx.work.impl.utils.d.a("first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            h.b().f("csp_preinstalled_tcl_preinstalled", String.valueOf(z));
            if (z) {
                mapB.put("PreInstalled_First_Read_TCL_PreInstalled", "1");
            } else {
                mapB.put("PreInstalled_First_Read_Not_TCL_PreInstalled", "1");
            }
        } else {
            d.e("TCLPreInstalledChannel", androidx.work.impl.utils.d.a("non first read preinstalled flag isPreInstallApp: ", z), new Object[0]);
            if (z) {
                mapB.put("PreInstalled_Non_First_Read_TCL_PreInstalled", "1");
            } else {
                mapB.put("PreInstalled_Non_First_Read_Not_TCL_PreInstalled", "1");
            }
            d.e("TCLPreInstalledChannel", "oldValue: ".concat(strD), new Object[0]);
            if (strD.equals(Boolean.TRUE.toString()) || strD.equals(Boolean.FALSE.toString())) {
                d.e("TCLPreInstalledChannel", "valid old value", new Object[0]);
                if (strD.equals(String.valueOf(z))) {
                    d.e("TCLPreInstalledChannel", "old value equals new value, do nothing", new Object[0]);
                } else {
                    d.g("TCLPreInstalledChannel", "old value not equals new value, may be fraud", new Object[0]);
                    if (strD.equals(Boolean.FALSE.toString())) {
                        d.g("TCLPreInstalledChannel", "old value not equals new value, non preinstalled to preinstalled", new Object[0]);
                        mapB.put("PreInstalled_Non_TCL_PreInstalled_To_TCL_PreInstalled", "1");
                    } else {
                        d.g("TCLPreInstalledChannel", "old value not equals new value, preinstalled to non preinstalled", new Object[0]);
                        mapB.put("PreInstalled_TCL_PreInstalled_To_Non_TCL_PreInstalled", "1");
                    }
                }
            } else {
                d.g("TCLPreInstalledChannel", "may be malicious user illegally tamper data", new Object[0]);
                mapB.put("PreInstalled_TCL_PreInstalled_Malicious_User_Tamper_Data", "1");
            }
        }
        j.b("TCLPreInstalledChannel", mapB);
    }
}
