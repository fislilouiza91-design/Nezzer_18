package com.taobao.message.opensdk.aus.downloadtoken;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import mtopsdk.mtop.domain.BaseOutDo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GetDownloadTokenResponse extends BaseOutDo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private GetDownloadTokenResponseData data;

    public void setData(GetDownloadTokenResponseData getDownloadTokenResponseData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1702386919")) {
            iSurgeon.surgeon$dispatch("-1702386919", new Object[]{this, getDownloadTokenResponseData});
        } else {
            this.data = getDownloadTokenResponseData;
        }
    }

    @Override // mtopsdk.mtop.domain.BaseOutDo
    public GetDownloadTokenResponseData getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1269009225") ? (GetDownloadTokenResponseData) iSurgeon.surgeon$dispatch("1269009225", new Object[]{this}) : this.data;
    }
}
