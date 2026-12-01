package com.alibaba.sky.auth.user.pojo;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SaasInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String countryCode;
    public String errMsg;

    public static SaasInfo from(String str) {
        String[] strArrSplit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1289128601")) {
            return (SaasInfo) iSurgeon.surgeon$dispatch("1289128601", new Object[]{str});
        }
        SaasInfo saasInfo = new SaasInfo();
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("\\|")) != null) {
            if (strArrSplit.length > 0) {
                saasInfo.errMsg = strArrSplit[0];
            }
            if (strArrSplit.length > 1) {
                saasInfo.countryCode = strArrSplit[1];
            }
        }
        return saasInfo;
    }

    public String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-433201768") ? (String) iSurgeon.surgeon$dispatch("-433201768", new Object[]{this}) : this.countryCode;
    }

    public String getErrMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1653406909") ? (String) iSurgeon.surgeon$dispatch("1653406909", new Object[]{this}) : this.errMsg;
    }
}
