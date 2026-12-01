package com.alibaba.global.payment.ui.pojo;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ErrorInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String UNKNOWN_ERROR = "999999";
    private String errCode;
    private String errMsg;

    public ErrorInfo() {
        this.errCode = UNKNOWN_ERROR;
        this.errMsg = CodeInputView.EMPTY_TEXT;
    }

    public String getErrCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-46685302") ? (String) iSurgeon.surgeon$dispatch("-46685302", new Object[]{this}) : this.errCode;
    }

    public String getErrMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "993394746") ? (String) iSurgeon.surgeon$dispatch("993394746", new Object[]{this}) : this.errMsg;
    }

    public ErrorInfo setErrCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1167300121")) {
            return (ErrorInfo) iSurgeon.surgeon$dispatch("-1167300121", new Object[]{this, str});
        }
        this.errCode = str;
        return this;
    }

    public ErrorInfo setErrMsg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683143983")) {
            return (ErrorInfo) iSurgeon.surgeon$dispatch("683143983", new Object[]{this, str});
        }
        this.errMsg = str;
        return this;
    }

    public ErrorInfo(String str, String str2) {
        this.errCode = str;
        this.errMsg = str2;
    }
}
