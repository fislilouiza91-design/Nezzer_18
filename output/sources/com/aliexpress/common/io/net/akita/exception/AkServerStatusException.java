package com.aliexpress.common.io.net.akita.exception;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AkServerStatusException extends AkException {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "AkServerStatusException";
    private static final long serialVersionUID = 8831634121316777078L;
    public String apiName;
    public int code;

    private AkServerStatusException() {
    }

    public <T> T getServerError(Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1163869152")) {
            return (T) iSurgeon.surgeon$dispatch("1163869152", new Object[]{this, cls});
        }
        try {
            String message = getMessage();
            int i12 = ie.a.f55925a;
            return (T) JSON.parseObject(message, cls);
        } catch (Exception e12) {
            l.d("", e12, new Object[0]);
            l.c(TAG, "parse error:" + getMessage(), new Object[0]);
            return null;
        }
    }

    private AkServerStatusException(Throwable th2) {
        super(th2);
    }

    public AkServerStatusException(int i12, String str, String str2) {
        super(str);
        this.code = i12;
        this.apiName = str2;
    }

    public AkServerStatusException(int i12, String str, Throwable th2, String str2) {
        super(str, th2);
        this.code = i12;
        this.apiName = str2;
    }
}
