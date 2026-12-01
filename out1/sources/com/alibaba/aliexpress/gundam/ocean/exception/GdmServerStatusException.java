package com.alibaba.aliexpress.gundam.ocean.exception;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import ie.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmServerStatusException extends GdmBaseException {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "AerverStatusException";
    private static final long serialVersionUID = 8831634121316777078L;
    public String apiName;
    public int code;

    private GdmServerStatusException() {
    }

    public <T> T getServerError(Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423515088")) {
            return (T) iSurgeon.surgeon$dispatch("-1423515088", new Object[]{this, cls});
        }
        try {
            String message = getMessage();
            int i10 = a.f14040a;
            return (T) JSON.parseObject(message, cls);
        } catch (Exception e10) {
            StringBuilder sbA = jc.a.a("parse error:", e10);
            sbA.append(getMessage());
            l.c(TAG, sbA.toString(), new Object[0]);
            return null;
        }
    }

    private GdmServerStatusException(Throwable th2) {
        super(th2);
    }

    public GdmServerStatusException(int i10, String str, String str2) {
        super(str);
        this.code = i10;
        this.apiName = str2;
    }

    public GdmServerStatusException(int i10, String str, Throwable th2, String str2) {
        super(str, th2);
        this.code = i10;
        this.apiName = str2;
    }
}
