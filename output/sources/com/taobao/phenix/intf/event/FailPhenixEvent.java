package com.taobao.phenix.intf.event;

import com.taobao.phenix.intf.PhenixTicket;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FailPhenixEvent extends PhenixEvent {
    int httpCode;
    String httpMessage;
    int resultCode;

    public FailPhenixEvent(PhenixTicket phenixTicket) {
        super(phenixTicket);
    }

    public int getHttpCode() {
        return this.httpCode;
    }

    public String getHttpMessage() {
        return this.httpMessage;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public void setHttpCode(int i12) {
        this.httpCode = i12;
    }

    public void setHttpMessage(String str) {
        this.httpMessage = str;
    }

    public void setResultCode(int i12) {
        this.resultCode = i12;
    }
}
