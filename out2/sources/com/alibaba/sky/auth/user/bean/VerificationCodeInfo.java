package com.alibaba.sky.auth.user.bean;

import com.alibaba.sky.util.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import dm.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class VerificationCodeInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final String errorDescription;
    public final String verificationCodeId;
    public final String verificationCodeUrl;

    public VerificationCodeInfo(String str, String str2, String str3) {
        this.verificationCodeId = str;
        this.verificationCodeUrl = str2;
        this.errorDescription = str3;
    }

    public static VerificationCodeInfo from(String str) {
        String str2;
        String str3;
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674306527")) {
            return (VerificationCodeInfo) iSurgeon.surgeon$dispatch("-1674306527", new Object[]{str});
        }
        try {
            if (e.a(str)) {
                String[] strArrSplit = str.split("\\|");
                str2 = null;
                str3 = null;
                str4 = null;
                for (int i = 0; i < strArrSplit.length; i++) {
                    try {
                        if (i == 0) {
                            str2 = strArrSplit[i];
                        } else if (i == 1) {
                            str3 = strArrSplit[i];
                        } else if (i == 2) {
                            str4 = strArrSplit[i];
                        }
                    } catch (Exception e) {
                        e = e;
                        j.a("VerificationCodeInfoFrom", e);
                        l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
                    }
                }
            } else {
                str2 = null;
                str3 = null;
                str4 = null;
            }
        } catch (Exception e2) {
            e = e2;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if (e.a(str2) && e.a(str3)) {
            return new VerificationCodeInfo(str2, str3, str4);
        }
        return null;
    }
}
