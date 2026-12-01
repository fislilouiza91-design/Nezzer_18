package com.aliexpress.module.home.ahe.aheevent.getcoupon;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CouponCodeMsgMergeResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String mergedErrorMsg;
    public String mergedSuccessMsg;

    public void setErrorMsg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247365228")) {
            iSurgeon.surgeon$dispatch("-1247365228", new Object[]{this, str});
        } else if (TextUtils.isEmpty(this.mergedErrorMsg)) {
            this.mergedErrorMsg = str;
        }
    }

    public void setSuccessMsg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-145503985")) {
            iSurgeon.surgeon$dispatch("-145503985", new Object[]{this, str});
        } else if (TextUtils.isEmpty(this.mergedSuccessMsg)) {
            this.mergedSuccessMsg = str;
        }
    }
}
