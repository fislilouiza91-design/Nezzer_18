package com.alibaba.global.payment.sdk.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.common.ValidateResult;
import hk.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class VMValidateResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ValidateResult componentValidateResult;
    private String mValidateFailedMsg;
    private boolean mValidateState = true;
    private h mViewModel;

    public VMValidateResult(h hVar, ValidateResult validateResult) {
        this.mViewModel = hVar;
        this.componentValidateResult = validateResult;
    }

    public String getValidateFailedMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-189986848") ? (String) iSurgeon.surgeon$dispatch("-189986848", new Object[]{this}) : this.mValidateFailedMsg;
    }

    public h getValidatedViewModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-765892872") ? (h) iSurgeon.surgeon$dispatch("-765892872", new Object[]{this}) : this.mViewModel;
    }

    public boolean isValidateSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-745065773") ? ((Boolean) iSurgeon.surgeon$dispatch("-745065773", new Object[]{this})).booleanValue() : this.mValidateState;
    }

    public void setValidateFailedMsg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-583630186")) {
            iSurgeon.surgeon$dispatch("-583630186", new Object[]{this, str});
        } else {
            this.mValidateFailedMsg = str;
        }
    }

    public void setValidateState(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-72097003")) {
            iSurgeon.surgeon$dispatch("-72097003", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.mValidateState = z10;
        }
    }
}
