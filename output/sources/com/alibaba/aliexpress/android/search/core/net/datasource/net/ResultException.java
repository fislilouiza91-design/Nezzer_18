package com.alibaba.aliexpress.android.search.core.net.datasource.net;

import com.alibaba.aliexpress.android.search.core.net.bean.error.ResultError;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ResultException extends Exception {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ResultError mError;

    public ResultException(ResultError resultError) {
        this.mError = resultError;
    }

    public ResultError getError() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "271810169") ? (ResultError) iSurgeon.surgeon$dispatch("271810169", new Object[]{this}) : this.mError;
    }
}
